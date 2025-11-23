package pubsubsimple;

// a publisher should be able to publish, subscribe, and unsubscribe parties involved

public interface Publisher {
    void publish(String message);
    void subscribe(Subscriber subscriber);
    void unsubscribe(Subscriber subscriber);
}