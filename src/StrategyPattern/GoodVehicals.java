package StrategyPattern;

import StrategyPattern.Strategy.NormalDriveStrategy;

public class GoodVehicals extends Vehical {

    GoodVehicals() {
        super(new NormalDriveStrategy());
    }
    
}
