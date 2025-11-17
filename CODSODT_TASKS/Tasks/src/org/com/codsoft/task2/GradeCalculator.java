package org.com.codsoft.task2;

public class GradeCalculator {
	
	public int Total(int [] marks) {
		
		int total=0;
		for(int mark:marks) {
			total+=mark;
		}
		return total;
		
	}
	
	public double Average(int total,int subjects) {
		
		return(double)total/subjects;
	}
	
 public String Grade(double average) {
		if(average>=90) {
			return "A+";
		}
		else if(average>=80) {
			return "A";
		}
		else if(average>70) {
			return "B";
		}
		else if(average>60) {
			return "C";
		}
		else if(average>50) {
			return "D";
		}
		else {
			return "Fail";
		}
		

	}

	
}