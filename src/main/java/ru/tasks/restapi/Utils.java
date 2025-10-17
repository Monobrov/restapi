package ru.tasks.restapi;

import java.util.UUID;

public final class Utils {

    public static UUID randomId() {
        return UUID.randomUUID();
    }

    private Utils() {
    }
}
