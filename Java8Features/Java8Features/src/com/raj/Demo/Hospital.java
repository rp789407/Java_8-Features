package com.raj.Demo;

public class Hospital
{
	
	static {
		System.out.println("         Dr.Nilu Phule's      ");
		System.out.println("Sainath Hospital,Near Dwarka Circle,Nashik");
		System.out.println();
		System.out.println("=== Patient Details ===");
		System.out.println();
		System.out.println();
	}
	
	int patientID;
	String pName;
	int wardNo;
	String hospitalName = "Sainath Hospital";
	String departmentName;
	String doctorName;
	
	public Hospital(int patientID, String pName, int wardNo, String hospitalName, String departmentName,
			String doctorName) {
		super();
		this.patientID = patientID;
		this.pName = pName;
		this.wardNo = wardNo;
		this.hospitalName = hospitalName;
		this.departmentName = departmentName;
		this.doctorName = doctorName;
	}
	
	
	public int getPatientID() {
		return patientID;
	}
	public void setPatientID(int patientID) {
		this.patientID = patientID;
	}
	public String getpName() {
		return pName;
	}
	public void setpName(String pName) {
		this.pName = pName;
	}
	public int getWardNo() {
		return wardNo;
	}
	public void setWardNo(int wardNo) {
		this.wardNo = wardNo;
	}
	public String getHospitalName() {
		return hospitalName;
	}
	public void setHospitalName(String hospitalName) {
		this.hospitalName = hospitalName;
	}
	public String getDepartmentName() {
		return departmentName;
	}
	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}
	public String getDoctorName() {
		return doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
}
