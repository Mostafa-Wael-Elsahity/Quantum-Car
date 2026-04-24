package org.java.engine;

public abstract class Engine implements IEngine{

    protected int internalSpeed = 0;
    protected String name;

    public Engine(String name) {
        this.name = name;
    }

    @Override
    public void adviseSpeed(int targetSpeed) {
        if(targetSpeed < 0){
            throw new IllegalArgumentException("Speed cannot be negative");
        }
        while (internalSpeed < targetSpeed) increase();
        while (internalSpeed > targetSpeed) decrease();
    }

    @Override
    public void increase() {
        internalSpeed++;
    }

    @Override
    public void decrease() {
        if (internalSpeed > 0) {
            internalSpeed--;
        }
    }

    @Override
    public int getInternalSpeed() {
        return internalSpeed;
    }

    @Override
    public String getName() {
        return name;
    }

}
