package in.raj.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Date;

@Component("wmg")
public class WishMessageGenerator {
    //HAS-A-Property
    private LocalDateTime ldt;
    private Date date;

    //Setter method of Setter Injection
    @Autowired
    public void setDateTime(LocalDateTime ldt) {
        this.ldt = ldt;
    }
    @Autowired
    public void setDate(Date date) {
        this.date = date;
    }

    //Business method having Business Logic
    public String generateWishMessage(String user){
        System.out.println("WishMessageGenerator.generateWishMessage()");
        System.out.println(date);
        //get current hour of the day & give in 24 hours format
        int hour = ldt.getHour();
        //generate the wish message
        if (hour < 12){
            return "Good Morning "+user;
        } else if (hour <=16) {
            return "Good After Noon "+user;
        } else if (hour <= 20) {
            return "Good Evening "+user;
        }else {
            return "Good Night "+user;
        }

    }
}
