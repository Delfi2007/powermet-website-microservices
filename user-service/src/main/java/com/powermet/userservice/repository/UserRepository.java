package com.powermet.userservice.repository;

import com.powermet.userservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByUsername(String username);
    Optional<User> findByMeterSerialNumber(String meterSerialNumber);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
}