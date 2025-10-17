package ru.tasks.restapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.tasks.restapi.data.Notification;
import ru.tasks.restapi.repo.NotificationRepo;

import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepo notificationRepo;

    public List<Notification> findByUserId(String userId) {
        return notificationRepo.findByUserId(userId);
    }

    public List<Notification> findByUserIdPending(String userId) {
        return notificationRepo.findByUserIdPending(userId);
    }

    public Notification save(Notification notification) {
        return notificationRepo.save(notification);
    }
}
