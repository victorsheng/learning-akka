package com.akkademy

import org.apache.pekko.actor.{ActorRef, ActorSystem, Props}
import org.apache.pekko.routing.RoundRobinPool
import com.akkademy.TestHelper.TestCameoActor
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

import scala.concurrent.duration._
import scala.language.postfixOps
import scala.concurrent.{Await, Future, Promise}

class ArticleParseWithActorsSpec extends AnyFlatSpec with Matchers {
  val system = ActorSystem()

  val workerRouter: ActorRef =
    system.actorOf(
      Props.create(classOf[ArticleParseActor]).
        withDispatcher("my-dispatcher").
        withRouter(new RoundRobinPool(8)), "workerRouter")
  val future: Future[Int] = Future {
    1
  }(system.dispatcher)

  "ArticleParseActor" should "do work concurrently" in {

    val p = Promise[String]()
    //作为一个线索,传递进actor
    val cameoActor: ActorRef =
      system.actorOf(Props(new TestCameoActor(p)))

    (0 to 2000).foreach(x => {
      workerRouter.tell(
        new ParseArticle(TestHelper.file)
        , cameoActor);
    })

    //等20s,查看结果
    TestHelper.profile(() => Await.ready(p.future, 20 seconds), "Actors")
  }
}




