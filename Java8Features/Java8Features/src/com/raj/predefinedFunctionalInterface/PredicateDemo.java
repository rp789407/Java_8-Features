package com.raj.predefinedFunctionalInterface;

import java.util.ArrayList;
import java.util.function.Predicate;

public class PredicateDemo {

	
	public static void main(String[] args) {
		
//		Predicate<Integer> p = (Integer i)->
//		{
//			return i%2==0;
//		};
//		System.out.println(p.test(150));
		
//		Predicate<Integer> p = (i)-> i%2==0;
//		System.out.println(p.test(120));
		
		//Lets take an array here 
//		
//		String[] names = {"Ram", "Bharat", "Lakshman", "Shatrugnh"};
//		
//		Predicate<String> p1 = (name) -> name.startsWith("B");
//		
//		for (String name : names) {
//			if(p1.test(name))
//				System.out.println(name);
//		}
		
		Employee e1 = new Employee(1, "Raj Patil", 45000);
		Employee e2 = new Employee(2, "Punam Patil", 42000);
		Employee e3 = new Employee(3, "Lalit Mali", 43000);
		Employee e4 = new Employee(4, "Rohini Singh", 33000);
		Employee e5 = new Employee(5, "Kalpesh", 220000);
		
		ArrayList<Employee> employees = new ArrayList<>();
		employees.add(e1);
		employees.add(e2);
		employees.add(e3);
		employees.add(e4);
		employees.add(e5);
		
		Predicate<Employee> p1=(emp)->emp.getSalary() > 40000;
		
		Predicate<Employee> p2=(emp)->emp.geteName().startsWith("R");
		
		Predicate<Employee> merged = p1.and(p2);
		
		for(Employee e: employees)
		{
			if(merged.test(e))
			{
			System.out.println(e);	
			}
			//else {
//				System.out.println("No Record Found");
//				
//			}
		}
		
		
		
	}
}
