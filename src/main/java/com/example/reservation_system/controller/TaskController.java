package com.example.reservation_system.controller;

import com.example.reservation_system.Task;
import com.example.reservation_system.service.TaskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("tasks")
public class TaskController {

    private  TaskService taskService;

    private final Logger logger = LoggerFactory.getLogger(TaskController.class);

    @Autowired
    public void setTaskService(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> getAllTasks() {
        logger.info("getAllTasks called");
        return taskService.getAllTasks();
    }
    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable long id){
        logger.info("getTaskById called with id: {}", id);
        return taskService.getTaskById(id);
    }
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task){
        logger.info("createTask called with task: {}", task.toString());

        Task added = null;

    try {
        if (taskService.hasId(task.id()))
            throw new IllegalArgumentException("Map already exists");
        else if (!taskService.validChronology(task.creationPoint(), task.deadline()))
            throw new IllegalArgumentException("Chronology is not valid");
        added = taskService.add(task);
    } catch (Exception e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).build();
    }
        return ResponseEntity.status(HttpStatus.CREATED).body(added);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> putTask(@PathVariable long id, @RequestBody Task task){
        logger.info("putTask called with id: {}", id);
        Task taskToPut = null;

        try {
            if (!taskService.hasId(id))
                throw new NoSuchElementException("Task with id " + id + " does not exist");
            else if (!taskService.validChronology(id))
                throw new IllegalArgumentException("Chronology is not valid");
            else if (task.id() != null)
                throw new IllegalArgumentException("You cannot change id");

            taskToPut = new Task(
                    id,
                    task.creatorId(),
                    task.status(),
                    task.creationPoint(),
                    task.deadline(),
                    task.priority()
            );
            taskService.put(taskToPut);

        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(task);
        }
        return ResponseEntity.ok(taskToPut);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable long id){
        try{
        taskService.deleteTask(id);
        }catch (NoSuchElementException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok().build();
    }
}
