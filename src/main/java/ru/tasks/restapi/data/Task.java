package ru.tasks.restapi.data;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class Task {

    UUID id;

    String userId;

    String title;

    LocalDateTime created;

    LocalDateTime target;

    boolean isFinished;

    boolean isDeleted;
}
