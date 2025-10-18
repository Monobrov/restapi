package ru.tasks.restapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.tasks.restapi.data.Task;
import ru.tasks.restapi.data.model.TaskDto;
import ru.tasks.restapi.messaging.TaskEvent;
import ru.tasks.restapi.repo.ITaskRepo;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static ru.tasks.restapi.Utils.randomId;

@Service
public class TaskService {

    @Autowired
    private ITaskRepo taskRepo;

    @Transactional
    @Cacheable(value = "tasks", key = "#userId", condition = "#userId != null")
    public List<Task> findByUserId(String userId) {
        return taskRepo.findByUserId(userId);
    }

    @Transactional
    @Cacheable(value = "taskspending", key = "#userId", condition = "#userId != null")
    public List<Task> findByUserIdPending(String userId) {
        return taskRepo.findByUserIdPending(userId);
    }

    @TaskEvent
    @Transactional
    @CacheEvict(value = {"tasks", "taskspending"}, allEntries = true)
    public Task save(TaskDto dto) {
        Task task = new Task();
        task.setId(randomId());
        task.setUserId(dto.getUserId());
        task.setTitle(dto.getTitle());
        task.setTarget(dto.getTarget());
        task.setFinished(false);
        task.setDeleted(false);
        task.setCreated(LocalDateTime.now());
        return taskRepo.save(task);
    }

    @Transactional
    @CacheEvict(value = {"tasks", "taskspending"}, allEntries = true)
    public void delete(UUID taskId) {
        taskRepo.delete(taskId);
    }

    @Transactional
    public List<Task> findInvalidTargets() {
        return taskRepo.findInvalidTargets();
    }

    @Async
    @Transactional
    public void deleteInvalidTargets(List<Task> tasks) {
        for (Task task : tasks) {
            taskRepo.delete(task.getId());
        }
    }
}
