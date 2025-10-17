package ru.tasks.restapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.tasks.restapi.data.Notification;
import ru.tasks.restapi.repo.INotificationRepo;

import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private INotificationRepo notificationRepo;

    @Transactional
    public List<Notification> findByUserId(String userId) {
        return notificationRepo.findByUserId(userId);
    }

    @Transactional
    public List<Notification> findByUserIdPending(String userId) {
        return notificationRepo.findByUserIdPending(userId);
    }

    @Transactional
    public Notification save(Notification notification) {
        return notificationRepo.save(notification);
    }
}
