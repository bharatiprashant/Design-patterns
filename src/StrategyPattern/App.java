package StrategyPattern;
public class App {
    public static void main(String[] args) throws Exception {
        Vehical vehical = new GoodVehicals();
        vehical.drive();

        Vehical vehical2 = new OffRoadVehical();
        vehical2.drive();

        Vehical vehical3 = new SportVehical();

        vehical3.drive();
    }
}
