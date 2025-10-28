package com.cs.polymorphism;

public class Bike extends Vehicle {
	
	@Override
	public void startEnginee() {
		System.out.println("Bike Enginee Started");
	}
	
	@Override
	public void applyBrake() {
		System.out.println("Bike brake applied");
	}
	
	@Override
	public void stopEnginee() {
		System.out.println("Bike Enginee Stopped");
	}
	

}
