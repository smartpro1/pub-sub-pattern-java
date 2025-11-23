package pubsubadvanced;


import pubsubsimple.Subscriber;

public interface PublisherAdvanced {
    void publish(String topic, String message);
    void subscribe(String topic, Subscriber subscriber);
    void unsubscribe(String topic, Subscriber subscriber);
}