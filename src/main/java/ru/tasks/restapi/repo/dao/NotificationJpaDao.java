package ru.tasks.restapi.repo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.tasks.restapi.data.Notification;

import java.util.List;
import java.util.UUID;

public interface NotificationJpaDao extends JpaRepository<Notification, UUID> {

    List<Notification> findByUserId(String userId);

    @Query("select n from Notification n where n.userId = :userId and n.isNew = true")
    List<Notification> findByUserIdAndPending(String userId);
}
