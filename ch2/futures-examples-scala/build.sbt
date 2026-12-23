name := """futures-examples"""

version := "1.0"

scalaVersion := "2.13.18"

lazy val pekkoVersion = "1.7.1"

libraryDependencies ++= Seq(
  "org.apache.pekko" %% "pekko-actor" % pekkoVersion,
  "org.scalatest" %% "scalatest" % "3.2.20" % "test",
  "org.apache.pekko" %% "pekko-testkit" % pekkoVersion % "test",
  "junit"             % "junit"           % "4.13.2" % "test",
  "com.github.sbt"    % "junit-interface" % "0.13.3" % "test"
)