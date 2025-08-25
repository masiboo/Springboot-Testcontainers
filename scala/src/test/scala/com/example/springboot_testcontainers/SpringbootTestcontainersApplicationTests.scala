package com.example.springboot_testcontainers

import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import

@Import(Array(classOf[TestcontainersConfiguration]))
@SpringBootTest
class SpringbootTestcontainersApplicationTests {

  @Test
  def contextLoads(): Unit = {
  }

}
