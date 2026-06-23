package com.raj.predefinedFunctionalInterface;

public class Employee 
{
  // to convert object address into string representation then we can used toString method.
	@Override
	public String toString() {
		return "Employee [eID= " + eID + ", eName= " + eName + ", salary= " + salary + "]";
	}

	private int eID;
	
	private String eName;
	
	private double salary;
	
	
	public Employee(int eID, String eName, double salary) {
		super();
		this.eID = eID;
		this.eName = eName;
		this.salary = salary;
	}
	

	public int geteID() {
		return eID;
	}

	public void seteID(int eID) {
		this.eID = eID;
	}

	public String geteName() {
		return eName;
	}

	public void seteName(String eName) {
		this.eName = eName;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}


	
	
	

}
