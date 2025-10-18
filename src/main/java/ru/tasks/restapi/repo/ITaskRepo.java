package ru.tasks.restapi.repo;

import ru.tasks.restapi.data.Task;

import java.util.List;
import java.util.UUID;

public interface ITaskRepo {

    Task save(Task task);

    List<Task> findByUserId(String userId);

    List<Task> findByUserIdPending(String userId);

    void delete(UUID taskId);

    List<Task> findInvalidTargets();
}
