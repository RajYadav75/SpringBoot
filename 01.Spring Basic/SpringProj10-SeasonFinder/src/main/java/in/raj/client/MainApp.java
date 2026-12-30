package in.raj.client;

import in.raj.sbean.SeasonFinder;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        Object wmg = context.getBean("wmg");
        SeasonFinder wishMessageGenerator = (SeasonFinder) wmg;
        String result = wishMessageGenerator.findSeason("Raj yadav");
        System.out.println(result);
        context.close();
    }
}
