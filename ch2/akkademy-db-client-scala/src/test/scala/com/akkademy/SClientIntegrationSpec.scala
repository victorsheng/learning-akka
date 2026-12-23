package com.akkademy

import org.scalatest.funspec.AnyFunSpecLike
import org.scalatest.matchers.should.Matchers
import scala.concurrent.Await
import scala.concurrent.duration._
import scala.language.postfixOps

class SClientIntegrationSpec extends AnyFunSpecLike with Matchers {
  val client = new SClient("127.0.0.1:2552")

  describe("akkademyDbClient") {
      it("should set a value"){
        client.set("123", new Integer(123))
        val futureResult = client.get("123")
        //阻塞10s
        val result = Await.result(futureResult, 10 seconds)
        result should equal(123)
      }
  }
}


