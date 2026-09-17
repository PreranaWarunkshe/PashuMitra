package com.pashumitra.service.impl;

import com.pashumitra.dto.AdminDashboardResponse;
import com.pashumitra.entity.Role;
import com.pashumitra.repository.AnimalRepository;
import com.pashumitra.repository.AppointmentRepository;
import com.pashumitra.repository.UserRepository;
import com.pashumitra.service.AdminDashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminDashboardServiceImpl implements AdminDashboardService {

    private final UserRepository userRepository;
    private final AnimalRepository animalRepository;
    private final AppointmentRepository appointmentRepository;

    @Override
    public AdminDashboardResponse getDashboard() {

        long totalUsers = userRepository.countByDeletedFalse();

        long totalFarmers = userRepository.countByRoleAndDeletedFalse(Role.FARMER);

        long totalDoctors = userRepository.countByRoleAndDeletedFalse(Role.DOCTOR);

        long activeFarmers = userRepository.countByRoleAndActiveTrueAndDeletedFalse(Role.FARMER);

        long activeDoctors = userRepository.countByRoleAndActiveTrueAndDeletedFalse(Role.DOCTOR);

        long totalAnimals = animalRepository.count();

        long totalAppointments = appointmentRepository.count();

        return AdminDashboardResponse.builder()
                .totalUsers(totalUsers)
                .totalFarmers(totalFarmers)
                .totalDoctors(totalDoctors)
                .activeFarmers(activeFarmers)
                .activeDoctors(activeDoctors)
                .totalAnimals(totalAnimals)
                .totalAppointments(totalAppointments)
                .build();
    }
}