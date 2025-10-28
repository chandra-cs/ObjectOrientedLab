package com.cs.interfaces;

public class StudentImpl implements IStudent {

	private String name;
	private int javaMarks;
	private int pythonMarks;
	private int angularMarks;
	
	
	
	
	public StudentImpl(String name, int javaMarks, int pythonMarks, int angularMarks) {
		super();
		this.name = name;
		this.javaMarks = javaMarks;
		this.pythonMarks = pythonMarks;
		this.angularMarks = angularMarks;
	}

	@Override
	public String getName() {
		
		return this.name;
	}

	@Override
	public int getMarks() {
		int totalMarks = this.javaMarks + this.pythonMarks + this.angularMarks;
		return totalMarks;

	}

	@Override
	public void showGrade() {
		int marks = this.getMarks();
		
		if(marks>200)
			System.out.println("Grade-A");
		else if(marks>100)
			System.out.println("Grade-B");
		else
			System.out.println("Fail");
	}

	
}
