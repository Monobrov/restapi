package ru.tasks.restapi.repo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.tasks.restapi.data.User;

import java.util.UUID;

public interface UserJpaDao extends JpaRepository<User, UUID> {

    User findByLogin(String login);
}
