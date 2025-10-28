package com.cs.polymorphism;

public class MethodOverloading {
	
	public static int sum(int x,int y) {
		
		System.out.println("MethodOverloading.sum(int,int)");
		return x+y;
	}
	
	public static double sum(double x,double y) {
		System.out.println("MethodOverloading.sum(double,double)");
		return x+y;
	}
	
	
	public static void main(String[] args) {
		
		int sum = sum(7,9);
		System.out.println("Sum :"+sum);
		
		System.out.println("-======================-");
		
		double sum2 = sum(3.4,7.7);
		System.out.println("sum:"+sum);
		
	}

}
