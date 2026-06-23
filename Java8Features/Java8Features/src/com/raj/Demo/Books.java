package com.raj.Demo;

public class Books 
{
    int Book_id;
	
	String Title;
	
	double prize;
	
	
	public Books(int book_id, String title, double prize) {
		super();
		Book_id = book_id;
		Title = title;
		this.prize = prize;
	}

	public int getBook_id() {
		return Book_id;
	}

	public void setBook_id(int book_id) {
		Book_id = book_id;
	}

	public String getTitle() {
		return Title;
	}

	public void setTitle(String title) {
		Title = title;
	}

	public double getPrize() {
		return prize;
	}

	public void setPrize(double prize) {
		this.prize = prize;
	}

	
	
	
	

}
