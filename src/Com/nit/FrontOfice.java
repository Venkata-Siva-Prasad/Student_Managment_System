package Com.nit;

import java.util.Scanner;

import Com.nit.College;
import Com.nit.Student;

public class FrontOfice {
	
	public static void main(String[] args) {
		
        Scanner scn = new Scanner(System.in);
        
        while (true) {
        	
            System.out.println("\n==== Student Management System ====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Choose an option: ");
            int choice = scn.nextInt(); scn.nextLine(); // consume newline

            switch (choice) {
                case 1: {
                    System.out.print("Enter SID: ");
                    int sid = scn.nextInt(); scn.nextLine();
                    
                    System.out.print("Enter SName: ");
                    String sname = scn.nextLine();
                    
                    System.out.print("Enter Course: ");
                    String course = scn.nextLine();
                    
                    System.out.print("Enter Fee: ");
                    double fee = scn.nextDouble(); scn.nextLine();
                    
                    Student student = new Student(sid, sname, course, fee);
                    
                    College.addStudent(student);
                    break;
                }
                case 2: {
                    College.viewAllStudents();
                    break;
                }
                case 3: {
                    System.out.print("Enter Student ID to search: ");
                    int sid = scn.nextInt();
                    College.searchStudent(sid);
                    break;
                }
                    
                case 4:
                    System.out.print("Enter Student ID to delete: ");
                    int sid = scn.nextInt();
                    College.deleteStudent(sid);
                    break;

                case 5:
                    System.out.println("Exiting... Goodbye!");
                    scn.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
                  
            }
        }
    }
}
