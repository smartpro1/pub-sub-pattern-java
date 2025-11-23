package pubsubsimple;


public class PubSubSimple {
    public static void main(String[] args) {
        Publisher promise = new Promise();
        Subscriber samuel = new Samuel();
        Subscriber rose = new Rose();

        promise.subscribe(samuel); // samuel subscribes to promise
        promise.subscribe(rose);  //  rose subscribes to promise

        promise.publish("How to design decoupled systems by Promise.");// Promise publishes


       // Let’s say samuel gets tired of promise and unsubscribes. Let’s see what happens when Promise publishes another message after samuel unsubscribes.
        System.out.println("************");
        promise.unsubscribe(samuel);
        promise.publish("How to design rate limiter by Promise.");
    }
}


