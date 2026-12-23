package com.akkademy;

import org.apache.pekko.actor.AbstractActor;
import org.apache.pekko.event.Logging;
import org.apache.pekko.event.LoggingAdapter;
import com.akkademy.messages.SetRequest;

import java.util.HashMap;
import java.util.Map;

public class AkkademyDb extends AbstractActor {
    protected final LoggingAdapter log = Logging.getLogger(context().system(), this);
    protected final Map<String, Object> map = new HashMap<String, Object>();

    private AkkademyDb(){
    }

    @Override
    public Receive createReceive() {
        return receiveBuilder().
                        match(SetRequest.class, message -> {
                            log.info("Received Set request: {}", message);
                            map.put(message.getKey(), message.getValue());
                        }).
                        matchAny(o -> log.info("received unknown message: {}", o)).build();
    }
}