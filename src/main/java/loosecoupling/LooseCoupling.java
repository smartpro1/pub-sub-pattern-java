package loosecoupling;

public class LooseCoupling {
    public static void main(String[] args) {
        Engine petrolEngine = new PetrolEngine("test", "001");

        Car car = new Car(petrolEngine);
        car.start();
    }
}


interface Engine {
    void start();
}

class PetrolEngine implements Engine {
    private String id;
    private String name;

    public PetrolEngine(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public void start() {
        System.out.println("Petrol engine starting...");
    }
}

class Car {
    private Engine engine;

    Car(Engine engine) { // Inject via constructor

        this.engine = engine;
    }

    void start() {
        engine.start();
    }
}

class A {
    private B b;
}

class B {

}