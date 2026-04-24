package org.java.car;

import org.java.engine.*;

public class CarFactory {

    public Car createCar(EngineType type) {
        return new Car(createEngine(type));
    }

    public void replaceEngine(Car car, EngineType type) {
        car.setEngine(createEngine(type));
    }

    private Engine createEngine(EngineType type) {
        return switch (type) {
            case GAS -> new GasEngine();
            case ELECTRIC -> new ElectricEngine();
            case HYBRID -> new HybridEngine();
            default -> throw new IllegalArgumentException("Unknown engine type");
        };
    }
}
