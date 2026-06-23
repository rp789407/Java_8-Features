package com.raj.Demo;

public class Employee 
{
	
	int empId;
	
	String empName;
	
	Long empContact;
	
	public Employee(int empId, String empName, Long empContact) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empContact = empContact;
	}
	
	
	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public Long getEmpContact() {
		return empContact;
	}

	public void setEmpContact(long empContact) {
		this.empContact = empContact;
	}

	

    
	
	
	
	

}
