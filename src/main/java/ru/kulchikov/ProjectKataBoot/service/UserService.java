package ru.kulchikov.ProjectKataBoot.service;



import ru.kulchikov.ProjectKataBoot.model.User;

import java.util.List;

public interface UserService {
    List<User> getAllUsers();

    void save(User user);

    User getUserById(int id);

    void update(User user);

    void delete(int id);
}
