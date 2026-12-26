package in.raj.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component("wmg")
public class WishMessageGenerator {
    //HAS-A-Property
    private LocalDateTime ldt;

    //Setter method of Setter Injection
    @Autowired
    public void setLdt(LocalDateTime ldt) {
        this.ldt = ldt;
    }

    //Business method having Business Logic
    public String generateWishMessage(String user){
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
