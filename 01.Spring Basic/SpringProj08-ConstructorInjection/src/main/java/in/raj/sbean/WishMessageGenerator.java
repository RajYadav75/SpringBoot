package in.raj.sbean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Date;

@Component("wmg")
public class WishMessageGenerator {

    private LocalDateTime dateTime;
    private Date date;
    /*@Autowired
    public WishMessageGenerator(LocalDateTime dateTime) {
        System.out.println("WishMessageGenerator.WishMessageGenerator()");
        this.dateTime = dateTime;
    }*/
    @Autowired(required = false)
    public WishMessageGenerator(LocalDateTime ld, Date d) {
        this.dateTime = ld;
        this.date = d;
    }

    public String generateWishMessage(String user) {
        System.out.println("WishMessageGenerator.generateWishMessage()");
        System.out.println("Date : "+date);
        int hour = dateTime.getHour();
        if (hour < 12) {
            return "Good Morning " + user;
        } else if (hour < 16) {
            return "Good After Noon " + user;
        } else if (hour < 20) {
            return "Good Evening " + user;
        } else {
            return "Good Night " + user;
        }
    }
}