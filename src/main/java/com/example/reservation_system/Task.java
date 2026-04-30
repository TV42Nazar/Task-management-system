package com.example.reservation_system;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record Task(
        Long id,
        Long creatorId,
        TaskStatus status,
        LocalDateTime creationPoint,
        LocalDate deadline,
        Priority priority
) {
}
