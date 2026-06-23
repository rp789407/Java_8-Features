package com.raj.genericInterface;

import java.util.Arrays;

import com.raj.Demo.Student;

public class Driver
{
	public static void main(String[] args) {
		
		
		
//		Test<Integer> t = (x,y)->
//		{
//			System.out.println("Integer: "+x+y);
//		};
//		
//		t.add(15, 60);
//		
//		Test<Float> t1 = (x,y)->
//		{
//			System.out.println("Float: "+x+y);
//		};
//		
//		t1.add(15.56F, 60.45F 	);
//		
//		
//		Test<Double> t2 = (x,y)->
//		{
//			System.out.println("Double: "+x+y);
//		};
//		
//		t2.add(15.51, 60.62);
		
//		Test<int[]> t =(i)->
//		{
//			System.out.println(Arrays.toString(i));
//		};
//		
//		t.fun(new int[] {20,54,68,94});
//		
		
//		Test<Student> t = (i)->
//		{
//			System.out.println(i.getName());
//			System.out.println(i.getId());
//			System.out.println(i.getAddress());
//		};
//		
//		t.fun(new Student(1, "Raj", "Pune"));
		
//		Test<Integer,Float> t = (i,j)->
//		{
//			System.out.println(i);
//			System.out.println(j);
//		};
//		
//		t.fun(16, 54.2551F);
		
//		Test<String,int[]> t = (i,j)->
//		{
//			System.out.println(i);
//			System.out.println(Arrays.toString(j));
//		};
//
//		t.fun("Rama", new int[] {85,65,47,96,05,4});
		
//		Test<String,Character> t = (i,j)-> System.out.println(i + " : " + j);
//		t.fun("Rama", 'L');
		
		//How to pass return type
		
		
		Test t = (T,U)->
		{
			
		};
		
		t.fun(t, t);
		
		
		
		
	}
}





















