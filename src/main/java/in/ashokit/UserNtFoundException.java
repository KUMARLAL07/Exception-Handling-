package in.ashokit;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST)
public class UserNtFoundException extends RuntimeException{

	public UserNtFoundException() {
		
	}
	public UserNtFoundException(String message) {
		
		super(message);
	}
	
	
}
