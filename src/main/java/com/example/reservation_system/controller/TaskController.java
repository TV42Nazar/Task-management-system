package com.example.reservation_system.controller;

import com.example.reservation_system.record.Task;
import com.example.reservation_system.service.TaskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("tasks/")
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
    @GetMapping("{id}")
    public Task getTaskById(
            @PathVariable long id
    ){
        logger.info("getTaskById called with id: {}", id);
        return taskService.getTaskById(id);
    }
    @PostMapping
    public ResponseEntity<Task> createTask(
            @RequestBody Task task
    ){
        logger.info("createTask called with task: {}", task.toString());
        Task added = taskService.add(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(added);
    }
    @PostMapping("{id}/start")
    public ResponseEntity<Task> startTask(@PathVariable long id) {
        logger.info("startTask called with id: {}", id);
        taskService.statusSwitch(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PutMapping("{id}")
    public ResponseEntity<Task> putTask(
            @PathVariable long id,
            @RequestBody Task task
    ){
        logger.info("putTask called with id: {}", id);
        Task taskToPut = new Task(
                    id,
                    task.creatorId(),
                    task.status(),
                    task.creationPoint(),
                    task.deadline(),
                    task.priority(),
                    task.doneTime(),
                    task.assignedUsersId()
            );
            taskService.put(taskToPut);

        return ResponseEntity.ok(taskToPut);
    }
    @PostMapping("{id}/complete")
    public ResponseEntity<Task> completeTask(@PathVariable long id) {
        logger.info("completeTask called with id: {}", id);
        Task task = taskService.completeTask(id);
        return ResponseEntity.status(HttpStatus.OK).body(task);
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable long id
    ){
        taskService.deleteTask(id);
        return ResponseEntity.ok().build();
    }
}
