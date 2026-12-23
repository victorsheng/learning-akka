name := """mailbox-demo-scala"""

version := "1.0"

scalaVersion := "2.13.18"

lazy val pekkoVersion = "1.7.1"

libraryDependencies ++= Seq(
  "org.apache.pekko" %% "pekko-actor" % pekkoVersion,
  "org.apache.pekko" %% "pekko-testkit" % pekkoVersion % "test",
  "org.scalatest" %% "scalatest" % "3.2.20" % "test")
