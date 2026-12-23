name := "akkademy-db-scala"

organization := "com.akkademy-db"

version := "0.0.1-SNAPSHOT"

scalaVersion := "2.13.18"

lazy val pekkoVersion = "1.7.1"

libraryDependencies ++= Seq(
  "org.apache.pekko" %% "pekko-actor" % pekkoVersion,
  "org.apache.pekko" %% "pekko-cluster" % pekkoVersion,
  "org.apache.pekko" %% "pekko-cluster-tools" % pekkoVersion,
  "com.syncthemall" % "boilerpipe" % "1.2.2",
  "com.jason-goodwin" % "better-monads" % "0.2.0",
  "org.apache.pekko" %% "pekko-testkit" % pekkoVersion % "test",
  "org.scalatest" %% "scalatest" % "3.2.20" % "test"
)

// sbt 1.x 的 run 默认使用打好的 jar，下面的过滤会剔除 application.conf；改为直接用 classes 目录运行
Compile / run := Defaults.runTask(Runtime / fullClasspath, Compile / run / mainClass, Compile / run / runner).evaluated

Compile / packageBin / mappings ~= { _.filterNot { case (_, name) =>
  Seq("application.conf").contains(name)
}}

//
//name := "article-parse-server-java"
//
//organization := "com.akkademy-db"
//
//version := "0.0.1-SNAPSHOT"
//
//scalaVersion := "2.11.1"
//
//
//
//libraryDependencies ++= Seq(
//  "com.typesafe.akka" %% "akka-actor" % "2.3.7",
//  "com.typesafe.akka" %% "akka-cluster" % "2.3.7",
//  "com.typesafe.akka" %% "akka-contrib" % "2.3.7",
//  "com.syncthemall" % "boilerpipe" % "1.2.2",
//  "com.jason-goodwin" % "better-monads" % "0.2.0",
//  "com.typesafe.akka" %% "akka-testkit" % "2.3.6" % "test",
//  "junit"             % "junit"           % "4.11"  % "test",
//  "com.novocode"      % "junit-interface" % "0.10"  % "test"
//)
//
//mappings in (Compile, packageBin) ~= { _.filterNot { case (_, name) =>
//  Seq("application.conf").contains(name)
//}}