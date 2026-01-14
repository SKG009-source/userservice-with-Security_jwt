package com.java.microservice.user_service.repository;

import com.java.microservice.user_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);

    Optional<User> findByEmail(String email);

    // FIXED
    Optional<User> findByName(String name);

    // FIXED
    Optional<User> findByMobile(String mobile);
}
