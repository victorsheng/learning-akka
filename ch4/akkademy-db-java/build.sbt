name := "akkademy-db-java"

organization := "com.akkademy-db"

version := "0.1.0-SNAPSHOT" //Version bump - add list, connected msg

scalaVersion := "2.13.18"

lazy val pekkoVersion = "1.7.1"

libraryDependencies ++= Seq(
  "org.apache.pekko" %% "pekko-actor" % pekkoVersion,
  "org.apache.pekko" %% "pekko-remote" % pekkoVersion,
  "org.apache.pekko" %% "pekko-testkit" % pekkoVersion % "test",
  "junit"             % "junit"           % "4.13.2"  % "test",
  "com.github.sbt"    % "junit-interface" % "0.13.3"  % "test"
)

// sbt 1.x 的 run 默认使用打好的 jar，下面的过滤会剔除 application.conf；改为直接用 classes 目录运行
Compile / run := Defaults.runTask(Runtime / fullClasspath, Compile / run / mainClass, Compile / run / runner).evaluated

Compile / packageBin / mappings ~= { _.filterNot { case (_, name) =>
  Seq("application.conf").contains(name)
}}
