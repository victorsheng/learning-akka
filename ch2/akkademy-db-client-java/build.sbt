name := """akkademy-db-client-java"""

version := "1.0"

scalaVersion := "2.13.18"

lazy val pekkoVersion = "1.7.1"

libraryDependencies ++= Seq(
  // Uncomment to use Pekko
  //"org.apache.pekko" %% "pekko-actor" % pekkoVersion,
  "com.akkademy-db"   %% "akkademy-db-java"     % "0.0.1-SNAPSHOT",
  "junit"             % "junit"           % "4.13.2" % "test",
  "com.github.sbt"    % "junit-interface" % "0.13.3" % "test"
)
