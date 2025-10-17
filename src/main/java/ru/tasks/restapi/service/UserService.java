package ru.tasks.restapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.tasks.restapi.data.User;
import ru.tasks.restapi.data.model.UserDto;
import ru.tasks.restapi.repo.IUserRepo;

import static ru.tasks.restapi.Utils.randomId;

@Service
public class UserService {

    @Autowired
    private IUserRepo userRepo;

    @Transactional
    public User register(UserDto dto) {
        User user = new User();
        user.setId(randomId());
        user.setLogin(dto.getLogin());
        return userRepo.save(user);
    }

    @Transactional
    public User login(String username) {
        return userRepo.findByLogin(username);
    }
}
