package com.example;

import org.apache.pekko.actor.AbstractActor;
import org.apache.pekko.actor.Props;
import org.apache.pekko.actor.ActorRef;
import org.apache.pekko.japi.Creator;
import org.apache.pekko.event.Logging;
import org.apache.pekko.event.LoggingAdapter;

public class PingActor extends AbstractActor {
    LoggingAdapter log = Logging.getLogger(getContext().system(), this);

    public static Props props() {
        return Props.create(PingActor.class);
    }

    public static class Initialize {
    }

    public static class PingMessage {
        private final String text;

        public PingMessage(String text) {
            this.text = text;
        }

        public String getText() {
            return text;
        }
    }

    private int counter = 0;
    private ActorRef pongActor = getContext().actorOf(PongActor.props(), "pongActor");

    @Override
    public Receive createReceive() {
        return receiveBuilder().matchAny(this::handle).build();
    }

    private void handle(Object message) throws Exception {
        if (message instanceof Initialize) {
            log.info("In PingActor - starting ping-pong");
            pongActor.tell(new PingMessage("ping"), getSelf());
        } else if (message instanceof PongActor.PongMessage) {
            PongActor.PongMessage pong = (PongActor.PongMessage) message;
            log.info("In PingActor - received message: {}", pong.getText());
            counter += 1;
            if (counter == 3) {
                getContext().system().terminate();
            } else {
                getSender().tell(new PingMessage("ping"), getSelf());
            }
        } else {
            unhandled(message);
        }
    }
}