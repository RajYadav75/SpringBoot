package in.raj.comp;

import java.util.Arrays;
import java.util.Random;

public final class Flipkart {
    //HAS-A-Property
    private Courier courier;

    public Flipkart() {
        System.out.println("Flipkart.Flipkart()");
    }
    //Setter Method for Injection(Assigning dependent class obj to target class obj)
    public void setCourier(Courier courier) {
        System.out.println("Flipkart.setCourier()");
        this.courier = courier;
    }

    public String shopping(String[] items, double[] price){
        //Calculate Bill Amount
        double total = 0.0;
        for (double p: price){
            total = total + p;
        }
        //generate  random number as the order id
        int oid = new Random().nextInt(1000);
        //Use Courier
        String message = courier.deliver(oid);
        return Arrays.toString(items)+" are purchased having prices "+Arrays.toString(price)+ " , bill amt :"+total+" ---> "+message;

    }
}
