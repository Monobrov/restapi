package ru.tasks.restapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.tasks.restapi.data.Task;
import ru.tasks.restapi.data.model.TaskDto;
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
    public List<Task> findByUserId(String userId) {
        return taskRepo.findByUserId(userId);
    }

    @Transactional
    public List<Task> findByUserIdPending(String userId) {
        return taskRepo.findByUserIdPending(userId);
    }

    @Transactional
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
    public void delete(UUID taskId) {
        taskRepo.delete(taskId);
    }
}
