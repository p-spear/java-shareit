package ru.practicum.shareit.user;

import java.util.List;

public interface UserRepository {
    User save(User user);

    User update(User user);

    User findById(Long id);

    List<User> findAll();

    void deleteById(Long id);

    boolean existsByEmail(String email, Long excludeUserId);
}