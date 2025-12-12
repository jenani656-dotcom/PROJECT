package PROJECT;

import java.sql.*;
import java.util.Scanner;

public class Jdbc_LibrarySystem {

    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/librarydb", "root", ""
        );

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n----- Library Menu -----");
            System.out.println("1. Add Book");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. View All Books");
            System.out.println("5. View Issued Books");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    PreparedStatement add = con.prepareStatement(
                            "INSERT INTO books VALUES (?, ?, ?, false)"
                    );
                    add.setInt(1, id);
                    add.setString(2, title);
                    add.setString(3, author);
                    add.executeUpdate();

                    System.out.println("Book Added Successfully!");
                    break;

                case 2:
                    System.out.print("Enter Book ID to Issue: ");
                    int issueId = sc.nextInt();

                    PreparedStatement issue = con.prepareStatement(
                            "UPDATE books SET isIssued = true WHERE id = ?"
                    );
                    issue.setInt(1, issueId);

                    if (issue.executeUpdate() > 0)
                        System.out.println("Book Issued!");
                    else
                        System.out.println("Book Not Found!");

                    break;

                case 3:
                    System.out.print("Enter Book ID to Return: ");
                    int retId = sc.nextInt();

                    PreparedStatement ret = con.prepareStatement(
                            "UPDATE books SET isIssued = false WHERE id = ?"
                    );
                    ret.setInt(1, retId);

                    if (ret.executeUpdate() > 0)
                        System.out.println("Book Returned!");
                    else
                        System.out.println("Book Not Found!");
                    break;

                case 4:
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM books");

                    System.out.println("\n--- All Books ---");
                    while (rs.next()) {
                        System.out.println(
                                rs.getInt("id") + " | " +
                                        rs.getString("title") + " | " +
                                        rs.getString("author") + " | Issued: " +
                                        rs.getBoolean("isIssued")
                        );
                    }
                    break;

                case 5:
                    PreparedStatement ps = con.prepareStatement(
                            "SELECT * FROM books WHERE isIssued = true"
                    );
                    ResultSet rs2 = ps.executeQuery();

                    System.out.println("\n--- Issued Books ---");
                    while (rs2.next()) {
                        System.out.println(
                                rs2.getInt("id") + " | " +
                                        rs2.getString("title") + " | " +
                                        rs2.getString("author")
                        );
                    }
                    break;

                case 6:
                    System.out.println("Exiting Library...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        con.close();
    }
}
