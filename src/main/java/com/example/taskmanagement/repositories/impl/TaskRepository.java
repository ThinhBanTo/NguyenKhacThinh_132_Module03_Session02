package com.example.taskmanagement.repositories.impl;

import com.example.taskmanagement.models.Task;
import com.example.taskmanagement.repositories.ITaskRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository implements ITaskRepository {
    private List<Task> tasks;

    public TaskRepository() {
        tasks = new ArrayList<>(
                List.of(
                        new Task(1,"title1","des1","high",1),
                        new Task(2,"title2","des2","high",1),
                        new Task(3,"title3","des3","high",1),
                        new Task(4,"title4","des4","high",1),
                        new Task(5,"title5","des5","high",1),
                        new Task(6,"title6","des6","high",2),
                        new Task(7,"title7","des7","high",2),
                        new Task(8,"title8","des8","high",2),
                        new Task(9,"title9","des9","high",2),
                        new Task(10,"title10","des10","high",2)
                )
        );
    }
    @Override
    public List<Task> findAll() {
        return tasks;
    }

    @Override
    public Task findById(Integer id) {
        return tasks.stream().filter(task -> task.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public Task addTask(Task task) {
        tasks.add(task);
        return task;
    }

    @Override
    public Task save(Integer id, Task updateTask) {
        Task task = findById(id);
        if (task != null) {
            task.setDescription(updateTask.getDescription());
            task.setPriority(updateTask.getPriority());
            task.setAssignedTo(updateTask.getAssignedTo());
            task.setTitle(updateTask.getTitle());
            return task;
        }
        return null;
    }

    @Override
    public Task deleteById(Integer id) {
        Task task=findById(id);
        if (task != null) {
            tasks.remove(task);
            return task;
        }
        return null;
    }
}
