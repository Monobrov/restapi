package ru.tasks.restapi.api;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.tasks.restapi.data.Notification;
import ru.tasks.restapi.service.NotificationService;

import java.util.List;

@RestController
@RequestMapping("${api.prefix}/notifications")
@RequiredArgsConstructor
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @GetMapping
    public ResponseEntity<List<Notification>> getNotifications(@RequestParam("userId") String userId, @RequestParam(value = "pending") Boolean pending) {
        List<Notification> notifications = pending ? notificationService.findByUserIdPending(userId) : notificationService.findByUserId(userId);
        return ResponseEntity.ok(notifications);
    }
}
