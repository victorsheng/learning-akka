package com.akkademy.clientactor;

import org.apache.pekko.actor.ActorSystem;
import org.apache.pekko.actor.Props;
import org.apache.pekko.actor.Status;
import org.apache.pekko.testkit.TestActorRef;
import org.apache.pekko.testkit.TestProbe;
import org.apache.pekko.util.Timeout;
import com.akkademy.AkkademyDb;
import com.akkademy.messages.GetRequest;
import com.akkademy.messages.SetRequest;
import com.typesafe.config.ConfigFactory;
import org.junit.Test;

import java.time.Duration;

public class FSMClientActorTest {
    ActorSystem system = ActorSystem.create("testSystem", ConfigFactory.defaultReference());
    Timeout timeout = Timeout.create(Duration.ofMillis(10000));

    TestActorRef<AkkademyDb> dbRef = TestActorRef.create(system, Props.create(AkkademyDb.class));
    AkkademyDb db = dbRef.underlyingActor();

    TestProbe probe = TestProbe.apply(system);

    @Test
    public void itShouldTransitionToConnectedAndPending() throws Exception {
        TestActorRef<FSMClientActor> fsmClientRef =
                TestActorRef.create(system, Props.create(FSMClientActor.class, dbRef.path().toString()));

        assert(fsmClientRef.underlyingActor().stateName() == State.DISCONNECTED);
        fsmClientRef.tell(new GetRequest("testkey"), probe.ref());

        assert(fsmClientRef.underlyingActor().stateName() == State.CONNECTED_AND_PENDING);
    }

    @Test
    public void itShouldFlushMessagesInConnectedAndPending() throws Exception {
        TestActorRef<FSMClientActor> fsmClientRef =
                TestActorRef.create(system, Props.create(FSMClientActor.class, dbRef.path().toString()));

        fsmClientRef.tell(new SetRequest("testkey", "testvalue", probe.ref()), probe.ref());

        assert(fsmClientRef.underlyingActor().stateName() == State.CONNECTED_AND_PENDING);

        fsmClientRef.tell(new FlushMsg(), probe.ref());

        probe.expectMsgClass(Status.Success.class);
        assert(fsmClientRef.underlyingActor().stateName() == State.CONNECTED);
    }

}
