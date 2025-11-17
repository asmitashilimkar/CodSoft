package org.com.codsoft.task5;

import java.util.ArrayList;

public class Stud_Management_System {
	
	 private ArrayList<Student> studList=new ArrayList<>();
	 
	 public void addStudent(Student s) {
		 studList.add(s);
	 }
	 
	 
	 public  boolean removeStudent(int rollNo) {
		 for(Student s :studList) {
			 if(s.getRollNo()==rollNo) {
				 studList.remove(s);
				 return true;
			 }
		 }
		return false; 
	 }
	 
	 
	 public Student searchStudent(int rollNo) {
		 for(Student s:studList) {
			 if(s.getRollNo()==rollNo) {
				 return s;
			 }
		 }
		return null; 
	 }
	 
	 
	 public boolean editStudent(int rollNo ,String newName,String newGrade,String newEmail,String newCourse) {
		 Student s=searchStudent(rollNo);
		 if(s !=null) {
			 s.setName(newName);
			 s.setGrade(newGrade);
			 s.setEmail(newEmail);
			 s.setCourse(newCourse);
			 return true;
		 }
		return false; 
	 }
	 
   
	 public ArrayList<Student>getAllStudents(){
		 return studList;
	 }
	 
	 public boolean isEmpty() {
		 return studList.isEmpty();
	 }
}