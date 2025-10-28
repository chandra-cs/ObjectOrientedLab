package com.cs.encapsulation;

public class StudentELC {
	
	public static void main(String[] args) {
		
		Student cs = new Student();
		cs.setStudentId(101);
		cs.setStudentName("Chandrasekhar");
		cs.setMarks(56D);
		
		System.out.println(cs);
		
		Student shiba = new Student(102,"Shibashis",78D);
		System.out.println(shiba);
		
	}

}
