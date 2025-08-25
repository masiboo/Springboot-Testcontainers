package com.example.springboot_testcontainers.service

import com.example.springboot_testcontainers.dto.UserDto
import com.example.springboot_testcontainers.model.User
import com.example.springboot_testcontainers.repository.UserRepository
import org.springframework.stereotype.Service

import java.util.UUID
import scala.jdk.CollectionConverters._

@Service
class UserService(userRepository: UserRepository) {

  def getAllUsers: java.util.List[UserDto] = {
    userRepository.findAll().asScala.map(toDto).asJava
  }

  def getUserById(id: UUID): UserDto = {
    toDto(userRepository.findById(id).orElseThrow())
  }

  def createUser(dto: UserDto): UserDto = {
    val user = new User()
    user.setName(dto.getName)
    user.setEmail(dto.getEmail)
    val saved = userRepository.save(user)
    toDto(saved)
  }

  def updateUser(id: UUID, dto: UserDto): UserDto = {
    val user = userRepository.findById(id).orElseThrow()
    user.setName(dto.getName)
    user.setEmail(dto.getEmail)
    toDto(userRepository.save(user))
  }

  def deleteUser(id: UUID): Unit = {
    userRepository.deleteById(id)
  }

  private def toDto(user: User): UserDto = {
    val dto = new UserDto()
    dto.setId(user.getId)
    dto.setName(user.getName)
    dto.setEmail(user.getEmail)
    dto
  }
}
