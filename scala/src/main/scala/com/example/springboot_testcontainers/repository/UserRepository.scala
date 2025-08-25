package com.example.springboot_testcontainers.repository

import com.example.springboot_testcontainers.model.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

import java.util.UUID

@Repository
trait UserRepository extends JpaRepository[User, UUID] {

}
