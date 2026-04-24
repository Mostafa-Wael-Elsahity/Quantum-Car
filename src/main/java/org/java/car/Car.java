package org.java.car;

import org.java.engine.IEngine;

public class Car {

    private IEngine engine;
    private int speed = 0;
    private boolean isStarted = false;
    private int maxSpeed = 200;
    private int accelerationStep = 20;
    private int brakeStep = 20;

    public Car(IEngine engine) {
        this.engine = engine;
    }

    public void setEngine(IEngine engine) {
        this.engine = engine;
        System.out.println("Car engine replaced with: " + engine.getName());
        if (isStarted) {
            this.engine.adviseSpeed(this.speed);
        }
    }

    public void start() {
        if (!isStarted) {
            isStarted = true;
            speed = 0;
            System.out.println("Car started.");
            engine.adviseSpeed(speed);
        }
    }

    public void stop() {
        if (speed == 0) {
            isStarted = false;
            System.out.println("Car stopped successfully.");
        } else {
            System.out.println("Cannot stop because car's speed is not 0 and Current speed: " + speed);
        }
    }

    public void accelerate(){
        accelerate(1);
    }

    public void brake(){
        brake(1);
    }

    public void accelerate(int number) {
        if (!isStarted) {
            System.out.println("Cannot accelerate because car is not started.");
            return;
        }
        for(int i=0;i<number;i++) {
            if (speed < maxSpeed) {
                speed = Math.min(maxSpeed, speed + accelerationStep);
                engine.adviseSpeed(speed);
                System.out.printf("Car accelerated to %d km/h.%n", speed);
            } else {
                System.out.printf("Car is already at max speed %d km/h.%n", maxSpeed);
            }
        }
    }

    public void brake(int number) {
        for(int i=0;i<number;i++) {
            if (speed > 0) {
                speed = Math.max(0, speed - brakeStep);
                engine.adviseSpeed(speed);
                System.out.printf("Car braked to %d km/h.%n", speed);
            } else {
                System.out.println("Car is already at 0 km/h.");
            }
        }
    }
}