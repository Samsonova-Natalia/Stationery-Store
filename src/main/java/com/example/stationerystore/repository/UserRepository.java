package com.example.stationerystore.repository;

import com.example.stationerystore.model.User;
import com.example.stationerystore.model.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByRole(UserRole role);

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);
}