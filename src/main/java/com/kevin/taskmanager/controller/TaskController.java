package com.kevin.taskmanager.controller;

import com.kevin.taskmanager.model.Task;
import com.kevin.taskmanager.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public ArrayList<Task> getTasks() {
        return taskService.getAllTasks();
    }

    @PostMapping
    public void addTask(@RequestBody String description) {
        taskService.addTask(description);
    }
    
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable int id) {
        taskService.deleteTask(id);
    }
}