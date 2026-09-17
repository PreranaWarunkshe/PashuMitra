package com.pashumitra.controller;
import com.pashumitra.dto.AdminAnalyticsResponse;
import com.pashumitra.service.AdminAnalyticService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/analytics")
@RequiredArgsConstructor
public class AdminAnalyticController {

    private final AdminAnalyticService adminAnalyticService;

    @GetMapping
    public ResponseEntity<AdminAnalyticsResponse> getAnalytics() {

        return ResponseEntity.ok(
                adminAnalyticService.getAnalytics()
        );
    }
}