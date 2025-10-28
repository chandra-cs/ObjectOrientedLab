package com.cs.interfaces;

public class StudentELC {
	
	public static void main(String[] args) {
		
		StudentImpl student = new StudentImpl("Chandra", 5, 67, 87);
		System.out.println("Name:"+student.getName()); 
		System.out.println("Marks:"+student.getMarks());
		student.showGrade();
		
	}

}
