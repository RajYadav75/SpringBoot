package in.raj.sbean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component("wmg")
public class WishMessageGenerator {
    private LocalDateTime dateTime;

    @Autowired
    public void getDt(LocalDateTime dateTime){
        System.out.println("WishMessageGenerator.getDt()");
        this.dateTime = dateTime;
    }

    public String generateWishMessage(String user){
        System.out.println("WishMessageGenerator.generateWishMessage()");

        int hour = dateTime.getHour();
        if (hour < 12) {
            return "Good Morning "+ user;
        }else if(hour > 16) {
            return "Good After Noon "+user;
        }else if(hour > 20) {
            return "Good Evening "+user;
        }else {
            return "Good Night "+user;
        }
    }
}
