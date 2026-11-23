package in.raj.sbeans;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class WishMessageGenerator {
	//HAS-A-Property
	private LocalDateTime ldt;
	
	
	public WishMessageGenerator() {
		System.out.println("WishMessageGenerator.WishMessageGenerator()");
	}

	//Setter method for setter Injection
	@Autowired
	public void setLdt(LocalDateTime ldt) {
		System.out.println("WishMessageGenerator.setLdt()");
		this.ldt = ldt;
	}
	
	//b.method
	public String generateWishMessag(String user) {
		System.out.println("WishMessageGenerator.generateWishMessag()");
		//Get current hour of the day
		int hour = ldt.getHour();
		//generate wish message
		if(hour > 12)
			return "Good Morning "+user;
		else if(hour<16)
			return "Good Afternoon "+user;
		else if(hour < 20)
			return "Good Evening "+user;
		else
			return "Good Night "+user;
	}
	
	
	
	
	
}
