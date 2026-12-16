package com.example.stationerystore.service;

import com.example.stationerystore.model.User;
import com.example.stationerystore.model.UserRole;
import java.util.List;
import java.util.Optional;

public interface UserService {

    User createUser(User user);

    Optional<User> findUserById(Long id);

    List<User> findAllUsers();

    void deleteUser(Long id);

    User updateUser(Long id, User updatedUser);

    List<User> findUsersByRole(UserRole role);

    Optional<User> findUserByUsername(String username);
}