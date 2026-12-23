name := """akkademaid-java"""

version := "1.0"

scalaVersion := "2.13.18"

lazy val pekkoVersion = "1.7.1"

libraryDependencies ++= Seq(
  "org.apache.pekko" %% "pekko-actor" % pekkoVersion,
  "com.jason-goodwin" % "better-monads" % "0.2.0",
  "com.syncthemall" % "boilerpipe" % "1.2.2",
  "junit"             % "junit"           % "4.13.2"  % "test",
  "com.github.sbt"    % "junit-interface" % "0.13.3"  % "test"
)
