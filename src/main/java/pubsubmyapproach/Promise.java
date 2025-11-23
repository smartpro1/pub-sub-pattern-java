package pubsubmyapproach;

import pubsubsimple.Publisher;
import pubsubsimple.Subscriber;

import java.util.HashSet;
import java.util.Set;

public class Promise implements Publisher {
    private final Set<Subscriber> subscribers = new HashSet<>();
    @Override
    public void publish(String message) {
        subscribers.forEach(subscriber -> subscriber.notify(message));
    }

    @Override
    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    @Override
    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }
}
