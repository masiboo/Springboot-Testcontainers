package com.example.springboot_testcontainers

import com.example.springboot_testcontainers.model.User
import com.example.springboot_testcontainers.repository.UserRepository
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.MediaType
import org.springframework.test.context.DynamicPropertyRegistry
import org.springframework.test.context.DynamicPropertySource
import org.springframework.test.web.servlet.MockMvc
import org.springframework.transaction.annotation.Transactional
import org.testcontainers.containers.PostgreSQLContainer
import org.testcontainers.junit.jupiter.Container
import org.testcontainers.junit.jupiter.Testcontainers

import java.util.UUID

import org.hamcrest.Matchers.is
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders._
import org.springframework.test.web.servlet.result.MockMvcResultMatchers._

@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
@Transactional
class UserAdvancedIntegrationTest {

  @Autowired
  private var mockMvc: MockMvc = _

  @Autowired
  private var userRepository: UserRepository = _

  @Test
  def testCreateUser(): Unit = {
    mockMvc.perform(post("/api/v1/users")
      .contentType(MediaType.APPLICATION_JSON)
      .content("{\"name\":\"Alice\",\"email\":\"alice@example.com\"}"))
      .andExpect(status().isCreated())
      .andExpect(jsonPath("$.name", is("Alice")))

    val saved = userRepository.findAll().get(0)
    assert(saved.getEmail == "alice@example.com")
  }

  @Test
  def testUpdateUser(): Unit = {
    val user = new User()
    user.setName("Old Name")
    user.setEmail("old@example.com")
    userRepository.save(user)

    mockMvc.perform(put("/api/v1/users/" + user.getId)
      .contentType(MediaType.APPLICATION_JSON)
      .content("{\"name\":\"New Name\",\"email\":\"new@example.com\"}"))
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.name", is("New Name")))
  }

  @Test
  def testDeleteUser(): Unit = {
    val user = new User()
    user.setName("ToDelete")
    user.setEmail("delete@example.com")
    userRepository.save(user)

    mockMvc.perform(delete("/api/v1/users/" + user.getId))
      .andExpect(status().isNoContent())

    assert(userRepository.findById(user.getId).isEmpty)
  }
}

object UserAdvancedIntegrationTest {
  @Container
  val postgres: PostgreSQLContainer[_] = {
    val container = new PostgreSQLContainer("postgres:15")
    container.withDatabaseName("testdb")
    container.withUsername("test")
    container.withPassword("test")
    container
  }

  @DynamicPropertySource
  def overrideProperties(registry: DynamicPropertyRegistry): Unit = {
    registry.add("spring.datasource.url", () => postgres.getJdbcUrl)
    registry.add("spring.datasource.username", () => postgres.getUsername)
    registry.add("spring.datasource.password", () => postgres.getPassword)
    registry.add("spring.jpa.hibernate.ddl-auto", () => "create-drop")
  }
}
