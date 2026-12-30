package in.raj.sbean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Date;

@Component("wmg")
public class SeasonFinder {
    @Autowired
    private Date date;
    @Autowired
    private LocalDateTime ldt;

    public String findSeason(String user) {
        System.out.println("SeasonFinder.findSeason()");
        System.out.println("Date : "+date);
        int month = ldt.getMonthValue();
        if(month>=3 && month<=6)
            return " Hot Summer wishes to :"+user;
        else if(month>=7 && month<=10)
            return "   Drizziling  Monsoon wishes to :"+user;
        else
            return " Cool  Winter wishses  to  :"+user+" month value is"+" "+month;
    }
}