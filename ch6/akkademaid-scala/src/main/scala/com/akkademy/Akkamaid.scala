package com.akkademy

import org.apache.pekko.actor.{ActorSystem, Props}
import org.apache.pekko.cluster.client.ClusterClientReceptionist
import org.apache.pekko.routing.BalancingPool

object Main extends App {
  val system = ActorSystem("Akkademy")
  val clusterController = system.actorOf(Props[ClusterController], "clusterController")

  val workers = system.actorOf(BalancingPool(5).props(Props[ArticleParseActor]), "workers")

  ClusterClientReceptionist(system).registerService(workers)
}

