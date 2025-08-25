package com.example.springboot_testcontainers.model

import jakarta.persistence._
import jakarta.validation.constraints.{Email, NotBlank}

import java.util.UUID
import scala.beans.BeanProperty

import scala.annotation.meta.field

@Entity
@Table(name = "users")
case class User(
                 @(Id @field)
                 @(GeneratedValue @field)(strategy = GenerationType.UUID)
                 @(Column @field)(updatable = false, nullable = false)
                 @BeanProperty
                 var id: UUID,

                 @(NotBlank @field)
                 @BeanProperty
                 var name: String,

                 @(Email @field)
                 @(Column @field)(unique = true)
                 @BeanProperty
                 var email: String
               ) {
  def this() = this(null, "", "")
}
