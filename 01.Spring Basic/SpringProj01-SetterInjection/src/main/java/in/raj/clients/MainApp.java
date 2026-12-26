package in.raj.clients;

import in.raj.sbeans.WishMessageGenerator;
import org.springframework.context.support.FileSystemXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        // Create The IOC Container
        FileSystemXmlApplicationContext context =
                new FileSystemXmlApplicationContext("src/main/java/in/raj/configuration/applicationContext.xml");

        // Get Target Spring Bean Class Object From IOC Container
        Object obj = context.getBean("wmg");
        /* using super class ref we can not call direct methods of subclass,  if needed go for typecasting
        String result = obj.generateWishMessage();
        System.out.println(result);*/
        WishMessageGenerator wishMessageGenerator = (WishMessageGenerator) obj;
        //Invoke The Business Method
        String message = wishMessageGenerator.generateWishMessage("Raj Yadav");
        System.out.println("Result ==> "+message);
        // Close The IOC Container
        context.close();
    }
}
