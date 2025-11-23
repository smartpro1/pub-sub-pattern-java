package pubsubadvanced;

import pubsubsimple.Rose;
import pubsubsimple.Samuel;
import pubsubsimple.Subscriber;

public class PubSubAdvanced {
    public static void main(String[] args) {
        PublisherAdvanced promise = new Promise();
        Subscriber samuel = new Samuel();
        Subscriber rose = new Rose();

        // when Promise posts about tech, both samuel and rose should be notified
        promise.subscribe("tech", samuel);
        promise.subscribe("tech", rose);

        // only rose should be notified when Promise posts about sports
        promise.subscribe("sports", rose);

        // Promise publishes to tech topic
        promise.publish("tech", "How to code by Promise");

        System.out.println("*****");

        // Promise publishes to sports topic
        promise.publish("sports", "Going to play some football today, yeah!");

        System.out.println("*****");

 //        samuel unsubscribes from tech topic
        promise.unsubscribe("tech", samuel);
        promise.publish("tech", "Build your own CLI by Promise");

    }
}
