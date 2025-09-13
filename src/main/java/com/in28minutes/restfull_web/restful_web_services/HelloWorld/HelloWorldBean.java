package com.in28minutes.restfull_web.restful_web_services.HelloWorld;

public class HelloWorldBean {

	private String messageTwo;

	public HelloWorldBean(String messageTwo) {
		this.messageTwo=messageTwo;
	}

	public String getMessage() {
		return messageTwo;
	}

	public void setMessage(String message) {
		this.messageTwo = message;
	}

	@Override
	public String toString() {
		return "HelloWorldBean [message=" + messageTwo + ", getMessage()=" + getMessage() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}

}
