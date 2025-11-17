package org.com.codsoft.task2;

import java.util.Scanner;

public class GradeCalculatorMain {

	public static void main(String[] args) {
	
		Scanner s=new Scanner(System.in);
		
		System.out.println("Enter Student Name:- ");		
		String name=s.nextLine();
		
		System.out.println("Enter Roll Number:- ");
		int rollNo=s.nextInt();
		
		System.out.println("Number Of Subjects:-");
		int NumOfSubjects=s.nextInt();
		
		int[]marks=new int[NumOfSubjects];
		for(int i=0;i<NumOfSubjects;i++) {
			System.out.println("Enter marks For Subject " + (i+1));
			marks[i]=s.nextInt();
		}
		
		Student stud=new Student(name,rollNo,marks);
		GradeCalculator GC = new GradeCalculator();
		int total= GC.Total(stud.getMarks());
		double average=GC.Average(total, NumOfSubjects);
		String grade=GC.Grade(average);
		
		System.out.println("\n--- Result----");
		System.out.println("Student Name :- "+ stud.getName());
		System.out.println("Roll No :- "+ stud.getRollNo());
		System.out.println("Total Marks :- "+total);
		System.out.printf("Percentage: %.2f%% \n ",average);
		System.out.println("Grade:- " +grade);
		
		s.close();


	}

}