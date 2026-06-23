package com.raj.Demo;

import java.util.ArrayList;
import java.util.List;

@FunctionalInterface
public interface Test extends Test2
{
	//This is Marker Interface 
     //And If You add something into it then it's become Functional Interface and dont forget to add @functionalInterface Annotation
	//void add();
	
//	int a = 50; //public static final variable
	
	//int add(int x,int y);
	
//	String get();
	
	//void takeNumber(int[]numbers);
	
//	String[] takeName(String[]names);

	//void takeStudent(Student s1);
	
	//void takeEmployee(Employee e1);
	
	//void takeStudents(Student[]students);
	
	//void takeUsers(Users[]users);
	
	//void takeProducts(Product[]product);
	
	//void takeBooks(Books[]book);
	
	//void takeProduct(ArrayList<Product>product);
	
	//void takeStudent(ArrayList<Student>student);
	
	void takeHospital(List<Hospital>hospital);

	
}
