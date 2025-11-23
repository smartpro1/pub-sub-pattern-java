package pubsubsimple;

// By implementing the Subscriber interface, Rose becomes a subscriber.
public class Rose implements Subscriber {
    public void notify(String message) {
        System.out.println(message + " -> received by " + this.getClass().getSimpleName());
    }
}
