package in.raj.sbean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Date;

@Component("wmg")
public class WishMessageGenerator {
    private LocalDateTime dateTime;
    private Date date;

    @Autowired
    public void assignDateTime(LocalDateTime dateTime){
        System.out.println("WishMessageGenerator.assignDateTime()");
        this.dateTime = dateTime;
    }
    @Autowired
    public void setupDataForDate(Date date){
        System.out.println("WishMessageGenerator.setupDataForDate()");
        this.date = date;
    }

    public String generateWishMsg(String user){
        System.out.println("WishMessageGenerator.generateWishMsg()");
        System.out.println("Date Only : "+date);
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
