package com.example.taskmanagement.services;

import com.example.taskmanagement.models.Task;

import java.util.List;

public interface ITaskService {
    public List<Task> findAllTasks();
    public Task findTaskById(Integer id);
    public Task createTask(Task task);
    public Task updateTask(Integer id,Task task);
    public Task deleteTaskById(Integer id);
}
