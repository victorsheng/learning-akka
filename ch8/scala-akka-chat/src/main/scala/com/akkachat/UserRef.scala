package com.akkachat

import org.apache.pekko.actor.ActorRef

case class UserRef(actor: ActorRef, name: String)
