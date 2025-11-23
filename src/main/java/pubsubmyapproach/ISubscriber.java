package pubsubmyapproach;
import pubsubsimple.Publisher;
import pubsubsimple.Subscriber;

// the interface that gives control to the subscriber
public interface ISubscriber extends Subscriber {
    void subscribe(Publisher publisher);
    void unsubscribe(Publisher publisher);
}
