package ru.tasks.restapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import ru.tasks.restapi.data.Task;

import java.util.List;

@Service
public class TaskScheduledService {

    @Autowired
    private TaskService taskService;

    @Scheduled(fixedRate = 3600000)
    public void checkTargets() {
        List<Task> tasks = taskService.findInvalidTargets();
        taskService.deleteInvalidTargets(tasks);
    }
}
