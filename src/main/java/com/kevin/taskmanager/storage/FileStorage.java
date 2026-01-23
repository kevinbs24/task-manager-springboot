package com.kevin.taskmanager.storage;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.kevin.taskmanager.model.Task;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

@Component
public class FileStorage {

    private static final String FILE_NAME = "tasks.json";
    private final Gson gson = new Gson();

    public ArrayList<Task> loadTasks() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (Scanner scanner = new Scanner(file)) {
            String json = scanner.useDelimiter("\\A").next();
            ArrayList<Task> tasks = gson.fromJson(
                    json,
                    new TypeToken<ArrayList<Task>>() {}.getType()
            );
            return tasks != null ? tasks : new ArrayList<>();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public void saveTasks(ArrayList<Task> tasks) {
        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            gson.toJson(tasks, writer);
        } catch (Exception ignored) {}
    }
}
