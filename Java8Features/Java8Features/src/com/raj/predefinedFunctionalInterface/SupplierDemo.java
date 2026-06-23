package com.raj.predefinedFunctionalInterface;

import java.util.function.Supplier;

public class SupplierDemo {
	
	public static void main(String[] args) {
		
//		Supplier<Integer> s = ()->1000000; 
//		System.out.println(s.get());
		
//		Supplier<String> s =()->
//		{
//			return "Raj".toUpperCase();
//		};
//		
//		System.out.println(s.get());
		
		
//		Supplier<int[]> s=()->
//		{
//			return new int[] {1,2,3,4};
//		};
//		
//		for(int i=0; i<s.get().length; i++) {
//			System.out.println(s.get()[i]);
//		}
		
		
		//Generate Random number
		Supplier<String> s=()->
		{
			
			String otp ="";
			
			for(int i=1;i<=6;i++) {
				otp = otp+ (int) (Math.random() * 10);
			}
			
			return otp;
		};
		
		System.out.println(s.get());
		System.out.println(s.get());
		System.out.println(s.get());
		System.out.println(s.get());
		
		
		
		
		
		
		
	}
}
	