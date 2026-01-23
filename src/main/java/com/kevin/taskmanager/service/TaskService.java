package com.kevin.taskmanager.service;

import com.kevin.taskmanager.model.Task;
import com.kevin.taskmanager.storage.FileStorage;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class TaskService {

    private final ArrayList<Task> tasks;
    private final FileStorage storage;

    public TaskService(FileStorage storage) {
        this.storage = storage;
        this.tasks = storage.loadTasks();
    }

    public ArrayList<Task> getAllTasks() {
        return tasks;
    }

    public void addTask(String description) {
        int id = generateNextId();
        tasks.add(new Task(id, description));
        storage.saveTasks(tasks);
    }

    private int generateNextId() {
        return tasks.stream()
                .mapToInt(Task::getId)
                .max()
                .orElse(0) + 1;
    }
    
    public void deleteTask(int id) {
        tasks.removeIf(task -> task.getId() == id);
        storage.saveTasks(tasks);
    }
}
