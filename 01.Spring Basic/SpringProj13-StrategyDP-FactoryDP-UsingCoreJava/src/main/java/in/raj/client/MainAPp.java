package in.raj.client;

import in.raj.comp.Flipkart;
import in.raj.factory.FlipKartFactory;

import java.util.Arrays;

public class MainAPp {
    public static void main(String[] args) {
        //use  Factory pattern class to get Flipkart class obj having our  choice dependent class obj
        Flipkart fkart = FlipKartFactory.getInstance("dhl");
        String shopping = fkart.shopping(new String[]{"Kurta-Payjama", "Pathani", "Attar", "Sweets"}, new double[]{2000.0, 300.0, 1000.0, 600.0});
        System.out.println(shopping);

    }
}
