package com.akkademy

import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers
import scala.concurrent.duration._
import scala.language.postfixOps
import scala.concurrent.{Await, Future}

class ArticleParseWithFuturesSpec extends AnyFlatSpec with Matchers {
  import scala.concurrent.ExecutionContext.Implicits.global

  "ArticleParser" should "do work concurrently with futures" in {
    val futures = (1 to 2000).map(x => {
      //简单明了
      Future(ArticleParser.apply(TestHelper.file))
    })

    TestHelper.profile(() => Await.ready(Future.sequence(futures), 30 seconds), "Futures")
  }
}
