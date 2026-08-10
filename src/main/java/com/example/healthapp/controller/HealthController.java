package com.example.healthapp.controller;

import com.example.healthapp.model.HealthResponse;
import com.example.healthapp.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;

@RestController
public class HealthController {

    private final DataSource dataSource;

    public HealthController(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @GetMapping("/health")
    public ResponseEntity<HealthResponse> health() {

        try (Connection connection =
                     dataSource.getConnection()) {

            if (connection.isValid(2)) {

                return ResponseEntity.ok(
                        new HealthResponse(
                                "UP",
                                "UP",
                                "UP"
                        )
                );
            }

        } catch (Exception e) {

            // Database connection failed
        }

        return ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(
                        new HealthResponse(
                                "UP",
                                "DOWN",
                                "DOWN"
                        )
                );
    }
}