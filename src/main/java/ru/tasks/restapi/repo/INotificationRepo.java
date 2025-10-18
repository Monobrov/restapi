package ru.tasks.restapi.repo;

import ru.tasks.restapi.data.Notification;

import java.util.List;

public interface INotificationRepo {

    List<Notification> findByUserId(String userId);

    List<Notification> findByUserIdPending(String userId);

    Notification save(Notification notification);
}
