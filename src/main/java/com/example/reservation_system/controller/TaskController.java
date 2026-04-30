package com.example.reservation_system.controller;

import com.example.reservation_system.Task;
import com.example.reservation_system.service.TaskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TaskController {

    private  TaskService taskService;

    private final Logger logger = LoggerFactory.getLogger(TaskController.class);

    @Autowired
    public void setTaskService(TaskService taskService) {
        this.taskService = taskService;
    }

    public TaskService getTaskService() {
        return taskService;
    }

    @GetMapping("/tasks")
    public List<Task> getAllTasks() {
        logger.info("getAllTasks called");
        return taskService.getAllTasks();
    }
    @GetMapping("/tasks/{id}")
    public Task getTaskById(@PathVariable long id){
        logger.info("getTaskById called with id: {}", id);
        return taskService.getTaskById(id);
    }
}
