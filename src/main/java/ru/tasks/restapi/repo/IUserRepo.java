package ru.tasks.restapi.repo;

import ru.tasks.restapi.data.User;

public interface IUserRepo {

    User save(User user);

    User findByLogin(String login);
}