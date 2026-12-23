name := """akka-agent"""

version := "1.0"

scalaVersion := "2.13.18"

lazy val pekkoVersion = "1.7.1"

libraryDependencies ++= Seq(
  "org.apache.pekko" %% "pekko-actor" % pekkoVersion,
  "org.scala-stm" %% "scala-stm" % "0.11.1",
  "org.apache.pekko" %% "pekko-testkit" % pekkoVersion % "test",
  "org.scalatest" %% "scalatest" % "3.2.20" % "test")
