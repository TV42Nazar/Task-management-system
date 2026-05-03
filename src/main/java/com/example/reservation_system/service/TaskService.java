package com.example.reservation_system.service;

import com.example.reservation_system.record.Task;
import com.example.reservation_system.TaskStatus;
import com.example.reservation_system.database.TaskEntity;
import com.example.reservation_system.database.TaskRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }
    public Task getTaskById(Long id){

        if(!taskRepository.existsById(id))
            throw new NoSuchElementException("Task with id " + id + " does not exist");

        return mapToTask(taskRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Task with id " + id + " does not exist")));
    }
    public List<Task> getAllTasks(){
        List<TaskEntity> taskEntities = taskRepository.findAll();

        return taskEntities.stream().map(this::mapToTask).toList();
    }
    public boolean hasId(Long id){
        return taskRepository.existsById(id);
    }

    @Transactional
    public Task add(Task task){
        if(task.id() != null)
            throw new IllegalArgumentException("Id is not null");
        else if (!validChronology(task.creationPoint(), task.deadline()))
            throw new IllegalArgumentException("Chronology is not valid");


        var entityToSave = new TaskEntity(
                null,
                task.creatorId(),
                TaskStatus.CREATED,
                task.creationPoint(),
                task.deadline(),
                task.priority(),
                task.assignedUsersId()
        );

        return mapToTask(taskRepository.save(entityToSave));
    }

    @Transactional
    public void put(Task task){
        var thisOptionalTaskEntity = taskRepository.findById(task.id());

        if (thisOptionalTaskEntity.isEmpty()) {
            throw new NoSuchElementException("Task with id " + task.id() + " does not exist");
        }

        if (task.status().equals(TaskStatus.DONE))
            throw new IllegalStateException("Cannot alter tasks with DONE status");

        else if (thisOptionalTaskEntity.get().getStatus().equals(TaskStatus.IN_PROGRESS) && task.status().equals(TaskStatus.CREATED))
            throw new IllegalStateException("Cannot alter status to CREATED");

        else if (!validChronology(task.creationPoint(), task.deadline()))
            throw new IllegalArgumentException("Chronology is not valid");

        var TaskEntityToPut = new TaskEntity(
                task.id(),
                task.creatorId(),
                task.status(),
                task.creationPoint(),
                task.deadline(),
                task.priority(),
                task.assignedUsersId()
        );

        taskRepository.save(TaskEntityToPut);
    }

    @Transactional
    public void statusSwitch(Long id){
        var Optional = taskRepository.findById(id);

        if (Optional.isEmpty())
            throw new EntityNotFoundException("Task with id " + id + " does not exist");
        var thisTask = Optional.get();

        TaskStatus status;
        if(thisTask.getStatus().equals(TaskStatus.DONE))
            status = TaskStatus.IN_PROGRESS;
        else if(thisTask.getStatus().equals(TaskStatus.CREATED))
            status = TaskStatus.IN_PROGRESS;
        else
            status = TaskStatus.DONE;

        var entityToSwitch = new TaskEntity(
                id,
                thisTask.getCreatorId(),
                status,
                thisTask.getCreationPoint(),
                thisTask.getDeadline(),
                thisTask.getPriority(),
                thisTask.getAssignedUsers()
        );

        mapToTask(taskRepository.save(entityToSwitch));
    }

    public boolean validChronology(Task task){
        if(
                task.creationPoint().isAfter(task.deadline().atTime(23,59,59)) ||
                task.deadline().isBefore(LocalDate.now())

        ) return false;

        return true;
    }
    public boolean validChronology(LocalDateTime creationPoint , LocalDate deadline){
        if(
                creationPoint.isAfter(deadline.atTime(23,59,59)) ||
                deadline.isBefore(LocalDate.now())

        ) return false;

        return true;
    }

    @Transactional
    public void deleteTask(long id) {
        if(!taskRepository.existsById(id))
            throw new EntityNotFoundException("Task with id " + id + " does not exist");

        taskRepository.deleteById(id);
    }

    private Task mapToTask(TaskEntity taskEntity){

        return new Task(
                taskEntity.getId(),
                taskEntity.getCreatorId(),
                taskEntity.getStatus(),
                taskEntity.getCreationPoint(),
                taskEntity.getDeadline(),
                taskEntity.getPriority(),
                taskEntity.getDoneTime(),
                taskEntity.getAssignedUsers()
        );
    }

    public Task completeTask(long id) {
        Optional<TaskEntity> taskEntity = taskRepository.findById(id);

        if(taskEntity.isEmpty())
            throw new EntityNotFoundException("Task with id " + id + " does not exist");
        Task task = mapToTask(taskEntity.get());

        if(task.status().equals(TaskStatus.DONE))
            throw new IllegalStateException("Task is already marked as DONE");
        else if(task.status().equals(TaskStatus.CREATED))
            throw new IllegalStateException("Task cannot be completed until IN_PROGRESS status");

        else if(task.assignedUsersId().isEmpty())
            throw new IllegalArgumentException("No assigned users found");
        else if (task.deadline() == null)
            throw new IllegalArgumentException("Deadline is not set");
        else if(task.creationPoint() == null)
            throw new IllegalArgumentException("CreationPoint is not set");

        var updatedEntity = new TaskEntity(
                task.id(),
                task.creatorId(),
                TaskStatus.DONE,
                task.creationPoint(),
                task.deadline(),
                task.priority(),
                task.assignedUsersId(),
                LocalDateTime.now()
        );

        taskRepository.save(updatedEntity);

        return task;
    }
}
