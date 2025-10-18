package ru.tasks.restapi.repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ru.tasks.restapi.data.Notification;
import ru.tasks.restapi.repo.dao.NotificationJpaDao;

import java.util.List;

@Repository
@Profile("prod")
public class DbNotificationRepo implements INotificationRepo {

    @Autowired
    private NotificationJpaDao dao;

    @Override
    @Transactional
    public List<Notification> findByUserId(String userId) {
        return dao.findByUserId(userId);
    }

    @Override
    @Transactional
    public List<Notification> findByUserIdPending(String userId) {
        return dao.findByUserIdAndPending(userId);
    }

    @Override
    @Transactional
    public Notification save(Notification notification) {
        return dao.saveAndFlush(notification);
    }
}
