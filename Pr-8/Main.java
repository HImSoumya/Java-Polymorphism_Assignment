// Design a class Vehicle with method run().
// Override it in:
// Car
// Bike
// Bus



class Vehicle {
    void run() {
        System.out.println("Vehicle is running...");
    }
}

class Car extends Vehicle {
    @Override
    void run() {
        System.out.println("Car is running...");
    }
}

class Bike extends Vehicle {
    @Override
    void run() {
        System.out.println("Bike is running...");
    }
}

class Bus extends Vehicle {
    @Override
    void run() {
        System.out.println("Bus is running...");
    }
}

public class Main {
    public static void main(String[] args) {

        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();
        Vehicle v3 = new Bus();

        v1.run();
        v2.run();
        v3.run();
    }
}