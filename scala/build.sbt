
ThisBuild / version := "0.0.1-SNAPSHOT"
ThisBuild / scalaVersion := "2.13.8"

lazy val root = (project in file("."))
  .settings(
    name := "springboot-testcontainers-scala",
    libraryDependencies ++= Seq(
      "org.springframework.boot" % "spring-boot-starter-data-jpa" % "3.1.0",
      "org.springframework.boot" % "spring-boot-starter-web" % "3.1.0",
      "org.postgresql" % "postgresql" % "42.6.0",
      "jakarta.validation" % "jakarta.validation-api" % "3.0.2",
      "org.springframework.boot" % "spring-boot-starter-test" % "3.1.0" % Test,
      "org.springframework.boot" % "spring-boot-testcontainers" % "3.1.0" % Test,
      "org.testcontainers" % "junit-jupiter" % "1.18.3" % Test,
      "org.testcontainers" % "postgresql" % "1.18.3" % Test,
      "org.scalatest" %% "scalatest" % "3.2.15" % Test,
      "org.scalatestplus" %% "junit-5-10" % "3.3.0.0-alpha.1" % Test
    )
  )
