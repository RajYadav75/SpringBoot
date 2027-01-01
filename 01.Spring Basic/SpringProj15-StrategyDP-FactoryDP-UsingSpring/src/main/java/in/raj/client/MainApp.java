package in.raj.client;

import in.raj.sbean.Flipkart;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        //create  IOC container
		/*FileSystemXmlApplicationContext ctx=
				new FileSystemXmlApplicationContext("src/main/resources/applicationContext.xml"); */
        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");
        Flipkart flipkart = (Flipkart) context.getBean("fpkt");
        String shopping = flipkart.shopping(new String[]{"kurtha-piajama", "pathaani", "atthar", "sweets"},
                new double[]{2000.0, 300.0, 1000.0, 600.0});
        System.out.println(shopping);
        context.close();
    }
}
