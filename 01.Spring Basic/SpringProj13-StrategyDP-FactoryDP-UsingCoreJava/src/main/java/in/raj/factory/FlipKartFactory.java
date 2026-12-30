package in.raj.factory;

import in.raj.comp.*;

public class FlipKartFactory {
    //static  factory method having logic to create Flipkart object having  the given Courier object
    public static Flipkart getInstance(String courierType){
        //Create Dependent class obj
        Courier courier = null;
        if (courierType.equalsIgnoreCase("dtdc")){
            courier = new DTDC();
        } else if (courierType.equalsIgnoreCase("dhl")) {
            courier = new DHL();
        } else if (courierType.equalsIgnoreCase("bDart")) {
            courier = new BlueDart();
        }else{
            throw new IllegalArgumentException("Invalid Courier Type");
        }
        Flipkart fpkrt = new Flipkart();
        fpkrt.setCourier(courier);
        return fpkrt;
    }
}
