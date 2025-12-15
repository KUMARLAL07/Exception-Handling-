package in.ashokit.restcontroller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoRestcontroller {

	@GetMapping("/welcome")
	public String getmassage() {
		
		String msg =  "Welcome to Rest Api...!"; 
	    Integer i = 10/0;
		return msg;
			   
	 }
}
