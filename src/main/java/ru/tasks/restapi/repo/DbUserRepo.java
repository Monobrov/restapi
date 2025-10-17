package ru.tasks.restapi.repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ru.tasks.restapi.data.User;
import ru.tasks.restapi.repo.dao.UserJpaDao;

@Repository
@Profile("prod")
public class DbUserRepo implements IUserRepo {

    @Autowired
    private UserJpaDao dao;

    @Override
    @Transactional
    public User save(User user) {
        return dao.saveAndFlush(user);
    }

    @Override
    @Transactional
    public User findByLogin(String login) {
        return dao.findByLogin(login);
    }
}
