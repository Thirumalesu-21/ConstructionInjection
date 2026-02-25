package com.kodnest.Second;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
	
	Laptop ref;
	void study() {
		System.out.println("Student is Studying");
	}
	
	void useLaptop() {
		ref.work();
	}
	@Autowired  //Constructor Injection
	public Student(Laptop ref) {
	this.ref = ref;
	}
	
	
	
}
