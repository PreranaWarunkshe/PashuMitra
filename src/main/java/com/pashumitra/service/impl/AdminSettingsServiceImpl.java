package com.pashumitra.service.impl;
import com.pashumitra.dto.AdminSettingsResponse;
import com.pashumitra.dto.UpdateAdminSettingsRequest;
import com.pashumitra.entity.AdminSettingsEntity;
import com.pashumitra.repository.AdminSettingsRepository;
import com.pashumitra.service.AdminSettingsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AdminSettingsServiceImpl implements AdminSettingsService {

    private final AdminSettingsRepository adminSettingsRepository;

    @Override
    @Transactional
    public AdminSettingsResponse getSettings() {

        AdminSettingsEntity settings = getOrCreateSettings();

        return mapToResponse(settings);
    }

    @Override
    @Transactional
    public AdminSettingsResponse updateSettings(UpdateAdminSettingsRequest request) {
        AdminSettingsEntity settings = getOrCreateSettings();

        settings.setSystemName(request.getSystemName());

        settings.setMaintenanceMode(request.isMaintenanceMode());

        settings.setNotificationsEnabled(request.isNotificationsEnabled());

        settings.setAppointmentBookingEnabled(request.isAppointmentBookingEnabled());

        AdminSettingsEntity updatedSettings = adminSettingsRepository.save(settings);

        return mapToResponse(updatedSettings);
    }

    private AdminSettingsEntity getOrCreateSettings() {

        return adminSettingsRepository
                .findAll()
                .stream()
                .findFirst()
                .orElseGet(() -> {

                    AdminSettingsEntity defaultSettings = AdminSettingsEntity.builder()
                                    .systemName("PashuMitra")
                                    .maintenanceMode(false)
                                    .notificationsEnabled(true)
                                    .appointmentBookingEnabled(true)
                                    .build();

                    return adminSettingsRepository
                            .save(defaultSettings);
                });
    }

    private AdminSettingsResponse mapToResponse(AdminSettingsEntity settings) {

        return AdminSettingsResponse.builder()
                .systemName(settings.getSystemName())
                .maintenanceMode(settings.isMaintenanceMode())
                .notificationsEnabled(settings.isNotificationsEnabled())
                .appointmentBookingEnabled(settings.isAppointmentBookingEnabled())
                .build();
    }
}