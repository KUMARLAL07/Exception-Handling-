package in.ashokit.Exception;

import java.time.LocalDate;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import in.ashokit.UserNtFoundException;

@RestControllerAdvice
public class ExceptionHandller {
	
     @ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorInfo> handleException(Exception e){
		
		String message = e.getMessage();
		
		ErrorInfo info = new ErrorInfo();
		
		info.setCode("SBI0001");
		info.setMsg(message);
		info.setDate(LocalDate.now());
		return new ResponseEntity<>(info,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
     @ExceptionHandler(value = UserNtFoundException.class)
 	public ResponseEntity<ErrorInfo> handleuserNFE(UserNtFoundException e){
 		
 		String message = e.getMessage();
 		
 		ErrorInfo info = new ErrorInfo();
 		
 		info.setCode("SBI0001");
 		info.setMsg(message);
 		info.setDate(LocalDate.now());
 		return new ResponseEntity<>(info,HttpStatus.BAD_REQUEST);
 	}
 	
}
