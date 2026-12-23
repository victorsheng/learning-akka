# learning-akka（Apache Pekko 版）

《Learning Akka》随书示例，已从 Akka 迁移到 [Apache Pekko](https://pekko.apache.org/)。Pekko 是 Akka 2.6 的开源分支，采用 Apache 2.0 协议；Akka 从 2.7 起改用 BSL 协议。

- Pekko 官方文档：https://pekko.apache.org/docs/pekko/1.7/
- Akka 官方文档：https://doc.akka.io/
- 原仓库：https://github.com/jasongoodwin/learning-akka/

## Akka 是什么

Akka 是 JVM 上的并发与分布式工具包，核心是 Actor 模型：

- **Actor**：状态和行为的封装单元，状态不对外共享，只能通过消息交互。
- **邮箱**：发给 Actor 的消息先排队，再逐条处理，所以 Actor 内部通常不需要加锁。
- **监督**：父 Actor 决定子 Actor 失败后是恢复、重启还是停止，把容错逻辑和业务逻辑分开。
- **位置透明**：本地和远程 Actor 都通过 `ActorRef` 收发消息，代码写法一致，但网络延迟和丢消息仍要自己考虑。

在 Actor 之上，还有 Cluster（集群）、Persistence（事件溯源）、Streams（带背压的流处理）和 HTTP 等模块。本仓库沿用原书的 Classic Actor API；新项目建议用 Typed API，它能在编译期检查消息类型。

## 发展历程

| 时间 | 事件 |
| --- | --- |
| 1973 | Hewitt、Bishop、Steiger 发表 [Actor 模型论文](https://ijcai.org/proceedings/1973/31) |
| 1986 | Erlang 在 Ericsson 诞生，后来成为 Akka 的主要灵感来源（[维基百科](https://en.wikipedia.org/wiki/Erlang_(programming_language))） |
| 2009 | Jonas Bonér 发布 Akka 首个公开版本（[维基百科](https://en.wikipedia.org/wiki/Akka_(toolkit))） |
| 2011-05 | [Typesafe 成立](https://www.globenewswire.com/en/news-release/2011/05/12/1033166/0/en/Scala-Creator-Launches-Typesafe-to-Commercialize-Modern-Application-Platform-for-Multicore-and-Cloud-Computing.html)，为 Scala 和 Akka 提供商业支持 |
| 2012-03 | Akka 2.0 发布。此后 Scala 标准库自带的 actors [被弃用，由 Akka 取代](https://www.scala-lang.org/api/2.11.12/scala-actors/scala/actors/package.html) |
| 2016-02 | Typesafe [改名 Lightbend](https://www.infoq.com/news/2016/03/typesafe-to-lightbend) |
| 2019-11 | [Akka 2.6](https://akka.io/blog/news/2019/11/06/akka-2.6.0-released) 发布，Typed API 成为主推 API |
| 2022-09 | Lightbend 宣布 Akka 从 2.7 起[由 Apache 2.0 改用 BSL 1.1](https://akka.io/blog/why-we-are-changing-the-license-for-akka) |
| 2022-10 | 社区从 Akka 2.6.x 分出 Pekko，[进入 Apache 孵化器](https://incubator.apache.org/projects/pekko.html) |
| 2023-07 | [Pekko 1.0.0](https://www.mail-archive.com/announce@apache.org/msg08350.html) 发布 |
| 2023-09 | Akka 2.6 [停止维护](https://playframework.com/documentation/3.0.x/General) |
| 2024-03 | Pekko [毕业为 Apache 顶级项目](https://incubator.apache.org/projects/pekko.html) |
| 2024-11 | Lightbend [改名 Akka](https://akka.io/blog/lightbend-is-now-akka)，并发布 Akka 3 和 Akka SDK |
| 2025-07 | Akka 推出 [Agentic Platform](https://akka.io/blog)，重心转向 AI Agent 系统 |
| 2026-11 | [Akka 2.11](https://github.com/akka/akka-core/releases) 和 [Pekko 2.0](https://pekko.apache.org/docs/pekko/current/release-notes/releases-2.0.html) 先后发布 |

## 现状：Akka 与 Pekko

以下信息核对于 2026-12-23。

| | Akka | Apache Pekko |
| --- | --- | --- |
| 维护方 | Akka 公司（原 Lightbend） | Apache 软件基金会 |
| 许可证 | BSL 1.1，每个版本发布 3 年后转为 Apache 2.0 | Apache 2.0 |
| 核心库最新稳定版 | 2.11.2 | 2.0.0，1.x 为 1.7.1 |
| 包名 | `akka.*` | `org.apache.pekko.*` |
| 方向 | 商业平台、AI Agent | 社区维护的通用工具包 |

- **Akka 的生产使用**：开发和测试免费，生产环境一般需要商业许可。2022 年的公告称年营收低于 2500 万美元的早期公司可免费使用，但具体条件可能调整，请以[官方 FAQ](https://akka.io/bsl-license-faq) 为准。
- **Pekko 2.0**：要求 Java 17 以上，不再支持 Scala 2.12，与 1.x 二进制不兼容。本仓库使用 JDK 8，因此停留在 1.7.1。
- **两者不等价**：Pekko 从 2.6.x 分出后独立演进，不能假定 Akka 2.7 之后的新特性在 Pekko 里都有。

知名项目的选择：

- **Flink**：1.18 起 RPC 框架[由 Akka 换成 Pekko](https://nightlies.apache.org/flink/flink-docs-master/release-notes/flink-1.18/)。
- **Play Framework**：3.0 [换用 Pekko](https://playframework.com/documentation/3.0.x/General)，2.9 仍基于 Akka 2.6。
- **Spark**：早在 2.0 就[移除了 Akka 依赖](https://spark.apache.org/releases/spark-release-2-0-0.html)，与改许可证无关。

## 评价

### 业界观点

- **能力受认可**：Alexandru Nedelcu 认为 Akka 很出色，是不少人选择 Scala 的重要原因；但在[同一篇文章](https://alexn.org/blog/2022/09/07/akka-is-moving-away-from-open-source/)里，他也批评 BSL 不是开源许可证。
- **改许可证的理由**：Jonas Bonér 在[公告](https://akka.io/blog/why-we-are-changing-the-license-for-akka)中解释，这是为了项目能持续发展，让受益的大公司分担投入。
- **不容易被简单替代**：SoftwareMill [用虚拟线程实现过简易 actor](https://softwaremill.com/protecting-state-using-virtual-threads/)，认为它离 Akka 的监督、远程通信等生产级能力还很远。
- **消息可能丢失**：[官方文档](https://doc.akka.io/libraries/akka-core/current/general/message-delivery-reliability.html)写明默认投递语义是 at-most-once，且只保证同一对收发者之间的消息顺序。需要可靠投递时，要自己加确认、重试和幂等。

### 本仓库的看法

以下是整理时的主观判断，供选型参考。

**优点**：并发模型清晰，有状态的并发逻辑好写；监督、集群、分片、持久化自成体系；Actor 模型的思想可以迁移到 Erlang、Orleans 等技术。

**缺点**：概念多，上手慢；消息异步流转，调用栈断开，排查问题比同步代码费力；Classic API 的消息没有类型约束，写错了要到运行时才发现；改许可证后，选型还要多考虑一层法务和生态分裂的风险。

**适合**：大量有状态实体（设备、会话、游戏房间、订单），需要集群分片、故障隔离或长连接推送的系统。

**不太适合**：普通 CRUD 服务，或只是想并发调用几个接口。这类需求用虚拟线程、`CompletableFuture` 或 Scala `Future` 更简单。

**与其他方案相比**：

- **虚拟线程**：解决的是阻塞式代码的并发成本，不提供监督、集群和分片，与 Actor 是互补关系。
- **Erlang/OTP**：进程隔离和容错由虚拟机支持，更彻底；Akka/Pekko 的优势是能直接使用 JVM 生态。
- **Orleans**：.NET 平台的[虚拟 Actor](https://www.microsoft.com/en-us/research/project/orleans/)，由运行时管理 Actor 的激活和放置，使用更省心，手动控制的空间也更小。

**选型建议**：学习和新开源项目优先用 Pekko；需要厂商支持或 Akka 新平台能力时，再评估商业版 Akka；仍在用 Akka 2.6 的项目应尽快迁移，它已停止维护，而迁到 Pekko 1.x 主要是改包名和配置键。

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
