package com.example.reservation_system.service;

import com.example.reservation_system.Priority;
import com.example.reservation_system.Task;
import com.example.reservation_system.TaskStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TaskService {

    private final HashMap<Long, Task> tasks;

    public TaskService() {
        tasks = new HashMap<>();
        tasks.put(
                1L,new Task(
                        1L,
                        1L,
                        TaskStatus.CREATED,
                        LocalDateTime.now(),
                        LocalDate.now().plusDays(7),
                        Priority.MEDIUM
                )
        );
        tasks.put(
                2L,new Task(
                        2L,
                        2L,
                        TaskStatus.CREATED,
                        LocalDateTime.now(),
                        LocalDate.now().plusDays(17),
                        Priority.LOW
                )
        );
        tasks.put(
                3L,new Task(
                        3L,
                        3L,
                        TaskStatus.CREATED,
                        LocalDateTime.now(),
                        LocalDate.now().plusDays(15),
                        Priority.HIGH
                )
        );

    }

    public Task getTaskById(Long id){
        return tasks.get(id);
    }
    public List<Task> getAllTasks(){
        return tasks.values().stream().toList();
    }
}
