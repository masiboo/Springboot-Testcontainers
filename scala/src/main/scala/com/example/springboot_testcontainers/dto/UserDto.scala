package com.example.springboot_testcontainers.dto

import jakarta.validation.constraints.{Email, NotBlank}

import java.util.UUID
import scala.beans.BeanProperty

case class UserDto(
                    @BeanProperty
                    var id: UUID,

                    @NotBlank
                    @BeanProperty
                    var name: String,

                    @Email
                    @BeanProperty
                    var email: String
                  ) {
  def this() = this(null, "", "")
}
