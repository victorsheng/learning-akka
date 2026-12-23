package com.akkademy

import org.apache.pekko.actor.{Props, ActorRef, ActorSystem}
import org.apache.pekko.routing.{BalancingPool, RoundRobinGroup}
import com.akkademy.TestHelper.TestCameoActor
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers
import scala.concurrent.duration._
import scala.language.postfixOps

import scala.concurrent.{Await, Promise}

class BalancingPoolSpec extends AnyFlatSpec with Matchers {
  val system = ActorSystem()

  "BalancingPool" should "do work concurrently" in {
    val p = Promise[String]()

    val workerRouter = system.actorOf(BalancingPool(8).props(Props(classOf[ArticleParseActor])),
      "balancing-pool-router")

    val cameoActor: ActorRef =
      system.actorOf(Props(new TestCameoActor(p)))

    (0 to 2000).foreach(x => {
      workerRouter.tell(
        new ParseArticle(TestHelper.file)
        , cameoActor);
    })

    TestHelper.profile(() => Await.ready(p.future, 20 seconds), "ActorsInBalacingPool")
  }
}
