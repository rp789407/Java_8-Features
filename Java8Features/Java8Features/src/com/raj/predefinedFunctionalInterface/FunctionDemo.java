package com.raj.predefinedFunctionalInterface;

import java.util.function.Function;

public class FunctionDemo 
{
	public static void main(String[] args) {
		
//		Function<Integer, String> f = (i)->
//		{
//			return "Raj";
//		};
//		
//		String apply = f.apply(100);
//		System.out.println(apply);
		
		
		//WAJP to take int array and return the sum of that array 
		
		Function<int[], Integer> f = (i)->
		{
			int sum =0;
			for(int x:i)
			{
				sum = sum + x;
			}
			return sum;
		};
		
		int sum = f.apply(new int[] {1,2,3,4,5});
		System.out.println(sum);
	}

}
