package com.raj.predefinedFunctionalInterface;

public class Books {
	private int bookId;
	private String bName;
	private double salary;
	
	
	
	public Books(int bookId, String bName, double salary) {
		super();
		this.bookId = bookId;
		this.bName = bName;
		this.salary = salary;
	}
	
	public int getBookId() {
		return bookId;
	}
	public void setBookId(int bookId) {
		this.bookId = bookId;
	}
	public String getbName() {
		return bName;
	}
	public void setbName(String bName) {
		this.bName = bName;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
}
