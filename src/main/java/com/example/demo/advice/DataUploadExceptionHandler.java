package com.example.demo.advice;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

//處理全域的例外
@ControllerAdvice
public class DataUploadExceptionHandler {

//	org.springframework.web.multipart.MaxUploadSizeExceededException
	
	@ExceptionHandler(value = MaxUploadSizeExceededException.class)
	public String handleDataSizeException() {
		return "exception/uploadSize";
	}
}
