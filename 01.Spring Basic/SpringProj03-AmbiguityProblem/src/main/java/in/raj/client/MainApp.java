package in.raj.client;

import in.raj.sbean.WishMessageGenerator;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        //ApplicationContext must present in resources folder otherwise give proper package-fully name
        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");
        Object wmg = context.getBean("wmg");
        WishMessageGenerator wishMessageGenerator = (WishMessageGenerator) wmg;
        String result = wishMessageGenerator.generateWishMessage("Raj Yadav");
        System.out.println("Result : "+result);
        context.close();
    }
}
