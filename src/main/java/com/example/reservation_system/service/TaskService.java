package com.example.reservation_system.service;

import com.example.reservation_system.Task;
import com.example.reservation_system.TaskStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {

    private final HashMap<Long, Task> tasks;

    private final AtomicLong counter = new AtomicLong(0);

    public TaskService() {
        tasks = new HashMap<>();
    }
    public Task getTaskById(Long id){
        if(!tasks.containsKey(id))
            throw new NoSuchElementException("Task with id " + id + " does not exist");
        return tasks.get(id);
    }
    public List<Task> getAllTasks(){
        return tasks.values().stream().toList();
    }
    public boolean hasId(Long id){
        return tasks.containsKey(id);
    }

    public Task add(Task task){
        if(task.id() != null)
            throw new IllegalArgumentException("Id is not null");
        else if (!validChronology(task.creationPoint(), task.deadline()))
            throw new IllegalArgumentException("Chronology is not valid");

        Long newId = counter.incrementAndGet();

        var newTask = new Task(
                newId,
                task.creatorId(),
                TaskStatus.CREATED,
                task.creationPoint(),
                task.deadline(),
                task.priority()
        );
        tasks.put(newId, newTask);

        return newTask;
    }

    public void put(Task task){
        var thisTask = getTaskById(task.id());

         if (thisTask.status().equals(TaskStatus.DONE))
            throw new IllegalArgumentException("Cannot alter tasks with DONE status");
        else if (thisTask.status().equals(TaskStatus.IN_PROGRESS) && task.status().equals(TaskStatus.CREATED))
            throw new IllegalArgumentException("Cannot alter status to CREATED");
        else if (!validChronology(task.creationPoint(), task.deadline()))
            throw new IllegalArgumentException("Chronology is not valid");

        tasks.put(task.id(), task);
    }
    public void doneStatusSwitch(Long id){
        var task = getTaskById(id);
        TaskStatus status;

        if(task.status().equals(TaskStatus.DONE))
            status = TaskStatus.IN_PROGRESS;
        else
            status = TaskStatus.DONE;

        var newTask = new Task(
                id,
                task.creatorId(),
                status,
                task.creationPoint(),
                task.deadline(),
                task.priority()
        );

        tasks.put(id, newTask);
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

    public void deleteTask(long id) {
        if(!tasks.containsKey(id))
            throw new NoSuchElementException("Task with id " + id + " does not exist");

        tasks.remove(id);
    }
}
