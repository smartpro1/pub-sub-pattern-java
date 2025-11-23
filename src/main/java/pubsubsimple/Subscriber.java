package pubsubsimple;

// all subscribers will have a common interface - notify() in our case
// this is how the publisher knows the api to call to pass the message to the subscribers
public interface Subscriber {
    void notify(String message);
}
