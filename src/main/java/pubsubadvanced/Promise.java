package pubsubadvanced;

import pubsubsimple.Subscriber;

import java.util.*;
import java.util.logging.Logger;


class Promise implements PublisherAdvanced {
    private final Map<String, Set<Subscriber>> subscribersByTopic = new HashMap<>();
    Logger logger = Logger.getLogger(this.getClass().getName());

    @Override
    public void publish(String topic, String message) {
        if(subscribersByTopic.get(topic) != null) {
            subscribersByTopic.get(topic).forEach(subscriber -> subscriber.notify(message));
        }
    }

    @Override
    public void subscribe(String topic, Subscriber subscriber) {

        if (!subscribersByTopic.containsKey(topic)) {
            logger.info("no subscriber found, initializing subscriber set");
            subscribersByTopic.put(topic, new HashSet<>());
        }

        subscribersByTopic.get(topic).add(subscriber);
        logger.info("subscriber added successfully for topic: " + topic);
    }

    @Override
    public void unsubscribe(String topic, Subscriber subscriber) {
        if(subscribersByTopic.containsKey(topic)) {
            subscribersByTopic.get(topic).remove(subscriber);
            logger.info("subscriber removed successfully from topic: " + topic);
        }
    }
}