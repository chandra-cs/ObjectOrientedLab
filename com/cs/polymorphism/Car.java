package com.cs.polymorphism;

public class Car extends Vehicle {
	@Override
	public void startEnginee() {
		System.out.println("Car Enginee started");
	}
	
	@Override
	public void applyBrake() {
		System.out.println("Car Brake Applied");
		
	}
	
	@Override
	public void stopEnginee() {
		System.out.println("Car Enginee Stopped");
	}

}
