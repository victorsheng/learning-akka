package com.example

/*
 * 原示例使用 akka-agent。Akka 2.5 起弃用、2.6 移除了 Agent，Apache Pekko 中也没有对应模块，
 * 官方建议改用普通 actor（或 Akka/Pekko Typed 的 Behavior）保存状态。
 * 为了保留本章的教学内容，这里只实现示例用到的部分：Agent(value) / Agent.create、send、get、apply。
 *   - 当前值保存在 AtomicReference 中，读取不阻塞；
 *   - 更新函数交给串行的 ExecutionContext，按提交顺序异步执行；
 *   - 与原 Agent 一样，在 STM 事务内调用 send 时，更新推迟到事务提交后才发出。
 */

import java.util.concurrent.ConcurrentLinkedQueue
import java.util.concurrent.atomic.{AtomicBoolean, AtomicReference}
import scala.concurrent.ExecutionContext
import scala.concurrent.stm.Txn

final class Agent[T](initialValue: T, ec: ExecutionContext) {
  private val value = new AtomicReference[T](initialValue)
  private val updater = new SerialExecutionContext(ec)

  def get(): T = value.get

  def apply(): T = get()

  def send(f: T => T): Unit = {
    val update: Runnable = () => value.set(f(value.get))
    Txn.findCurrent match {
      case Some(txn) => Txn.afterCommit(_ => updater.execute(update))(txn)
      case None      => updater.execute(update)
    }
  }
}

object Agent {
  def apply[T](initialValue: T)(implicit ec: ExecutionContext): Agent[T] = new Agent(initialValue, ec)

  // 供 Java 调用
  def create[T](initialValue: T, ec: ExecutionContext): Agent[T] = new Agent(initialValue, ec)
}

/** 在底层 ExecutionContext 上一次只执行一个任务，保持提交顺序 */
private final class SerialExecutionContext(underlying: ExecutionContext) extends ExecutionContext {
  private val tasks = new ConcurrentLinkedQueue[Runnable]
  private val scheduled = new AtomicBoolean(false)

  override def execute(task: Runnable): Unit = {
    tasks.add(task)
    schedule()
  }

  override def reportFailure(cause: Throwable): Unit = underlying.reportFailure(cause)

  private def schedule(): Unit =
    if (!tasks.isEmpty && scheduled.compareAndSet(false, true))
      underlying.execute(() => runNext())

  private def runNext(): Unit =
    try {
      val task = tasks.poll()
      if (task != null) task.run()
    } finally {
      scheduled.set(false)
      schedule()
    }
}
