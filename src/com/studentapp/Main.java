package com.studentapp;

public class Main {

	public static void main(String[] args) {
	System.out.println("*******Studement management system*******");
	Student s1;
	s1= new Student("kajal", 22,"s1");
	s1.Studentinfo();
	s1.enrollCourses("java");
	s1.enrollCourses("sql");
	System.out.println(s1);

	}

}
