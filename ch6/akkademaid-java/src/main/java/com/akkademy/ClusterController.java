package com.akkademy;

import org.apache.pekko.actor.AbstractActor;
import org.apache.pekko.actor.ActorRef;
import org.apache.pekko.cluster.Cluster;
import org.apache.pekko.event.Logging;
import org.apache.pekko.event.LoggingAdapter;

import java.util.ArrayList;
import java.util.List;

import static org.apache.pekko.cluster.ClusterEvent.*   ;

public class ClusterController extends AbstractActor {
    protected final LoggingAdapter log = Logging.getLogger(context().system(), this);
    Cluster cluster = Cluster.get(getContext().system());

    List<ActorRef> workers = new ArrayList<>();

    @Override
    public void preStart() {
        cluster.subscribe(self(), initialStateAsEvents(),
                MemberEvent.class, UnreachableMember.class);
    }

    @Override
    public void postStop() {
        cluster.unsubscribe(self());
    }

    @Override
    public Receive createReceive() {
        return receiveBuilder().
                        match(MemberEvent.class, message -> {
                            if(message.getClass() == MemberUp.class){
                                System.out.println("member up: " + message.member().address());
                            }
                            log.info("MemberEvent: {}", message);
                        }).
                        match(UnreachableMember.class, message -> {
                            log.info("UnreachableMember: {}", message);
                        }).build();
    }
}