name := """akkademy-db-client-scala"""

version := "1.0"

scalaVersion := "2.13.18"

lazy val pekkoVersion = "1.7.1"


// Change this to another test framework if you prefer
libraryDependencies ++= Seq(
  "com.akkademy-db"   %% "akkademy-db-scala" % "0.0.1-SNAPSHOT",
  "org.scalatest" %% "scalatest" % "3.2.20" % "test"
)

// Uncomment to use Akka
//libraryDependencies += "org.apache.pekko" %% "pekko-actor" % pekkoVersion

