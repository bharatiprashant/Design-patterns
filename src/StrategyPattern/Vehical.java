package StrategyPattern;

import StrategyPattern.Strategy.DriveStrategy;

public class Vehical {
    DriveStrategy driveObj;

    Vehical(DriveStrategy drive) {
        this.driveObj = drive;
    }

    public void drive() {
        driveObj.drive();
    }

}
