package com.raj.Demo;

public class Users
{
	
	int userid;
	String userName;
	String userPassword;
	
	
	public Users(int userid, String userName, String userPassword) {
		super();
		this.userid = userid;
		this.userName = userName;
		this.userPassword = userPassword;
	}
	
	
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid) {
		this.userid = userid;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getUserPassword() {
		return userPassword;
	}
	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}
	
	
	

}
