package com.cs.abstraction;

public class AbstractionDemoImpl extends AbstractionDemo {

	@Override
	public void getEmployeeById(Integer id) {
		
		
		
		System.out.println("Employee Details of id :"+id);
		
	
		System.out.println("Name: Chandra Shekhar");
		System.out.println("Age:21");
		System.out.println("Business unit: Collaboration");
		
	}
	
	public static void main(String[] args) {
		
		AbstractionDemo demo = new  AbstractionDemoImpl();
		demo.getEmployeeById(101);
		
	}

}
