package com.cs.inheritannce;

public class Bike extends Vehicle {
	
	public Bike(int noOfWheels,String model,String fuelType) {
		super(noOfWheels,model,fuelType);
	}
	
	@Override
	public void applyBrake() {
		System.out.println("Bike brake is applying");
	}
	
	@Override
	public void startEnginee() {
		System.out.println("Bike Enginee started");
	}

	
	
	

}
