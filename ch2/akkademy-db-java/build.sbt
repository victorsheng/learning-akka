name := "akkademy-db-java"

organization := "com.akkademy-db"

version := "0.0.1-SNAPSHOT"

scalaVersion := "2.13.18"

lazy val pekkoVersion = "1.7.1"

libraryDependencies ++= Seq(
  "org.apache.pekko" %% "pekko-actor" % pekkoVersion,
  "org.apache.pekko" %% "pekko-remote" % pekkoVersion,
  "org.apache.pekko" %% "pekko-testkit" % pekkoVersion % "test",
  "junit"             % "junit"           % "4.13.2" % "test",
  "com.github.sbt"    % "junit-interface" % "0.13.3" % "test"
)

mappings in (Compile, packageBin) ~= { _.filterNot { case (_, name) =>
  Seq("application.conf").contains(name)
}}

// sbt 1.x 的 run 默认使用打好的 jar，会套用上面的过滤规则丢掉 application.conf；
// 让 sbt run 直接使用 classes 目录（打包发布的 jar 仍然不含 application.conf）
Compile / run := Defaults.runTask(Runtime / fullClasspath, Compile / run / mainClass, Compile / run / runner).evaluated
