package com.akkademy;

import org.apache.pekko.actor.ActorRef;
import org.apache.pekko.actor.ActorSelection;
import org.apache.pekko.actor.ActorSystem;
import com.akkademy.messages.GetRequest;
import com.akkademy.messages.SetRequest;

import java.time.Duration;
import java.util.concurrent.CompletionStage;

import static org.apache.pekko.pattern.Patterns.ask;

public class JClient {
    private final ActorSystem system = ActorSystem.create("LocalSystem");
    private final ActorSelection remoteDb;

    public JClient(String remoteAddress){
        remoteDb = system.actorSelection("pekko://akkademy@" + remoteAddress + "/user/akkademy-db");
    }

    public CompletionStage set(String key, Object value) {
        return ask(remoteDb, new SetRequest(key, value), Duration.ofMillis(2000));
    }

    public CompletionStage<Object> get(String key){
        return ask(remoteDb, new GetRequest(key), Duration.ofMillis(2000));
    }
}
