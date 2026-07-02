package com.example.taskmanagement.controllers;

import com.example.taskmanagement.models.Task;
import com.example.taskmanagement.services.impl.TaskService;
import jakarta.websocket.server.PathParam;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;

@RequestMapping("tasks")
@AllArgsConstructor
@RestController
public class TaskController {
    private final TaskService taskService;

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks(@RequestParam(required = false) String search) {
        List<Task> tasks = taskService.findAllTasks();
        if (search != null) {
            tasks = tasks.stream().filter(u->u.getTitle().toLowerCase().contains(search.toLowerCase())).toList();
        }
        return ResponseEntity.ok(tasks);
    }
    @GetMapping("{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Integer id) {
        Task task = taskService.findTaskById(id);
        if (task !=null) return ResponseEntity.ok(task);
        else return ResponseEntity.notFound().build();
    }
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        //có trường hợp không tìm thấy id User --> trả về null --> xử lý trg hợp null
        Task createdTask = taskService.createTask(task);
        if (createdTask!=null) return ResponseEntity.status(CREATED).body(createdTask);
        return ResponseEntity.badRequest().build();
        //201created/badrequest
    }
    @PatchMapping("{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Integer id, @RequestBody Task task) {
        Task updatedTask = taskService.updateTask(id, task);
        if (updatedTask!=null) return ResponseEntity.ok(updatedTask);
        else return ResponseEntity.notFound().build();
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Task> deleteTaskById(@PathVariable Integer id) {
        Task deletedTask = taskService.deleteTaskById(id);
        if (deletedTask!=null) return ResponseEntity.ok(deletedTask);
        else return ResponseEntity.notFound().build();
    }
}
