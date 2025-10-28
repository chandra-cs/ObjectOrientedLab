package com.cs.inheritannce;

public class Car extends Vehicle {
	
	public Car(int noOfWheels, String model, String fuelType) {
		super(noOfWheels,model,fuelType);
	}

	@Override
	public void startEnginee() {
		System.out.println("Car is starting enginee");
	}
	
	@Override
	public void applyBrake() {
		System.out.println("Car is applying brake");
	}
	
}
