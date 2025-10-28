package com.cs.encapsulation;

public class EmployeeELC {

	public static void main(String[] args) {
		
		Employee cs = new Employee();
		cs.setEmployeeId(101);
		cs.setEmployeeName("Chandrasekhar");
		cs.setSalary(200.9);
		cs.setBusinessUnit("Collaboration");
		
		
		System.out.println("Employee Details : ");
		System.out.println(cs);
		
		
		Employee shiba = new Employee(102,"Shibashis",500.9,"CX");
		System.out.println(shiba);
		
		
	}

}
