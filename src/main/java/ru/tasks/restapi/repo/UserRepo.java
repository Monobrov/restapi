package ru.tasks.restapi.repo;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import ru.tasks.restapi.data.User;

import java.util.LinkedHashMap;
import java.util.Map;

@Repository
@Deprecated
@Profile("default")
public class UserRepo implements IUserRepo {

    private final Map<String, User> users = new LinkedHashMap<>();

    public User save(User user) {
        return users.computeIfAbsent(user.getLogin(), l -> {
            users.put(l, user);
            return user;
        });
    }

    public User findByLogin(String login) {
        return users.get(login);
    }
}
