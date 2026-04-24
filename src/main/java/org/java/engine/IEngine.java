package org.java.engine;

public interface IEngine {
    void adviseSpeed(int targetSpeed);
    void increase();
    void decrease();
    int getInternalSpeed();
    String getName();
}
