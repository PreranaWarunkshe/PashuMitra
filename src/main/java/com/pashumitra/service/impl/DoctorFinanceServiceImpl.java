package com.pashumitra.service.impl;
import com.pashumitra.dto.DoctorFinanceAnalyticsResponse;
import com.pashumitra.dto.DoctorFinanceRequest;
import com.pashumitra.dto.DoctorFinanceResponse;
import com.pashumitra.dto.DoctorFinanceSummaryResponse;
import com.pashumitra.entity.AnimalEntity;
import com.pashumitra.entity.AppointmentEntity;
import com.pashumitra.entity.DoctorFinanceEntity;
import com.pashumitra.entity.UserEntity;
import com.pashumitra.entity.PaymentStatus;
import com.pashumitra.entity.ServiceType;
import com.pashumitra.repository.AnimalRepository;
import com.pashumitra.repository.AppointmentRepository;
import com.pashumitra.repository.DoctorFinanceRepository;
import com.pashumitra.repository.UserRepository;
import com.pashumitra.service.DoctorFinanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
        import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class DoctorFinanceServiceImpl implements DoctorFinanceService {

    private final DoctorFinanceRepository doctorFinanceRepository;
    private final UserRepository userRepository;
    private final AppointmentRepository appointmentRepository;
    private final AnimalRepository animalRepository;

    @Override
    public DoctorFinanceResponse createFinance(DoctorFinanceRequest request) {

        UserEntity doctor = getLoggedInDoctor();

        UserEntity farmer = null;
        AnimalEntity animal = null;
        AppointmentEntity appointment = null;

        // Appointment validation
        if (request.getAppointmentId() != null) {

            appointment = appointmentRepository
                    .findById(request.getAppointmentId())
                    .orElseThrow(() ->
                            new RuntimeException("Appointment not found"));

            // Make sure appointment belongs to logged-in doctor
            if (!appointment.getDoctor().getId().equals(doctor.getId())) {
                throw new RuntimeException(
                        "You are not authorized for this appointment"
                );
            }
            farmer = appointment.getFarmer();
            animal = appointment.getAnimal();
        }

        // If farmerId is provided
        if (request.getFarmerId() != null) {

            farmer = userRepository
                    .findById(request.getFarmerId())
                    .orElseThrow(() ->
                            new RuntimeException("Farmer not found"));

            if (farmer.getRole() != com.pashumitra.entity.Role.FARMER) {
                throw new RuntimeException("Selected user is not a farmer");
            }
        }

        // If animalId is provided
        if (request.getAnimalId() != null) {

            animal = animalRepository
                    .findById(request.getAnimalId())
                    .orElseThrow(() ->
                            new RuntimeException("Animal not found"));

            // Make sure animal belongs to selected farmer
            if (farmer != null && !animal.getFarmer().getId().equals(farmer.getId())) {
                throw new RuntimeException(
                        "Animal does not belong to selected farmer"
                );
            }
        }

        DoctorFinanceEntity finance = DoctorFinanceEntity.builder()
                .doctor(doctor)
                .appointment(appointment)
                .farmer(farmer)
                .farmerName(request.getFarmerName() != null ? request.getFarmerName() : (farmer != null ? farmer.getFullName() : null))
                .animal(animal)
                .animalDetails(request.getAnimalDetails() != null ? request.getAnimalDetails() : (animal != null ? animal.getAnimalName() : null))
                .serviceType(request.getServiceType())
                .amount(request.getAmount())
                .paymentStatus(request.getPaymentStatus() != null ? request.getPaymentStatus() : PaymentStatus.PENDING)
                .paymentMethod(request.getPaymentMethod())
                .transactionDate(request.getTransactionDate() != null ? request.getTransactionDate() : LocalDate.now())
                .description(request.getDescription())
                .build();

        DoctorFinanceEntity saved = doctorFinanceRepository.save(finance);

        return mapToResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DoctorFinanceResponse> getMyFinance() {

        UserEntity doctor = getLoggedInDoctor();

        return doctorFinanceRepository
                .findByDoctor_IdOrderByTransactionDateDesc(doctor.getId())
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public DoctorFinanceResponse getFinanceById(Long id) {

        UserEntity doctor = getLoggedInDoctor();

        DoctorFinanceEntity finance = doctorFinanceRepository
                        .findByIdAndDoctor_Id(id, doctor.getId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Finance record not found"
                                ));

        return mapToResponse(finance);
    }

    @Override
    public DoctorFinanceResponse updateFinance(Long id, DoctorFinanceRequest request) {
        UserEntity doctor = getLoggedInDoctor();

        DoctorFinanceEntity finance = doctorFinanceRepository
                        .findByIdAndDoctor_Id(id, doctor.getId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Finance record not found"
                                ));

        if (request.getServiceType() != null) {
            finance.setServiceType(request.getServiceType());
        }

        if (request.getAmount() != null) {
            finance.setAmount(request.getAmount());
        }

        if (request.getPaymentStatus() != null) {
            finance.setPaymentStatus(request.getPaymentStatus());
        }

        if (request.getPaymentMethod() != null) {
            finance.setPaymentMethod(request.getPaymentMethod());
        }

        if (request.getTransactionDate() != null) {
            finance.setTransactionDate(request.getTransactionDate());
        }

        if (request.getDescription() != null) {
            finance.setDescription(request.getDescription());
        }

        DoctorFinanceEntity updated = doctorFinanceRepository.save(finance);

        return mapToResponse(updated);
    }

    @Override
    public DoctorFinanceResponse updatePaymentStatus(
            Long id,
            PaymentStatus paymentStatus
    ) {

        UserEntity doctor = getLoggedInDoctor();

        DoctorFinanceEntity finance = doctorFinanceRepository
                        .findByIdAndDoctor_Id(id, doctor.getId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Finance record not found"
                                ));

        finance.setPaymentStatus(paymentStatus);

        DoctorFinanceEntity updated = doctorFinanceRepository.save(finance);

        return mapToResponse(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public DoctorFinanceSummaryResponse getFinanceSummary() {

        UserEntity doctor = getLoggedInDoctor();

        LocalDate today = LocalDate.now();

        LocalDate monthStart = today.with(TemporalAdjusters.firstDayOfMonth());

        LocalDate monthEnd = today.with(TemporalAdjusters.lastDayOfMonth());

        LocalDate previousMonthStart = monthStart.minusMonths(1);

        LocalDate previousMonthEnd = monthStart.minusDays(1);

        BigDecimal todayEarnings = safeAmount(doctorFinanceRepository
                                  .calculateEarningsByDate(doctor.getId(), today, PaymentStatus.PAID));

        BigDecimal monthEarnings = safeAmount(doctorFinanceRepository
                                .calculateEarningsBetweenDates(doctor.getId(), monthStart, monthEnd, PaymentStatus.PAID));

        BigDecimal totalEarnings = safeAmount(doctorFinanceRepository
                                .calculateAmountByStatus(doctor.getId(), PaymentStatus.PAID));

        BigDecimal pendingPayments = safeAmount(doctorFinanceRepository
                                .calculateAmountByStatus(doctor.getId(), PaymentStatus.PENDING));

        BigDecimal refundedAmount = safeAmount(doctorFinanceRepository
                                .calculateAmountByStatus(doctor.getId(), PaymentStatus.REFUNDED));

        long todayConsultations = doctorFinanceRepository.countServicesBetweenDates(doctor.getId(), today, today);

        long monthConsultations = doctorFinanceRepository
                               .countServicesBetweenDates(doctor.getId(), monthStart, monthEnd);

        long totalConsultations = doctorFinanceRepository.countServicesBetweenDates(
                        doctor.getId(),
                        LocalDate.of(2000, 1, 1),
                        today
                );

        BigDecimal averageConsultationFee =
                monthConsultations > 0 ? monthEarnings.divide(BigDecimal.valueOf(monthConsultations), 2,
                        RoundingMode.HALF_UP)
                        : BigDecimal.ZERO;

        BigDecimal previousMonthEarnings = safeAmount(doctorFinanceRepository.calculateEarningsBetweenDates(
                                        doctor.getId(), previousMonthStart, previousMonthEnd, PaymentStatus.PAID));

        BigDecimal growthPercentage = BigDecimal.ZERO;

        if (previousMonthEarnings.compareTo(BigDecimal.ZERO) > 0) {

            growthPercentage = monthEarnings
                            .subtract(previousMonthEarnings)
                            .multiply(BigDecimal.valueOf(100))
                            .divide(previousMonthEarnings, 2, RoundingMode.HALF_UP);
        }
        return DoctorFinanceSummaryResponse.builder()
                .todayEarnings(todayEarnings)
                .monthEarnings(monthEarnings)
                .totalEarnings(totalEarnings)
                .pendingPayments(pendingPayments)
                .refundedAmount(refundedAmount)
                .todayConsultations(todayConsultations)
                .monthConsultations(monthConsultations)
                .totalConsultations(totalConsultations)
                .averageConsultationFee(averageConsultationFee)
                .previousMonthEarnings(previousMonthEarnings)
                .earningsGrowthPercentage(growthPercentage)
                .build();
    }
    @Override
    @Transactional(readOnly = true)
    public List<DoctorFinanceResponse> getPaymentHistory(
            PaymentStatus status,
            LocalDate startDate,
            LocalDate endDate
    ) {

        UserEntity doctor = getLoggedInDoctor();

        List<DoctorFinanceEntity> records;

        if (startDate != null && endDate != null) {

            records = doctorFinanceRepository.findByDoctor_IdAndTransactionDateBetweenOrderByTransactionDateDesc(
                                    doctor.getId(),
                                    startDate,
                                    endDate
                            );

        } else if (status != null) {

            records = doctorFinanceRepository.findByDoctor_IdAndPaymentStatusOrderByTransactionDateDesc(doctor.getId(),
                    status);

        } else {

            records = doctorFinanceRepository.findByDoctor_IdOrderByTransactionDateDesc(doctor.getId());
        }

        if (status != null && startDate != null && endDate != null) {

            records = records.stream().filter(f -> f.getPaymentStatus() == status)
                    .collect(Collectors.toList());
        }

        return records.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    @Override
    @Transactional(readOnly = true)
    public DoctorFinanceAnalyticsResponse getAnalytics(
            LocalDate startDate,
            LocalDate endDate
    ) {

        UserEntity doctor = getLoggedInDoctor();

        if (startDate == null) {startDate = LocalDate.now().with(TemporalAdjusters.firstDayOfMonth());
        }

        if (endDate == null) {
            endDate = LocalDate.now();
        }

        List<DoctorFinanceEntity> records = doctorFinanceRepository
                        .findByDoctor_IdAndTransactionDateBetweenOrderByTransactionDateDesc(
                                doctor.getId(),
                                startDate,
                                endDate
                        );
        List<DoctorFinanceAnalyticsResponse.DailyEarning>
                dailyEarnings =
                records.stream()
                        .filter(f -> f.getPaymentStatus() == PaymentStatus.PAID)
                        .collect(Collectors.groupingBy(
                                        DoctorFinanceEntity::getTransactionDate,
                                        TreeMap::new,
                                        Collectors.reducing(
                                                BigDecimal.ZERO,
                                                DoctorFinanceEntity::getAmount,
                                                BigDecimal::add
                                        )
                                )
                        )
                        .entrySet()
                        .stream()
                        .map(entry ->
                                DoctorFinanceAnalyticsResponse
                                        .DailyEarning
                                        .builder()
                                        .date(entry.getKey().toString())
                                        .amount(entry.getValue())
                                        .build()
                        )
                        .collect(Collectors.toList());

        Map<String, BigDecimal> monthlyMap =
                records.stream().filter(f -> f.getPaymentStatus() == PaymentStatus.PAID)
                        .collect(Collectors.groupingBy(f -> f.getTransactionDate()
                                                .getYear() + "-" + String.format("%02d",
                                                f.getTransactionDate()
                                                        .getMonthValue()
                                        ),
                                        TreeMap::new,
                                        Collectors.reducing(
                                                BigDecimal.ZERO,
                                                DoctorFinanceEntity::getAmount,
                                                BigDecimal::add
                                        )
                                )
                        );

        List<DoctorFinanceAnalyticsResponse.MonthlyEarning>
                monthlyEarnings =
                monthlyMap.entrySet()
                        .stream()
                        .map(entry ->
                                DoctorFinanceAnalyticsResponse
                                        .MonthlyEarning
                                        .builder()
                                        .month(entry.getKey())
                                        .amount(entry.getValue())
                                        .build()
                        )
                        .collect(Collectors.toList());

        Map<String, BigDecimal> weeklyMap =
                records.stream()
                        .filter(f ->
                                f.getPaymentStatus()
                                        == PaymentStatus.PAID
                        )
                        .collect(
                                Collectors.groupingBy(
                                        f -> getWeekLabel(
                                                f.getTransactionDate()
                                        ),
                                        TreeMap::new,
                                        Collectors.reducing(
                                                BigDecimal.ZERO,
                                                DoctorFinanceEntity::getAmount,
                                                BigDecimal::add
                                        )
                                )
                        );

        List<DoctorFinanceAnalyticsResponse.WeeklyEarning> weeklyEarnings = weeklyMap.entrySet()
                        .stream()
                        .map(entry ->
                                DoctorFinanceAnalyticsResponse
                                        .WeeklyEarning
                                        .builder()
                                        .week(entry.getKey())
                                        .amount(entry.getValue())
                                        .build()
                        )
                        .collect(Collectors.toList());

        BigDecimal paidAmount = calculateStatusAmount(records, PaymentStatus.PAID);
        BigDecimal pendingAmount = calculateStatusAmount(records, PaymentStatus.PENDING);
        BigDecimal refundedAmount = calculateStatusAmount(records, PaymentStatus.REFUNDED);
        Map<String, BigDecimal> serviceWiseEarnings = records.stream()
                        .filter(f -> f.getPaymentStatus() == PaymentStatus.PAID)
                        .collect(Collectors.groupingBy(
                                        f -> f.getServiceType().name(),
                                        Collectors.reducing(BigDecimal.ZERO,
                                                DoctorFinanceEntity::getAmount,
                                                BigDecimal::add
                                        )
                                )
                        );
        return DoctorFinanceAnalyticsResponse.builder()
                .dailyEarnings(dailyEarnings)
                .weeklyEarnings(weeklyEarnings)
                .monthlyEarnings(monthlyEarnings)
                .paidAmount(paidAmount)
                .pendingAmount(pendingAmount)
                .refundedAmount(refundedAmount)
                .serviceWiseEarnings(serviceWiseEarnings)
                .build();
    }
    private UserEntity getLoggedInDoctor() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null ||
                !authentication.isAuthenticated()) {

            throw new RuntimeException("User is not authenticated");
        }

        String username = authentication.getName();

        UserEntity user = userRepository.findByEmail(username)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Logged-in user not found"
                                ));

        if (user.getRole() != com.pashumitra.entity.Role.DOCTOR) {

            throw new RuntimeException(
                    "Only doctors can access Doctor Finance"
            );
        }

        return user;
    }

    private DoctorFinanceResponse mapToResponse(DoctorFinanceEntity finance) {
        return DoctorFinanceResponse.builder()
                .id(finance.getId())
                .doctorId(finance.getDoctor() != null ? finance.getDoctor().getId() : null)
                .appointmentId(finance.getAppointment() != null ? finance.getAppointment().getId() : null)
                .farmerId(finance.getFarmer() != null ? finance.getFarmer().getId() : null)
                .farmerName(finance.getFarmerName() != null ? finance.getFarmerName() : (finance.getFarmer() != null
                                   ? finance.getFarmer().getFullName()
                                   : null)
                )
                .animalId(finance.getAnimal() != null ? finance.getAnimal().getId() : null)
                .animalName(
                        finance.getAnimalDetails() != null
                                ? finance.getAnimalDetails()
                                : (finance.getAnimal() != null
                                   ? finance.getAnimal().getAnimalName()
                                   : null)
                )
                .serviceType(finance.getServiceType())
                .amount(finance.getAmount())
                .paymentStatus(finance.getPaymentStatus())
                .paymentMethod(finance.getPaymentMethod())
                .transactionDate(finance.getTransactionDate())
                .description(finance.getDescription())
                .build();
    }
    private BigDecimal safeAmount(BigDecimal amount) {

        return amount == null
                ? BigDecimal.ZERO
                : amount;
    }
    private BigDecimal calculateStatusAmount(
            List<DoctorFinanceEntity> records,
            PaymentStatus status
    ) {

        return records.stream()
                .filter(f -> f.getPaymentStatus() == status)
                .map(DoctorFinanceEntity::getAmount)
                .filter(Objects::nonNull)
                .reduce(
                        BigDecimal.ZERO,
                        BigDecimal::add
                );
    }
    private String getWeekLabel(LocalDate date) {

        LocalDate weekStart = date.with(
                        TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)
                );
        return "Week of " + weekStart;
    }

    @Override
    public void deleteFinance(Long id) {

        DoctorFinanceEntity finance = doctorFinanceRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Finance record not found with id: " + id)
                );

        doctorFinanceRepository.delete(finance);
    }
}