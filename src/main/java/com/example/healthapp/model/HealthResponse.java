package com.example.healthapp.model;

public record HealthResponse(
        String application,
        String database,
        String status
) {
}