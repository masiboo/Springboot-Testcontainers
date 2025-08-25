package com.example.springboot_testcontainers

import org.springframework.boot.SpringApplication

object TestSpringbootTestcontainersApplication extends App {
  val sources: Array[Class[_]] = Array(classOf[SpringbootTestcontainersApplication], classOf[TestcontainersConfiguration])
  SpringApplication.run(sources, args)
}
