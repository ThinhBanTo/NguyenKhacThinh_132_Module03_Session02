package com.example.taskmanagement.services.impl;

import com.example.taskmanagement.models.Task;
import com.example.taskmanagement.models.User;
import com.example.taskmanagement.repositories.ITaskRepository;
import com.example.taskmanagement.services.ITaskService;
import com.example.taskmanagement.services.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService implements ITaskService {
    private final ITaskRepository taskRepository;
    private final IUserService userService;
    @Autowired
    public TaskService(ITaskRepository taskRepository, IUserService userService) {
        this.taskRepository = taskRepository;
        this.userService = userService;
    }

    @Override
    public List<Task> findAllTasks() {
        return taskRepository.findAll();
    }
    public Task findTaskById(Integer id) {
        return taskRepository.findById(id);
    }
    public Task createTask(Task task) {
        //cần check logic FindUserById
        User user=userService.findUserById(task.getAssignedTo());
        if (user==null) return null;
        return taskRepository.addTask(task);
    }
    public Task updateTask(Integer id,Task task) {
        return taskRepository.save(id,task);
    }
    public Task deleteTaskById(Integer id) {
        return taskRepository.deleteById(id);
    }
}
