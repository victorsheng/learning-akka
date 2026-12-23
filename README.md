# learning-akka（Apache Pekko 版）

《Learning Akka》随书示例，已从 Akka 迁移到 [Apache Pekko](https://pekko.apache.org/)。Pekko 是 Akka 2.6 的开源分支，采用 Apache 2.0 协议；Akka 从 2.7 起改用 BSL 协议。

- Pekko 官方文档：https://pekko.apache.org/docs/pekko/1.7/
- Akka 官方文档：https://doc.akka.io/
- 原仓库：https://github.com/jasongoodwin/learning-akka/

## 版本

- JDK 8
- Scala 2.13.18
- sbt 1.13.2
- Pekko 1.7.1
- ScalaTest 3.2.20

## 目录

- `akka-quickstart-scala`：快速入门（Maven 工程）
- `ch1`：第一个 Actor
- `ch2`：Actor 与 Future，远程访问 akkademy-db
- `ch3`：Ask 与 Tell 两种消息模式
- `ch4`：Stash、Hotswap 与 FSM
- `ch5`：Router 与 Dispatcher
- `ch6`：集群与 Cluster Client
- `ch7`：有界邮箱与熔断器
- `ch8`：聊天室领域建模与测试
- `ch9`：Agent、Event Bus 与日志

`ch1`–`ch9` 下的每个子目录都是独立的 sbt 工程，仓库根目录没有聚合工程，需要进入具体工程再执行命令。

## 运行

安装 sbt（macOS）：

```bash
brew install sbt
```

编译并测试单个工程：

```bash
cd ch1/akkademy-db-scala
sbt test
```

Maven 工程：

```bash
mvn -f akka-quickstart-scala/pom.xml test
```

### 需要先准备的工程

- `ch2` 的客户端和 `ch3` 依赖 `ch2/akkademy-db-java`、`ch2/akkademy-db-scala`，`ch4` 的客户端依赖 `ch4/akkademy-db-java`、`ch4/akkademy-db-scala`。先在被依赖的工程里执行 `sbt publishLocal`。
- `ch2` 客户端的测试是集成测试，要先在对应的 `akkademy-db` 工程里执行 `sbt run`，再到客户端执行 `sbt test`。
- `ch6` 要先启动服务端，再运行客户端，步骤见 [ch6/README.md](ch6/README.md)。
- `ch2`、`ch4`、`ch6` 的服务端默认都用 2552 端口，不要同时启动。

## 与书中代码的差异

- 包名由 `akka.*` 改为 `org.apache.pekko.*`，配置根键由 `akka` 改为 `pekko`。
- 远程通信改用 Artery，地址由 `akka.tcp://` 改为 `pekko://`，端口配置为 `pekko.remote.artery.canonical.port`。
- Java Actor 改为实现 `createReceive()`。
- 跨进程的示例打开了 `allow-java-serialization`，仅供演示，生产环境应改用 Jackson 等序列化方式。
- Pekko 没有 `Agent`，`ch9/akka-agent` 内置了一个只覆盖示例用法的替代实现。
- 书中的 `activator` 命令已停止维护，统一改用 `sbt`。
