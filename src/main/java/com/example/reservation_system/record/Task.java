package com.example.reservation_system.record;

import com.example.reservation_system.Priority;
import com.example.reservation_system.TaskStatus;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record Task(

        Long id,

        @NotNull
        Long creatorId,

        TaskStatus status,
        LocalDateTime creationPoint,

        @Future
        @NotNull
        LocalDate deadline,

        @NotNull
        Priority priority,

        LocalDateTime doneTime,

        List<Long> assignedUsersId
) {
}
