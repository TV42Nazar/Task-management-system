package com.example.reservation_system.database;

import com.example.reservation_system.Priority;
import com.example.reservation_system.TaskStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table
public class TaskEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "creator_id")
    private Long creatorId;

    @Column(name = "status")
    private TaskStatus status;

    @PastOrPresent
    @Column(name = "creation_point")
    private LocalDateTime creationPoint;

    @Future
    @Column(name = "deadline")
    private LocalDate deadline;

    @Enumerated(EnumType.STRING)
    @Column(name = "priority")
    private Priority priority;

    @PastOrPresent
    @Column(name = "done_time")
    private LocalDateTime doneTime;

    @ElementCollection
    @CollectionTable(name = "task_assigments", joinColumns = @JoinColumn(name = "task_id"))
    @Column(name = "user_id")
    private List<Long> assignedUsers;

    public TaskEntity() {
    }

    public TaskEntity(Long id, Long creatorId, TaskStatus status, LocalDateTime creationPoint,
                      LocalDate deadline, Priority priority, List<Long> assignedUsers) {
        this.id = id;
        this.creatorId = creatorId;
        this.status = status;
        this.creationPoint = creationPoint;
        this.deadline = deadline;
        this.priority = priority;
        this.assignedUsers = assignedUsers;
    }

    public TaskEntity(Long id, Long creatorId, TaskStatus status, LocalDateTime creationPoint,
                      LocalDate deadline, Priority priority, List<Long> assignedUsers,LocalDateTime doneTime) {
        this.id = id;
        this.creatorId = creatorId;
        this.status = status;
        this.creationPoint = creationPoint;
        this.deadline = deadline;
        this.priority = priority;
        this.assignedUsers = assignedUsers;
        this.doneTime = doneTime;
    }

    public TaskEntity(Long id, Long creatorId, TaskStatus status, LocalDateTime creationPoint,
                      LocalDate deadline, Priority priority) {
        this.id = id;
        this.creatorId = creatorId;
        this.status = status;
        this.creationPoint = creationPoint;
        this.deadline = deadline;
        this.priority = priority;
        this.assignedUsers = new ArrayList<>();
    }

    public List<Long> getAssignedUsers() {
        return assignedUsers;
    }

    public void setAssignedUsers(List<Long> assignedUsers) {
        this.assignedUsers = assignedUsers;
    }

    public LocalDateTime getDoneTime() {
        return doneTime;
    }

    public void setDoneTime(LocalDateTime doneTime) {
        this.doneTime = doneTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCreatorId() {
        return creatorId;
    }

    public void setCreatorId(Long creatorId) {
        this.creatorId = creatorId;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreationPoint() {
        return creationPoint;
    }

    public void setCreationPoint(LocalDateTime creationPoint) {
        this.creationPoint = creationPoint;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }
}
