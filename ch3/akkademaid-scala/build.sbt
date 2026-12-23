name := """akkademaid-scala"""

version := "1.0"

scalaVersion := "2.13.18"

lazy val pekkoVersion = "1.7.1"

libraryDependencies ++= Seq(
  "com.akkademy-db"   %% "akkademy-db-scala"     % "0.0.1-SNAPSHOT",
  "com.syncthemall" % "boilerpipe" % "1.2.2",
  "org.scalatest" %% "scalatest" % "3.2.20" % "test",
  "org.apache.pekko" %% "pekko-testkit" % pekkoVersion % "test"
)
