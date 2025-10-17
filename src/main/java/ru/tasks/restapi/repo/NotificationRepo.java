package ru.tasks.restapi.repo;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import ru.tasks.restapi.data.Notification;

import java.util.ArrayList;
import java.util.List;

@Repository
@Deprecated
@Profile("default")
public class NotificationRepo implements INotificationRepo {

    private final List<Notification> notifications = new ArrayList<>();

    public List<Notification> findByUserId(String userId) {
        return notifications.stream().filter(n -> n.getUserId().equals(userId)).toList();
    }

    public List<Notification> findByUserIdPending(String userId) {
        return notifications.stream().filter(n -> n.getUserId().equals(userId) && n.isNew()).toList();
    }

    public Notification save(Notification notification) {
        notifications.add(notification);
        return notification;
    }
}
