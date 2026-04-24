package org.java;


import org.java.car.Car;
import org.java.car.CarFactory;
import org.java.engine.EngineType;

public class Main {
    public static void main(String[] args) {

        CarFactory factory = new CarFactory();

        System.out.println("Testing Electric Car");
        Car car = factory.createCar(EngineType.ELECTRIC);
        car.start();
        car.accelerate(2);
        car.brake(2);
        car.stop();

        System.out.println("\nTesting Gas Car");
        factory.replaceEngine(car, EngineType.GAS);
        car.start();
        car.accelerate(2);
        car.brake(2);
        car.stop();

        System.out.println("\nTesting Hybrid Car");
        factory.replaceEngine(car, EngineType.HYBRID);
        car.start();
        car.accelerate(11);
        car.brake(5);
        car.stop();
        car.brake(6);
        car.stop();

    }
}