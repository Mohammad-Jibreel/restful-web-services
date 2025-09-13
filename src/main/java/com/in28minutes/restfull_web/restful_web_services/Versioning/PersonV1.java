package com.in28minutes.restfull_web.restful_web_services.Versioning;

public class PersonV1 {

	private String name;
	
	public String getName() {
		return name;
	}

	
	public PersonV1(String name ) {
		this.name=name;
	}


	@Override
	public String toString() {
		return "PersonV1 [name=" + name + "]";
	}
}
