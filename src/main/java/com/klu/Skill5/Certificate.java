package com.klu.Skill5;

	import org.springframework.beans.factory.annotation.Value;
	import org.springframework.stereotype.Component;

	@Component

public class Certificate {

	    @Value("C101")
	    private String id;

	    @Value("Full Stack")
	    private String name;

	    @Value("15-01-2025")
	    private String dateOfCompletion;

	    public void displayCertification() {
	        System.out.println("Certification ID   : " + id);
	        System.out.println("Certification Name : " + name);
	        System.out.println("Completed On       : " + dateOfCompletion);
	    }
	}

