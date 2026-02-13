package com.booking;
import java.util.*;
public class yourInvalidExceptionReasonIs extends RuntimeException{
	private String exception;
	public yourInvalidExceptionReasonIs(String exception)
	{
		this.exception=exception;
	}
	@Override
	public String getMessage() {
		
		return exception;
	}
	@Override
	public String toString() {
		return "yourInvalidExceptionReasonIs [exception=" + exception + "]";
	}
	
	

}
