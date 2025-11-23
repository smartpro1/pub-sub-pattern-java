package pubsubsimple;

// By implementing the Subscriber interface, Samuel becomes a subscriber.
public class Samuel implements Subscriber {

    public void notify(String message) {

        System.out.println(message + " -> received by " + this.getClass().getName());
    }

}
