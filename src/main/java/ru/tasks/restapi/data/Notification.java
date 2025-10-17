package ru.tasks.restapi.data;

import lombok.Data;

import java.util.UUID;

@Data
public class Notification {

    UUID id;

    String userId;

    String message;

    boolean isNew;
}
