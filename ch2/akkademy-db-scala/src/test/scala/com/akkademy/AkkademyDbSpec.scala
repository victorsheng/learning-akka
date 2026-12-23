package com.akkademy

import org.apache.pekko.actor.ActorSystem
import org.apache.pekko.pattern.ask
import org.apache.pekko.testkit.TestActorRef
import org.apache.pekko.util.Timeout
import com.akkademy.messages.SetRequest
import org.scalatest.funspec.AnyFunSpecLike
import org.scalatest.matchers.should.Matchers

import scala.concurrent.Await
import scala.concurrent.duration._
import scala.language.postfixOps

class AkkademyDbSpec extends AnyFunSpecLike with Matchers {
  implicit val system = ActorSystem()
  implicit val timeout = Timeout(5 seconds)

  describe("akkademyDb") {
    describe("given SetRequest") {
      it("should place key/value into map") {
        val actorRef = TestActorRef(new AkkademyDb)
        actorRef ! SetRequest("key", "value")

        val akkademyDb = actorRef.underlyingActor
        akkademyDb.map.get("key") should equal(Some("value"))
      }
    }
  }

  describe("revert") {
    describe("normal request") {
      it("abcdef") {
        import scala.concurrent.ExecutionContext.Implicits.global
        val actorRef = TestActorRef(new com.akkademy.RevertString)
        val future = actorRef ? "abcdef"
        future onComplete {
          case body => body should equal("fedcba")
        }
      }
      it(" int not string ") {
        import scala.concurrent.ExecutionContext.Implicits.global
        val actorRef = TestActorRef(new com.akkademy.RevertString)
        val future = actorRef ? 123
        future onComplete {
          case body => body should equal("unkown message")
        }
      }
      it(" int not string (await) ") {
        val actorRef = TestActorRef(new com.akkademy.RevertString)
        val future = actorRef ? 123
//        future.map(x => println(x))
        val result = Await.result(future.mapTo[String], 1 second);
        result should equal("unkown message")
      }
    }
  }


}
