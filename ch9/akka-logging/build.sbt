name := """akka-logging"""

version := "1.0"

scalaVersion := "2.13.18"

lazy val pekkoVersion = "1.7.1"

libraryDependencies ++= Seq(
  "org.apache.pekko" %% "pekko-actor" % pekkoVersion,
  "ch.qos.logback" % "logback-classic" % "1.3.16" % "runtime",
  "org.apache.pekko" %% "pekko-slf4j" % pekkoVersion,
  "org.apache.pekko" %% "pekko-testkit" % pekkoVersion % "test",
  "org.scalatest" %% "scalatest" % "3.2.20" % "test")
