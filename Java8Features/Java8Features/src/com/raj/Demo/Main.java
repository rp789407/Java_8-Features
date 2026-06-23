package com.raj.Demo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Main 
{
	
//	@Override
//	public String[] takeNumber(String[] names) {
//		// TODO Auto-generated method stub
//		return names;
//	} 
	
//	@Override
//	public String[] takeName(String[] names) {
//		// TODO Auto-generated method stub
//		return names;
//	}
	
	public static void main(String[] args) {
// 		Main main = new Main();
// 		String [] s = main.takeName(new String[] {"Ram","Lakshman", "Bharat","Shatrughn"});
//		
// 		
// 		for(String i:s) {
// 			System.out.println(i);
// 		}
		
//		Test t = (names)->
//		{
//			String[] newArray = new String[4];
//			for(int i=0;i<names.length;i++)
//			{
//				if(names[i].length()>=4)
//				{
//					newArray[i] = names[i];
//				}
//			}
//			return newArray;
//		};
//		
//		String[] s = t.takeName(new String[] {"Ram","Lakshamn","Bharat","Shatrughn"});
//		for(String i:s) {
//			System.out.println(i);
//		}
//		
		
//		Test t = (s1)->
//		{
//			System.out.println(s1.getName());
//			System.out.println(s1.getId());
//			System.out.println(s1.getAddress());
//		};
//		
//		Student s1 = new Student(1, "Raj", "Shirpur");
//		t.takeStudent(s1);
//		
		
//		Test t = (e1)->
//		{
//			System.out.println("Employee Id : "+e1.getEmpId());
//			System.out.println("Employee Name : "+e1.getEmpName());
//			System.out.println("Employee Contact No : "+e1.getEmpContact());
//		};
//		
//		Employee e1 = new Employee(101, "Ramesh", 9322542796L);
//		t.takeEmployee(e1);
//		
		//For Student array
		
//		Test t =  (students)->
//		{
//			for(Student ss:students)
//			{
//				System.out.println(ss.getId());
//				System.out.println(ss.getName());
//				System.out.println(ss.getAddress());
//				
//				System.out.println("============================ ");
//			}
//		};
//		
//		Student s1 = new Student(101,"Raj Patil","Pune");
//		Student s2 = new Student(102,"Vaihav","Nashik");
//		
//		Student[] students = new Student[2];
//		students[0]=s1;
//		students[1]=s2;
//		
//		t.takeStudents(students); 
//		
		
		//For Users Array
//		Test t = (users)->
//		{
//			for(Users us:users) {
//				System.out.println("User id: "+us.getUserid());
//				System.out.println("User Name: "+us.getUserName());
//				System.out.println("User Password: "+us.getUserPassword());
//				
//				System.out.println("=============================s");
//			}
//		};
//		
//		Users u1 = new Users(101, "coolBubble2", "Rajpatil@654894");
//		Users u2 = new Users(102, "Kalpya@45", "Debrya@45");
//		
//		Users[] user = new Users[2];
//		user[0]=u1;
//		user[1]=u2;
//		
//		t.takeUsers(user);
		
		//For Product
		
	
		
//		Test t = (book)->
//		{
//		  for (Books bk : book) {
//			  System.out.println("Book Id: "+bk.getBook_id());
//			  System.out.println("Book title: "+bk.getTitle());
//			  System.out.println("Book Price: "+bk.getPrize());
//			  
//			  System.out.println("=================================== ");
//			
//		}
//		};
//		Books b1 = new Books(2022, "Think And Grow Rich", 250);
//		Books b2 = new Books(4169, "The Pragmatic Programmer", 400);
//		Books b3 = new Books(5125, "The Wing Man", 600);
//		
//		Books[] book = new Books[3];
//		book[0]=b1;
//		book[1]=b2;
//		book[2]=b3;
//		t.takeBooks(book);
		
		//For Product Arraylist
//		Test t = (product)->
//		{
//			for(Product p : product) {
//				System.out.println(p.getProductId());
//				System.out.println(p.getProductName());
//				System.out.println(p.getProductPrize());
//				
//				System.out.println("==================================");
//			}
//		};
//		
//		ArrayList<Product> al = new ArrayList<>();
//		al.add(new Product(1,"samsung A18",4500));
//		al.add(new Product(2, "Laptop", 45000));
//		al.add(new Product(3, "Camera Ultra 8k", 4500000));
//		
//		
//		t.takeProduct(al);
		
//		Test t = (student)->
//		{
//			for(Student s : student) {
//				System.out.println("Student id: "+s.getId());
//				System.out.println("Student Name: "+s.getName());
//				System.out.println("Student Address: "+s.getAddress());
//				System.out.println("============================================");
//			}
//		};
//		ArrayList<Student> al = new ArrayList();
//		al.add(new Student(401, "Rahil", "Pune"));
//		al.add(new Student(455, "Taniya", "Vapi"));
//		al.add(new Student(465, "ashwini", "Nashik"));
//		
//		t.takeStudent(al);
		
		
		
		Test t = (hospital)->
		{
			for(Hospital h1:hospital)
			{
				System.out.println("Patient ID: "+h1.patientID);
				System.out.println("Patient Name: "+h1.pName);
				System.out.println("Ward No: "+h1.wardNo);
				System.out.println("Hospital Name: "+h1.hospitalName);
				System.out.println("Department Name: "+h1.departmentName);
				System.out.println("Consulting Doctor: "+h1.doctorName);
				System.out.println("=====================================");
			}
		};
		
		List<Hospital> al = new ArrayList<>();
		al.add(new Hospital(201, "Raghunath Kambde", 6, "Sainath Hospital", "Cardio Vascular Artery", "Dr.Sainath Raghuwanshi"));
		al.add(new Hospital(205, "Manish Suryawanshi", 8, "Sainath Hospital", "Spinal Surgery", "Dr.Vishnu Rajaram"));
		al.add(new Hospital(502, "Rahul baburao", 4, "Sainath Hospital", "Neurology", "Dr.Yakub Shaikh"));
		
		t.takeHospital(al);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		Test t1 = ()-> System.out.println("Add Method1");
//		
//		Test t2 = ()-> System.out.println("Add Method2");
//		
//		Test t3 = ()-> System.out.println("Add Method3");
//		t1.add();
//		t2.add();
//		t3.add();
		
		//For Single Used 
//		Test t1 = (x)-> System.out.println(x+x);
//	
//		 t1.add(12);
//		 
//		 //For Multiple Used 
//		 Test t =(y)->{
//			 System.out.println(y-y);
//			 System.out.println(y*y);
//			 System.out.println(y/y); 
//		 };;;
//		 
//		 t.add(13);
//		
//		Test t = (s)-> {
//			System.out.println(s);
//		};
//		
//		t.add("Raj Patil Jindabad");
//		
//		Test t = (i,j)-> i+j;
//		 
//		 System.out.println(t.add(12, 15));
//		 
		
//		Test t =()->
//		{
//			return "Raj And Java";
//		};
//		
//		System.out.println(t.get());
		
		//Array in Lambda Expression
		
//		Test t = (numbers)->
//			{
////			
////			for(int i=0;i<numbers.length;i++) {
////				System.out.println(numbers[i]);
////			}
//				
//				for(int i:numbers) {
//					if(i%2==0)
//						System.out.println(i);
//				}
//			
//		};
//		
//		//int [] nums = {1,2,3,4,5};
//		t.takeNumber(new int[] {23,51,95,36,45});	
		
//		Main main = new Main();
//		String[] s = main.takeNumber(new String[] {"Ram","Shaym","Hari"});
//		
//		for(String i: s) {
//			System.out.println(i);
//		}
//	}
	
		//Using
		
		
		
		}

	
	
}
