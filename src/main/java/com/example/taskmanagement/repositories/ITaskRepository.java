package com.example.taskmanagement.repositories;

import com.example.taskmanagement.models.Task;

import java.util.List;

public interface ITaskRepository {
    //get
    List<Task> findAll();
    Task addTask(Task task);
    Task findById(Integer id);
    Task save(Integer id, Task updateTask);
    Task deleteById(Integer id);
}
