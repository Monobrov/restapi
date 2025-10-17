package ru.tasks.restapi.data;

import lombok.Data;

import java.util.UUID;

@Data
public class User {

    UUID id;

    String login;
}
