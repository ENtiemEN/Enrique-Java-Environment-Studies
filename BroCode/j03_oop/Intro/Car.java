package BroCode.j03_oop.Intro;

public class Car {
    String make = "Ford";
    String model = "Mustang";
    int year = 2025;
    double price = 58000.99;
    boolean isRunning = false;

    void start(){
        isRunning = true;
        System.out.println("Start the engine");
    }

    void stop(){
        isRunning = false;
        System.out.println("Stop the engine");
    }

    void drive(){
        System.out.println("Driving the " + model);
    }

    void brake(){
        System.out.println("Braking the " + model);
    }
}
