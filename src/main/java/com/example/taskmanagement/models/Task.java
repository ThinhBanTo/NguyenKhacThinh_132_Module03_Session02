package com.example.taskmanagement.models;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Task {
    private Integer id;
    private String title;
    private String description;
    private String priority;
    private Integer assignedTo;
}
