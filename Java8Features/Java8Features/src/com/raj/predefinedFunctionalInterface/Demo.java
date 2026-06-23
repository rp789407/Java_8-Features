package com.raj.predefinedFunctionalInterface;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map.*;
import java.util.Scanner;
import java.util.function.Consumer;

import com.raj.Demo.Books;
import com.raj.Demo.Main;

public class Demo {
	
    public static void main(String[] args) {
		
//    	Consumer<Integer> c = (i)-> System.out.println(i+i);
//    	c.accept(4522);
    	
//    	Consumer<String> c = (i)-> System.out.println("Hello : "+i.toUpperCase());
//    	c.accept("Raj Patil");
//    	c.accept("Harish Nerkar");
//    	c.accept("Paresh Bagul");
//    	c.accept("Anushka");
    	
//    	Consumer<int[]> c = (i) ->
//    	{
//    		for(int j : i) {
//    			
//    			System.out.println(j);    			
//    		}
//    		System.out.println("=======================");
//    	};
//    	
//    	int arr[]= {10,20,30,40,50,60,70,80,90,100};
//    	int arr1[]={100,90,80,70,60,50,40,30,20,10};
//    	int arr2[]={2,4,6,8,10,12,14,16,18,20};
//    	c.accept(arr); 
//    	c.accept(arr);
//    	c.accept(arr2);
    	
    	//Use Consumer and print only the names which are starting with S char
    	//Use Consumer ande print only the name which length is less than 5
//    Consumer<String[]> c = (i)->
//    {
//    	for(String s:i) {
//    		
////    		if(s.startsWith("N"))
//    		if(s.length()>10)
//    			System.out.println(s);
//    	}
//    };
//    
//    String[] names = {"Radhika", "Uma", "Rakesh", "Kalpesh", "Neha"};
//    c.accept(names);
    	
    	//Use Consumer to print Employee
//    	//This code for Single Employee
//    	Consumer<Employee> e = (i)->
//    	{
//    	  System.out.println("Employee Id: "+i.geteID());
//    	  System.out.println("Employee Name: "+i.geteName());
//    	  System.out.println("Employee Salary: "+i.getSalary());
//    	};
//    	
//    	Employee e1 = new Employee();
//    	e1.seteID(501);
//    	e1.seteName("Raju Bhai");
//    	e1.setSalary(5410000);
//    
//         e.accept(e1);
    	
    	//This code for Multiple Employee
//    	Consumer<Employee[]> c = (employees)->
//    	{
//    	  for (Employee e : employees) {
//			System.out.println("Employee ID: "+e.geteID());
//			System.out.println("Employee Name"+e.geteName());
//			System.out.println("Employee Salary: "+e.getSalary());
//			System.out.println("=====================================");
//		}
//    	  
//    	};
//    	
//    	Employee e1 = new Employee(506,"Aayush",95642);
//    	Employee e2 = new Employee(503,"Lakshman",453000);
//    	Employee e3 = new Employee(506,"Aayush",95642);
//    	
//    	Employee[] emps = new Employee[3];
//    	emps[0]=e1;
//    	emps[1]=e2;
//    	emps[2]=e3;
//    	
//    	c.accept(emps);
    	
    	//Consumer Using List interface
    	//Increase salary of employee whose id is == 2 increase by 2000
    	
    	Consumer<ArrayList<Employee>> c = (i)->
    	{

    		for (Employee e: i) {
    	
    			if(e.geteID()==506) {
    				double salary = e.getSalary();
    				double updateSalary = salary+2000;
    				e.setSalary(updateSalary); 				
    			}
			}
    		for (Employee e : i) {
				System.out.println("Id: "+e.geteID());
		        System.out.println("Name: "+e.geteName());
		            System.out.println("Salary: "+e.getSalary());
				    System.out.println("==============================");
				}
    	};
          
    	Employee e1 = new Employee(506,"Chetan",95642);
    	Employee e2 = new Employee(502,"Lakshman",453000);
    	Employee e3 = new Employee(508,"Aayush",95642);
    	Employee e4 = new Employee(542, "Nikhil", 452222);

         ArrayList<Employee> employees = new ArrayList<Employee>();
         employees.add(e1);
         employees.add(e2);
         employees.add(e3);
         employees.add(e4);
         
         c.accept(employees); 
    	
//    	Consumer<ArrayList<Books>> b = (i)->
//    	{
//    		for (Books bk : i) {
//				System.out.println("Book Id: "+bk.getBook_id());
//				System.out.println("Book Name: "+bk.getTitle());
//				System.out.println("Book Prize: "+bk.getPrize());
//				System.out.println("==============================");
//			}
//    	};
//    	
//    	Books b1 = new Books(501, "The Fearless", 250);
//    	Books b2 = new Books(502, "Accept the Situation", 210);
//    	Books b3 = new Books(60, "The Demon", 360);
//    	
//    	ArrayList<Books> al = new ArrayList<>();
//    	al.add(b1);
//    	al.add(b2);
//    	al.add(b3);
//    	
//        b.accept(al);	
    	
//    	Consumer<ArrayList<Hospital>> c = (i)->
//    	{
//    		for (Hospital  hp : i) {
//				System.out.println("Hospital Id: "+hp.gethId());
//			    System.out.println("Hospital Name: "+hp.gethName());
//			    System.out.println("Consulatant Dr: "+hp.getDrname());
//			    System.out.println("City: "+hp.getCity());
//			    System.out.println("========================================");
//			}
//    	};
//    	
//    	Hospital h1 = new Hospital(1231, "Sahyadri Hospital", "Dr.Goyal", "Nashik");
//    	Hospital h2 = new Hospital(5632, "Padmavat Hospital", "Suryakant shinde", "Mumbai");
//    	Hospital h3 = new Hospital(8956, "Parvati Clinic", "Dr.Supriya Bhosale", "Chopda");
//    	Hospital h4 = new Hospital(4521, "Kurushetra Child Clinic", "Dr.Patil", "Shirpur");
//    	
//    	ArrayList<Hospital> hp = new ArrayList<>();
//    	hp.add(h1);
//    	hp.add(h2);
//    	hp.add(h3);
//    	hp.add(h4);
//    	
//    	c.accept(hp);
    }
}
