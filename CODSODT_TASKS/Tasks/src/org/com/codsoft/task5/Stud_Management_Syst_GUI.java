package org.com.codsoft.task5;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class Stud_Management_Syst_GUI extends JFrame{
	
	private Stud_Management_System sms=new Stud_Management_System();
	private JTextField nameField,rollNoField,gradeField,emailField,courseField;
	private JTextArea displayArea;
	
	
	public Stud_Management_Syst_GUI() {
		setTitle("Student Management System");
		setSize(700,550);
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		
		//====Input Panel=======
		
		JPanel inputPanel=new JPanel(new GridLayout(5,2,10,10));
		
		inputPanel.setBorder(BorderFactory.createTitledBorder("Enter Student Details "));
		
		
		inputPanel.add(new JLabel("Name:"));
		nameField=new JTextField();
		inputPanel.add(nameField);
		
		inputPanel.add(new JLabel("Roll No:"));
		rollNoField=new JTextField();
		inputPanel.add(rollNoField);
		
		inputPanel.add(new JLabel("Grade:"));
		gradeField=new JTextField();
		inputPanel.add(gradeField);
		
		inputPanel.add(new JLabel("Email:"));
		emailField=new JTextField();
		inputPanel.add(emailField);
		
		inputPanel.add(new JLabel("Course:"));
		courseField=new JTextField();
		inputPanel.add(courseField);
		
		//====Button=====//
		
		JPanel buttonPanel=new JPanel(new GridLayout(5,7,10,10));
		
		buttonPanel.setBorder(BorderFactory.createTitledBorder("Action"));
		
		JButton addBtn=new JButton("Add");
		JButton removeBtn=new JButton("Remove");
		JButton searchBtn=new JButton("Search");
		JButton showBtn=new JButton("Show");
		JButton editBtn=new JButton("Edit");
		JButton clearBtn=new JButton("Clear");
		
		buttonPanel.add(addBtn);
		buttonPanel.add(removeBtn);
		buttonPanel.add(searchBtn);
		buttonPanel.add(showBtn);
		buttonPanel.add(editBtn);
		buttonPanel.add(clearBtn);
		
		//====== Display====//
		
		displayArea=new JTextArea();
		displayArea.setEditable(false);
		JScrollPane jsp=new JScrollPane(displayArea);
		jsp.setBorder(BorderFactory.createTitledBorder("Student Records"));
		
		//====Layouts===//
		
		setLayout(new BorderLayout(10,10));
		add(inputPanel,BorderLayout.NORTH);
		add(buttonPanel,BorderLayout.CENTER);
		add(jsp,BorderLayout.SOUTH);
		
		//===button action====//
		
		addBtn.addActionListener(e->addStudent());
		removeBtn.addActionListener(e->removeStudent());
		searchBtn.addActionListener(e->searchStudent());
		showBtn.addActionListener(e->showStudents());
		editBtn.addActionListener(e->editStudent());
		clearBtn.addActionListener(e->clearFields());
		
	}

	private void addStudent() {
		try {
			
			String name=nameField.getText();
			int rollNo=Integer.parseInt(rollNoField.getText());
			String grade=gradeField.getText();
			String email=emailField.getText();
			String course=courseField.getText();
			
			if (name.isEmpty()|| grade.isEmpty()||email.isEmpty()||course.isEmpty()) {
				JOptionPane.showMessageDialog(this, "All fields are require");
//				return;
			}
			sms.addStudent(new Student(name,rollNo,grade,email,course));
			JOptionPane.showMessageDialog(this, "Student added successfully !");
			clearFields();
			
		}
		catch(NumberFormatException e){
			JOptionPane.showMessageDialog(this, "Roll number must be numeric !");
		}
	}

	private void removeStudent() {
	   
		try {
			
			int rollNo=Integer.parseInt(rollNoField.getText());
			boolean removed=sms.removeStudent(rollNo);
			
			JOptionPane.showMessageDialog(this,  removed ? "Student removed!" :"Student not found!");
			clearFields();
		}
		catch(NumberFormatException e){
			JOptionPane.showMessageDialog(this, "Enter valid roll number!");
		}
	}

	private void searchStudent() {
		
		try {
			int rollNo=Integer.parseInt(rollNoField.getText());
			Student s=sms.searchStudent(rollNo);
			
			if(s != null) {
				displayArea.setText("Found:\n "+ s.toString());
			}else {
				displayArea.setText("Student not found!");
			}
		}
		catch(NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Enter valid roll number!");
		}
	}

	private void showStudents() {
		
		if(sms.isEmpty()) {
			displayArea.setText("No students available!");
		}
		else {
			StringBuilder data=new StringBuilder("All Students:\n");
			
			for(Student s: sms.getAllStudents()) {
				data.append(s.toString()).append("\n");
			}
			displayArea.setText(data.toString());
		}
	}

	private void editStudent() {
		try {
			
			String newName=nameField.getText();
			int rollNo=Integer.parseInt(rollNoField.getText());
			String newGrade=gradeField.getText();
			String newEmail=emailField.getText();
			String newCourse=courseField.getText();
			
			boolean updated=sms.editStudent(rollNo, newName, newGrade, newEmail, newCourse);
			JOptionPane.showMessageDialog(this,  updated ? "Student details updated successfully!" :"Student not found!");	
		}
		catch(NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Enter valid roll number!");
		}
	}

	private void clearFields() {
		nameField.setText("");
		rollNoField.setText("");
		gradeField.setText("");
		emailField.setText("");
		courseField.setText("");
		displayArea.setText("");
		
	}
	
}