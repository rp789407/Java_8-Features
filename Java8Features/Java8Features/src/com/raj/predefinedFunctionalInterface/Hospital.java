package com.raj.predefinedFunctionalInterface;

public class Hospital 
{
	
	
	private int hId;
	private String hName;
	private String drname;
	private String city;
	
	
	public Hospital(int hId, String hName, String drname, String city) {
		super();
		this.hId = hId;
		this.hName = hName;
		this.drname = drname;
		this.city = city;
	}
	
	public int gethId() {
		return hId;
	}
	public void sethId(int hId) {
		this.hId = hId;
	}
	public String gethName() {
		return hName;
	}
	public void sethName(String hName) {
		this.hName = hName;
	}
	public String getDrname() {
		return drname;
	}
	public void setDrname(String drname) {
		this.drname = drname;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	
	
	

}
