package com.klu.Skill5;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.beans.factory.annotation.Value;
	import org.springframework.stereotype.Component;

	@Component
	public class Student {

	    @Value("101")
	    private int id;

	    @Value("Sushmita")
	    private String name;

	    @Value("Female")
	    private String gender;

	    // Autowiring Certification object
	    @Autowired
	    private Certificate certification;

	    public void displayStudent() {
	        System.out.println("Student ID   : " + id);
	        System.out.println("Name         : " + name);
	        System.out.println("Gender       : " + gender);
	        System.out.println("---- Certification Details ----");
	        certification.displayCertification();
	    }
	}
