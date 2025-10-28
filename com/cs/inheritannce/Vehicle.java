package com.cs.inheritannce;

public class Vehicle {
	
	public int noOfWheels;
	
	public String model;
	
	public String fuelType;
	
	public Vehicle() {	
		super();
	}
	
	
	public Vehicle(int noOfWheels, String model, String fuelType) {
		super();
		this.noOfWheels = noOfWheels;
		this.model = model;
		this.fuelType = fuelType;
	}
	
	



	public void startEnginee() {
		System.out.println("startEnginee() inside Vehicle class");
	}
	
	public void applyBrake() {
		System.out.println("applyBrake() inside Vehicle class");
	}


	@Override
	public String toString() {
		return "Vehicle [noOfWheels=" + noOfWheels + ", model=" + model + ", fuelType=" + fuelType + "]";
	}
	
	
	

	
}
