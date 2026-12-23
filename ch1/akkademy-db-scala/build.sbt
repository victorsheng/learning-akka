name := """akkademy-db"""

version := "0.0.1-SNAPSHOT"

scalaVersion := "2.13.18"

lazy val pekkoVersion = "1.7.1"

libraryDependencies ++= Seq(
  "org.apache.pekko" %% "pekko-actor" % pekkoVersion,
  "org.apache.pekko" %% "pekko-testkit" % pekkoVersion % "test",
  "org.scalatest" %% "scalatest" % "3.2.20" % "test"
)

