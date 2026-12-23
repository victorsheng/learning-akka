package com.akkademy

import org.apache.pekko.actor.Actor
import org.apache.pekko.cluster.Cluster
import org.apache.pekko.cluster.ClusterEvent.{UnreachableMember, MemberEvent}
import org.apache.pekko.event.Logging

class ClusterController extends Actor {
  val log = Logging(context.system, this)
  val cluster = Cluster(context.system)

  override def preStart() {
    cluster.subscribe(self, classOf[MemberEvent], classOf[UnreachableMember])
  }

  override def postStop() {
    cluster.unsubscribe(self)
  }

  override def receive = {
    case x: MemberEvent => log.info("MemberEvent: {}", x)
    case x: UnreachableMember => log.info("UnreachableMember {}: ", x)
  }
}

