package com.example;

import org.apache.pekko.actor.ActorSystem;
import org.apache.pekko.actor.ActorRef;
import org.apache.pekko.pattern.CircuitBreaker;
import org.apache.pekko.pattern.Patterns;

import java.time.Duration;
import java.util.concurrent.CompletionStage;

/**
 * Modified version of the new project from typesafe demonstrating mailbox config
 * and circuitbreaker
 */

public class ApplicationMain {

    public static void main(String[] args) {
        ActorSystem system = ActorSystem.create("MyActorSystem");
        ActorRef pingActorWithMailbox = system.actorOf(PingActor.props().withMailbox("pekko.actor.boundedmailbox"), "pingActor");

        pingActorWithMailbox.tell(new PingActor.Initialize(), null);

        ActorRef pongActor = system.actorOf(PingActor.props().withMailbox("pekko.actor.boundedmailbox"), "pingActor2");

        CircuitBreaker breaker =
                new CircuitBreaker(system.dispatcher(),
                        system.scheduler(),
                        1,
                        Duration.ofSeconds(1),
                        Duration.ofSeconds(1)).
                        addOnOpenListener(() -> {
                            System.out.println("circuit breaker opened!");
                        }).
                        addOnCloseListener(() -> {
                            System.out.println("circuit breaker closed!");
                        }).
                        addOnHalfOpenListener(() -> {
                            System.out.println("circuit breaker half opened!");
                        });

        Duration timeout = Duration.ofMillis(2000L);

        CompletionStage<Object> future1 = breaker.callWithCircuitBreakerCS(()
                -> Patterns.ask(pongActor, new PingActor.PingMessage("ping"), timeout));

        CompletionStage<Object> future2 = breaker.callWithCircuitBreakerCS(()
                -> Patterns.ask(pongActor, new PingActor.PingMessage("ping"), timeout));


        future1.handle((x,t) -> {
            if(t != null){
                System.out.println("got it: " + x);
            }else{
                System.out.println("error: " + t.toString());
            }
            return null;
        });

        future2.handle((x,t) -> {
            if(t != null){
                System.out.println("got it: " + x);
            }else{
                System.out.println("error: " + t.toString());
            }
            return null;
        });

        //play around with sending futures and see how the breaker responds

        system.getWhenTerminated().toCompletableFuture().join();
    }

}
