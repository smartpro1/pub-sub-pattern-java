package pubsubmyapproach;

import pubsubsimple.Publisher;

import java.util.HashSet;
import java.util.Set;

public class Rose implements ISubscriber{
    private final Set<Publisher> publishers = new HashSet<>();
    @Override
    public void notify(String message) {
        System.out.println(message + " -> received by " + this.getClass().getName());
    }
    @Override
    public void subscribe(Publisher publisher) {
        publisher.subscribe(this);
        publishers.add(publisher);
        System.out.println(this.getClass().getName() + " has successfully subscribed to " + publisher.getClass().getName());
    }

    @Override
    public void unsubscribe(Publisher publisher) {
        publisher.unsubscribe(this);
        publishers.remove(publisher);
        System.out.println(this.getClass().getName() + " has successfully unsubscribed from " + publisher.getClass().getName());
    }


}
