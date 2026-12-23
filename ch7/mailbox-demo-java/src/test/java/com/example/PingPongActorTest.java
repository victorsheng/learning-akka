package com.example;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

import org.apache.pekko.actor.ActorRef;
import org.apache.pekko.actor.ActorSystem;
import org.apache.pekko.actor.Props;
import org.apache.pekko.testkit.javadsl.TestKit;

import com.example.PingActor;
import com.example.PongActor;

public class PingPongActorTest {

    static ActorSystem system;

    @BeforeClass
    public static void setup() {
        system = ActorSystem.create();
    }

    @AfterClass
    public static void tearDown() {
        TestKit.shutdownActorSystem(system);
        system = null;
    }

    @Test
    public void testPingActor() {
        new TestKit(system) {{
            final ActorRef pingActor = system.actorOf(PingActor.props());
            pingActor.tell(new PongActor.PongMessage("pong"), getRef());

            final String pingResult = expectMsgClass(PingActor.PingMessage.class).getText(); // this extracts the received message

            assertEquals("ping", pingResult);
        }};
    }

    @Test
    public void testPongActor() {
        new TestKit(system) {{
            final ActorRef pongActor = system.actorOf(PongActor.props());
            pongActor.tell(new PingActor.PingMessage("ping"), getRef());

            final String pongResult = expectMsgClass(PongActor.PongMessage.class).getText(); // this extracts the received message

            assertEquals("pong", pongResult);
        }};
    }
}