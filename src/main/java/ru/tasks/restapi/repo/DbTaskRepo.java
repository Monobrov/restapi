package ru.tasks.restapi.repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ru.tasks.restapi.data.Task;
import ru.tasks.restapi.repo.dao.TaskJpaDao;

import java.util.List;
import java.util.UUID;

@Repository
@Profile("prod")
public class DbTaskRepo implements ITaskRepo {

    @Autowired
    private TaskJpaDao dao;

    @Override
    @Transactional
    public Task save(Task task) {
        return dao.saveAndFlush(task);
    }

    @Override
    @Transactional
    public List<Task> findByUserId(String userId) {
        return dao.findByUserId(userId);
    }

    @Override
    @Transactional
    public List<Task> findByUserIdPending(String userId) {
        return dao.findByUserIdAndPending(userId);
    }

    @Override
    @Transactional
    public void delete(UUID taskId) {
        dao.setDeleted(taskId);
    }

    @Override
    @Transactional
    public List<Task> findInvalidTargets() {
        return dao.findInvalidTargets();
    }
}
