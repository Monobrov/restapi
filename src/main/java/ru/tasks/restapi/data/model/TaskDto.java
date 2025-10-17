package ru.tasks.restapi.data.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TaskDto {

    String userId;

    String title;

    LocalDateTime target;
}
