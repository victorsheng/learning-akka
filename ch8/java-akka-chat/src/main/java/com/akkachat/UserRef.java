package com.akkachat;

import org.apache.pekko.actor.ActorRef;

public class UserRef {
    public final ActorRef actor;
    public final String username;

    public UserRef(ActorRef actor, String username) {
        this.actor = actor;
        this.username = username;
    }
}
