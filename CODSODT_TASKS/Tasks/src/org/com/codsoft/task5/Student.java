package org.com.codsoft.task5;

public class Student {
	
	private String Name;
	private int RollNo;
	private String Grade;
	private String Email;
	private String Course;
	
	public Student(String name, int rollNo, String grade, String email, String course) {
		super();
		Name = name;
		RollNo = rollNo;
		Grade= grade;
		Email = email;
		Course = course;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public int getRollNo() {
		return RollNo;
	}

	public void setRollNo(int rollNo) {
		RollNo = rollNo;
	}
	public String getGrade() {
		return Grade;
	}

	public void setGrade(String grade) {
		Grade = grade;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	public String getCourse() {
		return Course;
	}

	public void setCourse(String course) {
		Course = course;
	}

	@Override
	public String toString() {
		return "Students [Name=" + Name + ", RollNo=" + RollNo + ", Grade=" + Grade + ", Email=" + Email
				+ ", CourseName=" + Course + "]";
	}

	
	
	

}