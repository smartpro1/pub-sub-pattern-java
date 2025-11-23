package pubsubmyapproach;

import pubsubsimple.Publisher;
import pubsubsimple.Subscriber;

public class PubSubMyApproach {
    public static void main(String[] args) {
        Publisher promise = new Promise();
        ISubscriber samuel = new Samuel();
        ISubscriber rose = new Rose();

        // subscribers initiating subscription
        samuel.subscribe(promise);
        rose.subscribe(promise);
        System.out.println("*******");

        promise.publish("Now you have control, enjoy your freedom");
        System.out.println("**********");
        // samuel unsubscribing as usual!
        samuel.unsubscribe(promise);

        promise.publish("How to build your own redis by Promise Akeni");
    }
}


class A {
    private B b;
}

class B {

}