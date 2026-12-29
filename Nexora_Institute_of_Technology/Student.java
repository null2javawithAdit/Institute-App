package Nexora_Institute_of_Technology;

public class Student {
	
	int id;
	private String name;
	private long phoneNo;
	private long altPhoneNo;
	private String course;
	double totalFee;
	double feePaid;
	
	
	
	public Student(int id, String name, long phoneNo, long altPhoneNo, String course, double totalFee) {
		super();
		this.id = id;
		this.name = name;
		this.phoneNo = phoneNo;
		this.altPhoneNo = altPhoneNo;
		this.course = course;
		this.totalFee = totalFee;
	}
	public int getId() {
		return id;
	}
	public double getTotalFee() {
		return totalFee;
	}
	public double getFeePaid() {
		return feePaid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getPhoneNo() {
		return phoneNo;
	}
	public void setPhoneNo(long phoneNo) {
		this.phoneNo = phoneNo;
	}
	public long getAltPhoneNo() {
		return altPhoneNo;
	}
	public void setAltPhoneNo(long altPhoneNo) {
		this.altPhoneNo = altPhoneNo;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	@Override
	public String toString() {
		return "Student [ID = " + id + ", Name = " + name + ", Phone Number = " + phoneNo + ", Course = " + course + "]";
	}
	
	

}
