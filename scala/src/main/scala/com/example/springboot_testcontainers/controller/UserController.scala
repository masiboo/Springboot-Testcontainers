package com.example.springboot_testcontainers.controller

import com.example.springboot_testcontainers.dto.UserDto
import com.example.springboot_testcontainers.service.UserService
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation._

import java.net.URI
import java.util.UUID

@RestController
@RequestMapping(Array("/api/v1/users"))
class UserController(userService: UserService) {

  @GetMapping
  def getAllUsers: ResponseEntity[java.util.List[UserDto]] = {
    ResponseEntity.ok(userService.getAllUsers)
  }

  @GetMapping(Array("/{id}"))
  def getUserById(@PathVariable id: UUID): ResponseEntity[UserDto] = {
    ResponseEntity.ok(userService.getUserById(id))
  }

  @PostMapping
  def createUser(@Valid @RequestBody userDto: UserDto): ResponseEntity[UserDto] = {
    val created = userService.createUser(userDto)
    ResponseEntity.created(URI.create("/api/v1/users/" + created.getId)).body(created)
  }

  @PutMapping(Array("/{id}"))
  def updateUser(@PathVariable id: UUID, @Valid @RequestBody userDto: UserDto): ResponseEntity[UserDto] = {
    ResponseEntity.ok(userService.updateUser(id, userDto))
  }

  @DeleteMapping(Array("/{id}"))
  def deleteUser(@PathVariable id: UUID): ResponseEntity[Void] = {
    userService.deleteUser(id)
    ResponseEntity.noContent().build()
  }
}
