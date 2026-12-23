package com.akkademy

import org.apache.pekko.actor.{ActorSystem, Props, Status}
import org.apache.pekko.testkit.{TestActorRef, TestProbe}
import org.apache.pekko.util.Timeout
import com.akkademy.clientactor._
import com.akkademy.messages.SetRequest
import com.typesafe.config.ConfigFactory
import org.scalatest.funspec.AnyFunSpecLike
import org.scalatest.matchers.should.Matchers

import scala.concurrent.duration._
import scala.language.postfixOps

class FsmClientActorSpec extends AnyFunSpecLike with Matchers {
  implicit val system = ActorSystem("test-system", ConfigFactory.defaultReference())
  implicit val timeout = Timeout(5 seconds)

  val dbRef = TestActorRef[AkkademyDb](Props(classOf[AkkademyDb]), "db")
  val db = dbRef.underlyingActor
  val testProbe = TestProbe()

  describe("FsmClientActor") {
    val fsmClientRef = TestActorRef[FSMClientActor](Props(classOf[FSMClientActor], dbRef.path.toString), "fsm")
    val fsmClient = fsmClientRef.underlyingActor
    //这么写的话,说明两个it之间的状态是可以相互影响的
    it("should transition from Disconnected to ConnectedAndPending when getting a msg") {
      fsmClient.stateName should equal(Disconnected)
      fsmClientRef ! SetRequest("key", "value", testProbe.ref)
      fsmClient.stateName should equal(ConnectedAndPending)
      db.map.get("key") should equal(None)
    }

    it("should transition from ConnectedAndPending to Connected when flushing") {
      fsmClient.stateName should equal(ConnectedAndPending)
      fsmClientRef ! Flush
      fsmClient.stateName should equal(Connected)
      db.map.get("key") should equal(Some("value"))
      testProbe.expectMsg(Status.Success)
    }

    //测试名不能重复;前两个用例已改变共享actor的状态,这里用一个新的actor从Disconnected开始
    it("should transition a new actor from Disconnected to ConnectedAndPending when getting a msg") {
      val fsmClientRef = TestActorRef[FSMClientActor](Props(classOf[FSMClientActor], dbRef.path.toString), "fsm2")
      val fsmClient = fsmClientRef.underlyingActor
      fsmClient.stateName should equal(Disconnected)
      fsmClientRef ! SetRequest("key2", "value", testProbe.ref)
      fsmClient.stateName should equal(ConnectedAndPending)
      db.map.get("key2") should equal(None)
    }

  }
}


