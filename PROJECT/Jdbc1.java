package PROJECT;
import java.util.Scanner;
import java.sql.*;
public class Jdbc1 {


	

	    public static void main(String[] args) throws Exception {

	       
	        Class.forName("com.mysql.cj.jdbc.Driver");

	        
	        Connection con = DriverManager.getConnection(
	                "jdbc:mysql://localhost:3306/management",
	                "root",
	                ""
	        );

	        Scanner sc = new Scanner(System.in);
	        int choice;

	        do {
	            System.out.println("\n----- Student Management System -----");
	            System.out.println("1. Add Student");
	            System.out.println("2. View All Students");
	            System.out.println("3. Search by Roll No");
	            System.out.println("4. Delete Student");
	            System.out.println("5. Exit");
	            System.out.print("Enter Choice: ");

	            choice = sc.nextInt();
	            sc.nextLine(); 

	            switch (choice) {

	                case 1:
	                   
	                    System.out.print("Enter Roll No: ");
	                    int rollNo = sc.nextInt();
	                    sc.nextLine();

	                    System.out.print("Enter Name: ");
	                    String name = sc.nextLine();

	                    System.out.print("Enter Age: ");
	                    int age = sc.nextInt();

	                    PreparedStatement insertStmt = con.prepareStatement(
	                            "INSERT INTO student (rollNo, name, age) VALUES (?, ?, ?)"
	                    );
	                    insertStmt.setInt(1, rollNo);
	                    insertStmt.setString(2, name);
	                    insertStmt.setInt(3, age);

	                    insertStmt.executeUpdate();
	                    System.out.println("Student Added Successfully!");
	                    break;

	                case 2:
	                   
	                    Statement st = con.createStatement();
	                    ResultSet rs = st.executeQuery("SELECT * FROM student");

	                    System.out.println("\n--- Student List ---");
	                    while (rs.next()) {
	                        System.out.println(
	                                "RollNo: " + rs.getInt(1) +
	                                        ", Name: " + rs.getString(2) +
	                                        ", Age: " + rs.getInt(3)
	                        );
	                    }
	                    break;

	                case 3:
	                 
	                    System.out.print("Enter Roll No to search: ");
	                    int searchRoll = sc.nextInt();

	                    PreparedStatement searchStmt = con.prepareStatement(
	                            "SELECT * FROM student WHERE rollNo = ?"
	                    );
	                    searchStmt.setInt(1, searchRoll);

	                    ResultSet rs2 = searchStmt.executeQuery();

	                    if (rs2.next()) {
	                        System.out.println("Student Found:");
	                        System.out.println("RollNo: " + rs2.getInt(1));
	                        System.out.println("Name: " + rs2.getString(2));
	                        System.out.println("Age: " + rs2.getInt(3));
	                    } else {
	                        System.out.println("Student Not Found!");
	                    }
	                    break;

	                case 4:
	                    
	                    System.out.print("Enter Roll No to delete: ");
	                    int delRoll = sc.nextInt();

	                    PreparedStatement deleteStmt = con.prepareStatement(
	                            "DELETE FROM student WHERE rollNo = ?"
	                    );
	                    deleteStmt.setInt(1, delRoll);

	                    int rows = deleteStmt.executeUpdate();

	                    if (rows > 0) {
	                        System.out.println("Student Deleted Successfully!");
	                    } else {
	                        System.out.println("Student Not Found!");
	                    }
	                    break;

	                case 5:
	                    System.out.println("Exiting...");
	                    break;

	                default:
	                    System.out.println("Invalid Choice!");
	            }

	        } while (choice != 5);

	        con.close();
	        sc.close();
	    }
	}

