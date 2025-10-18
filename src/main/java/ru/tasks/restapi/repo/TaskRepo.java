package ru.tasks.restapi.repo;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import ru.tasks.restapi.data.Task;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Repository
@Deprecated
@Profile("default")
public class TaskRepo implements ITaskRepo {

    private final Map<UUID, Task> tasks = new LinkedHashMap<>();

    public Task save(Task task) {
        tasks.put(task.getId(), task);
        return task;
    }

    public List<Task> findByUserId(String userId) {
        return tasks.values()
                    .stream()
                    .filter(t -> Objects.equals(t.getUserId(), userId) && !t.isDeleted())
                    .toList();
    }

    public List<Task> findByUserIdPending(String userId) {
        return tasks.values()
                    .stream()
                    .filter(t -> t.getUserId().equals(userId) && !t.isFinished() && !t.isDeleted())
                    .toList();
    }

    public void delete(UUID taskId) {
        Optional.ofNullable(tasks.get(taskId)).ifPresent(t -> t.setDeleted(true));
    }

    @Override
    public List<Task> findInvalidTargets() {
        return List.of();
    }
}
