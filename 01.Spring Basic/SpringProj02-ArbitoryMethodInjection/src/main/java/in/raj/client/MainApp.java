package in.raj.client;

import in.raj.sbean.WishMessageGenerator;
import org.springframework.context.support.FileSystemXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        FileSystemXmlApplicationContext context =
                new FileSystemXmlApplicationContext("src/main/java/in/raj/config/applicationContext.xml");
        Object obj = context.getBean("wmg");
        WishMessageGenerator wishMessageGenerator =(WishMessageGenerator) obj;

        String result = wishMessageGenerator.generateWishMsg("Raj Yadav");
        System.out.println(result);
    }
}
