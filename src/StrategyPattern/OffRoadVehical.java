package StrategyPattern;

import StrategyPattern.Strategy.SportDriveStrategy;

public class OffRoadVehical extends Vehical {

    OffRoadVehical(){
        super(new SportDriveStrategy());
    }
    
}
