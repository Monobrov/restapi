package ru.tasks.restapi.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.tasks.restapi.data.Task;
import ru.tasks.restapi.data.model.TaskDto;
import ru.tasks.restapi.service.TaskService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("${api.prefix}/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping
    public ResponseEntity<List<Task>> getTasks(@RequestParam("userId") String userId, @RequestParam(value = "pending") Boolean pending) {
        List<Task> tasks = pending ? taskService.findByUserIdPending(userId) : taskService.findByUserId(userId);
        return ResponseEntity.ok(tasks);
    }

    @PostMapping
    public ResponseEntity<Task> create(@RequestBody TaskDto dto) {
        return new ResponseEntity<>(taskService.save(dto), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        taskService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
