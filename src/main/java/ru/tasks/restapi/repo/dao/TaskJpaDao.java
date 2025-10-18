package ru.tasks.restapi.repo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import ru.tasks.restapi.data.Task;

import java.util.List;
import java.util.UUID;

public interface TaskJpaDao extends JpaRepository<Task, UUID> {

    List<Task> findByUserId(String userId);

    @Query("select t from Task t where t.userId = ?1 and t.isFinished = false and t.isDeleted = false")
    List<Task> findByUserIdAndPending(String userId);

    @Modifying
    @Query("update Task t set t.isDeleted = true where t.id = :taskId")
    void setDeleted(UUID taskId);

    @Query("select t from Task t where t.target <= current_timestamp and t.isFinished = false and t.isDeleted = false")
    List<Task> findInvalidTargets();
}
