package com.pashumitra.service.impl;
import com.pashumitra.dto.AdminAnalyticsResponse;
import com.pashumitra.entity.Role;
import com.pashumitra.repository.UserRepository;
import com.pashumitra.service.AdminAnalyticService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminAnalyticServiceImpl implements AdminAnalyticService {

    private final UserRepository userRepository;

    @Override
    public AdminAnalyticsResponse getAnalytics() {

        long totalUsers = userRepository.count();

        long totalFarmers = userRepository.countByRole(Role.FARMER);

        long totalDoctors = userRepository.countByRole(Role.DOCTOR);

        long activeFarmers = userRepository.countByRoleAndActiveTrue(Role.FARMER);

        long activeDoctors = userRepository.countByRoleAndActiveTrue(Role.DOCTOR);
        return AdminAnalyticsResponse.builder()
                .totalUsers(totalUsers)
                .totalFarmers(totalFarmers)
                .totalDoctors(totalDoctors)
                .activeFarmers(activeFarmers)
                .activeDoctors(activeDoctors)
                .build();
    }
}