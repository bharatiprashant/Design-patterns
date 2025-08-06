package StrategyPattern;

import StrategyPattern.Strategy.SportDriveStrategy;

public class SportVehical extends Vehical {

    SportVehical() {
        super(new SportDriveStrategy());
    }

}