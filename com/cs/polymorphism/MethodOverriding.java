package com.cs.polymorphism;

public class MethodOverriding {
	
	public static void main(String[] args) {
		
		Vehicle car = new Car();
		
		Vehicle bike = new Bike();
		
		car.startEnginee();
		car.applyBrake();
		car.stopEnginee();
		
		System.out.println("========================");
		bike.startEnginee();
		bike.applyBrake();
		bike.stopEnginee();
		
	}

}
