package com;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentMangementSystem {

	 private static ArrayList<Student> students = new ArrayList<>();
	    private static Scanner sc = new Scanner(System.in);

	    
	    public static void addStudent() {
	        System.out.print("Enter Student ID: ");
	        int id = sc.nextInt();
	        sc.nextLine(); 
	        
	        // Checking if ID already exists
	        for (Student s : students) {
	            if (s.getId() == id) {
	                System.out.println("Student ID already exists! Try again with a different ID.");
	                return; 
	            }
	        }
	        
	        System.out.print("Enter Student Name: ");
	        String name = sc.nextLine();
	        System.out.print("Enter Marks: ");
	        double marks = sc.nextDouble();

	        students.add(new Student(id, name, marks));
	        System.out.println("Hola!!! Student added successfully!");
	    }

	   
	    public static void viewStudents() {
	        if (students.isEmpty()) {
	            System.out.println("No student records found!");
	        } else {
	            System.out.println("\n--- Student Records ---");
	            for (Student s : students) {
	                System.out.println(s);
	            }
	        }
	    }

	  
	    public static void updateStudent() {
	        System.out.print("Enter Student ID to update: ");
	        int id = sc.nextInt();
	        sc.nextLine(); 

	        for (Student s : students) {
	            if (s.getId() == id) {
	                System.out.print("Enter new name: ");
	                String newName = sc.nextLine();
	                System.out.print("Enter new marks: ");
	                double newMarks = sc.nextDouble();

	                s.setName(newName);
	                s.setMarks(newMarks);
	                System.out.println(" Student updated successfully!");
	                return;
	            }
	        }
	        System.out.println("Student ID not found!");
	    }

	  
	    public static void deleteStudent() {
	        System.out.print("Enter Student ID to delete: ");
	        int id = sc.nextInt();

	        for (Student s : students) {
	            if (s.getId() == id) {
	                students.remove(s);
	                System.out.println("Student deleted successfully!");
	                return;
	            }
	        }
	        System.out.println(" Student ID not found!");
	    }

	    public static void main(String[] args) {
	        boolean running = true;
	        while (running) {
	            System.out.println("\n=== Student Record Management System ===");
	            System.out.println("1. Add Student");
	            System.out.println("2. View Students");
	            System.out.println("3. Update Student");
	            System.out.println("4. Delete Student");
	            System.out.println("5. Exit");
	            System.out.print("Enter choice: ");
	            int choice = sc.nextInt();

	            switch (choice) {
	                case 1: addStudent(); break;
	                case 2: viewStudents(); break;
	                case 3: updateStudent(); break;
	                case 4: deleteStudent(); break;
	                case 5:
	                    running = false;
	                    System.out.println("Exiting... Goodbye!");
	                    break;
	                default:
	                    System.out.println(" Invalid choice, try again!");
	            }
	        }
	        sc.close();
	    }
}
