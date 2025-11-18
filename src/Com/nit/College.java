package Com.nit;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;


public class College {
	
	private static final String FILE_NAME = "Student.csv";
	 
	//adding Student to the file(append)
    public static void addStudent(Student student) {
    
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(student.toString());
            bw.newLine();
            System.out.println("Student added successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // View All Students
    public static void viewAllStudents() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            System.out.println("======================================");
            System.out.println("sno\tsname\tcourse\tfee");
            System.out.println("======================================");

            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                
                for(String value : values ) {
                	System.out.print(value+ "\t");
                }
                System.out.println();
            }
            System.out.println("======================================");
        } catch (IOException e) {
            System.out.println("No records found.");
        }
    }

    // Search Student by ID
    public static void searchStudent(int sid) {
        boolean found = false;
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (Integer.parseInt(data[0]) == sid) {
                    found = true;
                    System.out.println("Student Found -> " + line);
                    
                    return; //student is found 
                    		//hence terminating loop and method execution
                }
            }
            
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (!found) {
            System.out.println("Student not found.");
        }
    }

    // Delete Student by ID
    public static void deleteStudent(int sid) {

		StringBuffer sb = new StringBuffer();
        try (
        	BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))
        ) {

            boolean deleted = false;
			
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (Integer.parseInt(data[0]) == sid) {
                    deleted = true;
                    continue; // skip this student
                    			//and copy remaining students
                }
                sb.append(line);
                sb.append('\n');
            }

            if (deleted) {
                try(BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))){
                	bw.write(sb.toString());
                	bw.flush();
                }catch(IOException e) { e.printStackTrace();}
                
                System.out.println("Student deleted successfully.");
            } else {
                System.out.println("Student not found.");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    } 
    
}