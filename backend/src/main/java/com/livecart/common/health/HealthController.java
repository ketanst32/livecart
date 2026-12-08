package com.livecart.common.health;

import com.livecart.common.response.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class HealthController {

    @GetMapping("/health")
    public ApiResponse<Map<String, String>> health() {

        Map<String, String> healthData = Map.of(
            "status", "UP",
            "application", "LiveCart"
        );

        return new ApiResponse<>(
            true,
            "Health check successful",
            healthData
        );
    }
}