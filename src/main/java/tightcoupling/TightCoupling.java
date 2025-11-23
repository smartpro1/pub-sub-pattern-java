package tightcoupling;

public class TightCoupling {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();
    }
}


class Engine {
    private String name;

    public Engine(String name) {
        this.name = name;
    }

    void start() {
        System.out.println("Engine starting...");
    }
}

class Car {
    private Engine engine;

//    public Car () {
//        this.engine = new Engine();
//    }

    public Car () {

        this.engine = new Engine("...");
    }

    void start() {
        System.out.println("Engine getting started...");
        engine.start();
        System.out.println("Voom! Voom!! Engine started!!!");
    }
}