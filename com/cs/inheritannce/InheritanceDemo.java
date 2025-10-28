package com.cs.inheritannce;

public class InheritanceDemo {
	
	public static void main(String[] args) {
		
		Car bmw = new Car(4, "X4", "Petrol");
		Bike ktm = new Bike(2,"X5","Petrol");
		
		
		bmw.startEnginee();
		bmw.applyBrake();
		System.out.println(bmw);
		
		
		System.out.println("========================");
		
		ktm.startEnginee();
		ktm.applyBrake();
		System.out.println(ktm);
		
	}

}
