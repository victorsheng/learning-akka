name := """akkademaid-client-java"""

version := "1.0"

scalaVersion := "2.13.18"

lazy val pekkoVersion = "1.7.1"

libraryDependencies ++= Seq(
  "org.apache.pekko" %% "pekko-actor" % pekkoVersion,
  "org.apache.pekko" %% "pekko-cluster" % pekkoVersion,
  "org.apache.pekko" %% "pekko-cluster-tools" % pekkoVersion,
  "junit"             % "junit"           % "4.13.2"  % "test",
  "com.github.sbt"    % "junit-interface" % "0.13.3"  % "test"
)
