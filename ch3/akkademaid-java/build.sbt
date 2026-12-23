name := """akkademaid-java"""

version := "1.0"

scalaVersion := "2.13.18"

lazy val pekkoVersion = "1.7.1"

libraryDependencies ++= Seq(
  "com.akkademy-db"   %% "akkademy-db-java"      % "0.0.1-SNAPSHOT",
  "com.syncthemall" % "boilerpipe" % "1.2.2",
  "junit"             % "junit"           % "4.13.2"  % "test",
  "com.github.sbt"    % "junit-interface" % "0.13.3"  % "test",
  "org.apache.pekko" %% "pekko-testkit" % pekkoVersion % "test"
)
