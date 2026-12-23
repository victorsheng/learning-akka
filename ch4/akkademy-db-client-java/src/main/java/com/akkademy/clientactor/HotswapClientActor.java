package com.akkademy.clientactor;

import org.apache.pekko.actor.AbstractActorWithStash;
import org.apache.pekko.actor.ActorSelection;
import com.akkademy.messages.Connected;
import com.akkademy.messages.Request;

/**
 * Use mailbox with stash-capacity
 * or build some sort of timeout to avoid memory leak.
 */

public class HotswapClientActor extends AbstractActorWithStash {
    private ActorSelection remoteDb;

    private Receive disconnected;
    private Receive online;

    public HotswapClientActor(String dbPath) {
        remoteDb = context().actorSelection(dbPath);

        disconnected = receiveBuilder().
                match(Request.class, x -> { //can't handle until we know remote system is responding
                    remoteDb.tell(new Connected(), self()); //see if the remote actor is up
                    stash(); //stash message for later
                }).
                match(Connected.class, x -> { // Okay to start processing messages.
                    getContext().become(online);
                    unstash();
                }).build();

        online = receiveBuilder().
                        match(Request.class, x -> {
                            remoteDb.forward(x, getContext()); //forward instead of tell to preserve sender
                        }).
                        build();

    }

    @Override
    public Receive createReceive() {
        return disconnected; //initial state.
    }
}

 /**
 * Disconnect msg is unimplemented in this example.
 * Because we're not dealing w/ sockets directly,
 * we could instead implement an occasional ping/heartbeat that restarts
 * this Actor if the remote actor isn't responding.
 * After restarting, the actor will revert to the
 * default state and stash messages
 */

class Disconnected {
}
