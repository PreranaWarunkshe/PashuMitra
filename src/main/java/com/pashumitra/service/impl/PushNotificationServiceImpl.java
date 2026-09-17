package com.pashumitra.service.impl;
import com.pashumitra.entity.UserEntity;
import com.pashumitra.repository.UserRepository;
import com.pashumitra.service.PushNotificationService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.stereotype.Service;

import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PushNotificationServiceImpl
        implements PushNotificationService {

    private final UserRepository userRepository;

    private final RestTemplate restTemplate = new RestTemplate();

    private static final String EXPO_PUSH_URL =
            "https://exp.host/--/api/v2/push/send";

    @Override
    public void sendPushNotification(
            Long userId,
            String title,
            String message,
            Long appointmentId) {

        // =====================================================
        // FIND USER
        // =====================================================

        UserEntity user = userRepository
                .findByIdAndDeletedFalse(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"
                        )
                );

        // =====================================================
        // GET PUSH TOKEN
        // =====================================================

        String pushToken = user.getPushToken();

        if (pushToken == null ||
                pushToken.trim().isEmpty()) {

            System.out.println(
                    "No push token found for user: "
                            + userId
            );

            return;
        }

        // =====================================================
        // CREATE PUSH DATA
        // =====================================================

        Map<String, Object> data = new HashMap<>();

        data.put("appointmentId", appointmentId);
        data.put("type", "APPOINTMENT");

        // =====================================================
        // CREATE REQUEST BODY
        // =====================================================

        Map<String, Object> body = new HashMap<>();

        body.put("to", pushToken);
        body.put("title", title);
        body.put("body", message);
        body.put("sound", "default");
        body.put("data", data);

        // =====================================================
        // HEADERS
        // =====================================================

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(
                MediaType.APPLICATION_JSON
        );

        // =====================================================
        // HTTP REQUEST
        // =====================================================

        HttpEntity<Map<String, Object>> request =
                new HttpEntity<>(
                        body,
                        headers
                );

        try {

            ResponseEntity<String> response =
                    restTemplate.postForEntity(
                            EXPO_PUSH_URL,
                            request,
                            String.class
                    );

            System.out.println(
                    "Expo Push Response: "
                            + response.getBody()
            );

        } catch (Exception e) {

            System.err.println(
                    "Push notification failed: "
                            + e.getMessage()
            );
        }
    }
}