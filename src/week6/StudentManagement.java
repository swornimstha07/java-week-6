package week6;

import java.util.ArrayList;

public class StudentManagement {
	static ArrayList<String> students = new ArrayList<>();
	public static void main(String[] arg) {
		
		System.out.println("Welcome to Student Management System");
		System.out.println("=========================");
		
		addStudent("Swornim");
		addStudent("Riman");
		addStudent("Ankit");
		addStudent("Anil");
		
		displayInfo();
		
	}
	
	public static void addStudent(String name) {
			
		students.add(name);
		System.out.println(name+" addesd successfully.\n");
		
	}
	public static void displayInfo() {
		
		System.out.println("Student List: \n");
		for(String student:students) {
			System.out.println(student);
		}
	}
	public static void deleteStudent(String name) {
		
		if(students.remove(name)) {
			
			System.out.println(name+" record deleted.");
			
		}else {
			
			System.out.println(name+" record not found.");
			
		}
		
		
	}
}

