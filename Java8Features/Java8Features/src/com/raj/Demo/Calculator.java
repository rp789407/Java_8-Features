package com.raj.Demo;

public class Calculator 
{
	
	
	public static void calculate(AO ao) {
		//AO-Calculate() Called here 
		ao.calculate(50, 20);
		
	}
	
	public static void main(String[] args) {
		
		Calculator.calculate((a, b)-> System.out.println("Addition : "+(a+b)));
		
		Calculator.calculate(( a,  b) ->System.out.println("Subtraction : "+(a-b)));
		
		Calculator.calculate((a, b)-> System.out.println("Multiplication : "+(a*b)));
		
		Calculator.calculate(( a,  b) -> System.out.println("Division : "+(a-b)));
		
	    
		
		//If we are passing an object to another method is called Object oriented Programming
		
		//Functional Programming
		//If we are passing a method to another method is called as Functional Programming
		
		//Java 8 Features
		//1.Lambda Expression(->):-
		
		//Normal Method 
		//Public void fun(){
		     //Code
		//}
//=====================================================		
		//Lambda Expression
		//(){
		//Code
		//}
		
		//Rules:
		//Lambda Expression is used to implements only functional interface method...
		//1.No Method Name
		//2.No return type 
		//3.No access Modifier direct Arrow Symbol after the method name 
		
		//For Single Line body we used 
		//() -> // code
		
		//For Multiline Body
		//()->
		//->{}
		
		//2.What is Functional Interface??
		//->> The Interface which contains only one abstract method is called functional interface 
		
	     //3. Marker Interface
		//Marker Interface is nothing but which don't have any method....
		
		//Ex.Serializable
		
		//Class Demo implements Serializable
		//{
			
		//}
		
		//Demo d = new Demo();
		//JVM have some special meaning when we implement marker Interface
		
		//3.Generic Interface
		//The interface where we can pass to the interface for Type Safety...
		
		//Ex.Consumer, Supplier, Predicate, Function
	}
}
