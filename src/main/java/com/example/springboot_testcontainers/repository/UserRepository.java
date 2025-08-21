package com.example.springboot_testcontainers.repository;
import com.example.springboot_testcontainers.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

}
