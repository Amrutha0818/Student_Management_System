package com.studentapp;

import java.util.ArrayList;
import java.util.List;

public class Student {
	
    public String name;
	 public int age;
	public String studentid;
	  public List<String>courses;
	
	public Student(String name, int age, String studentid) {
		super();
		if(validationAge(age)) {
		this.name = name;
		this.age = age;
		this.studentid = studentid;
		courses = new ArrayList<String>();//intilizing of course 
	}}
	
	public void enrollCourses(String Course) {
		if(!courses.contains(Course)) {
			courses.add(Course);
			System.err.println("student is enrolled to " + courses  + "sucessfully!!!!" );
		}
		else {
			System.err.println("student is already enrolled to the course " + courses );
			
		}
		courses.add(Course);
	System.out.println("student enrolled to course");
	}
	
	public void Studentinfo() {
		System.out.println("Student name: "+ name);
		System.out.println("Student id: "+ studentid);
		System.out.println("Student age: "+ age);
			
	}
	//validation methods
	
	public boolean validationAge(int age) {
		if(age>=19 && age<=35) {
			return true;
			}
			else {
				System.out.println("invalid age !!! age needs to between 19 and 35");
				return false;
		}
	}
		
		
	

	public static void main(String[] args) {
		

	}

}
