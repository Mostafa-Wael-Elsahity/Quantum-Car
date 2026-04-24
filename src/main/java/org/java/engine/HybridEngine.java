package org.java.engine;

public class HybridEngine extends Engine {

    private final GasEngine gasEngine = new GasEngine();
    private final ElectricEngine electricEngine = new ElectricEngine();
    private int switchingPoint = 50;

    public HybridEngine() {
        super("Hybrid Engine");
    }

    @Override
    public void increase(){
        internalSpeed++;
        checkCurrentEngine();
    }

    @Override
    public void decrease(){
        if (internalSpeed > 0) {
            internalSpeed--;
            checkCurrentEngine();
        }
    }


    public void turnOnGasEngine(){
        System.out.printf("Gas engine turned on and electric engine turned off at %d km/h.", internalSpeed);
        gasEngine.adviseSpeed(internalSpeed);
        electricEngine.adviseSpeed(0);
    }

    public void turnOnElectricEngine(){
        System.out.printf("Electric engine turned on and gas engine turned off at %d km/h.", internalSpeed);
        electricEngine.adviseSpeed(internalSpeed);
        gasEngine.adviseSpeed(0);
    }

    public void checkCurrentEngine(){
        if (internalSpeed < switchingPoint) {
            if(electricEngine.getInternalSpeed() == 0) {
                turnOnElectricEngine();
            }
        } else {
            if(gasEngine.getInternalSpeed() == 0) {
                turnOnGasEngine();
            }
        }
    }
}
