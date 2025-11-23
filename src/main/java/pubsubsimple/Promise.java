package pubsubsimple;

import java.util.HashSet;
import java.util.Set;

class Promise implements Publisher {
    private final Set<Subscriber> subscribers = new HashSet<>();

    public void publish(String message) {
        subscribers.forEach(subscriber -> subscriber.notify(message));
    }

    public void subscribe(Subscriber subscriber) {

        subscribers.add(subscriber);
    }

    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }

}