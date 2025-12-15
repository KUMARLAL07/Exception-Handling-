package in.ashokit.restcontroller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Userrestcontroller {
	
	@GetMapping("/user/{userId}")
	public String getUserName(@PathVariable ("userId")Integer id)throws Exception {
	if(id==100) {
		return "John";
	}else if (id==200) {
		return "David"; 
	}else {
		throw new Exception("user not found");
	}
	}
	
	

}
