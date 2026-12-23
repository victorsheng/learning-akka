package com.example;

import org.apache.pekko.actor.ActorSystem;

public class JavaAgentExample {
    public static void apply() throws Exception{
        ActorSystem system = ActorSystem.create();
        Agent<Integer> account = Agent.create(25, system.dispatcher());

        final Integer ammountToWithdraw = 20;

        account.send(new org.apache.pekko.dispatch.Mapper<Integer, Integer>() {
            public Integer apply(Integer i) {
                if(ammountToWithdraw <= i)
                    return i - ammountToWithdraw;
                else
                    return i;
            }
        });

        Thread.sleep(1000);
        System.out.println(account.get()); //5

        account.send(new org.apache.pekko.dispatch.Mapper<Integer, Integer>() {
            public Integer apply(Integer i) {
                if(ammountToWithdraw <= i)
                    return i - ammountToWithdraw;
                else
                    return i;
            }
        });

        Thread.sleep(1000);
        System.out.println(account.get()); //still 5

    }
}
