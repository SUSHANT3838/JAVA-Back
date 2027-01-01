// import Std.*;

// public class Main {
//     public static void main(String []args){
//         Student s1 = new Student("Sushant", 101);
//         Student s2 = new Student("Rutuja", 102);
        
        
//         s1.display();
//         s2.display();
//     }
// }

import java.sql.*;
import java.util.Scanner;

public class Main {

    static final String URL =
        "jdbc:mysql://localhost:3306/student_db";

    static final String USER = "root";
    static final String PASSWORD = "Shete@1234";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                URL, USER, PASSWORD
            );

            System.out.println("Database Connected Successfully!");

            System.out.println("\n1. Add Student");
            System.out.println("2. Display Students");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Roll Number: ");
                    int roll = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Java Marks: ");
                    int java = sc.nextInt();

                    System.out.print("Enter Python Marks: ");
                    int python = sc.nextInt();

                    System.out.print("Enter DBMS Marks: ");
                    int dbms = sc.nextInt();

                    if (java < 0 || java > 100 ||
                        python < 0 || python > 100 ||
                        dbms < 0 || dbms > 100) {

                        System.out.println("Invalid marks!");
                        break;
                    }

                    int total = java + python + dbms;
                    double percentage = total / 3.0;

                    String sql = """
                        INSERT INTO students
                        (roll_no, name, java_marks,
                         python_marks, dbms_marks,
                         total, percentage)
                        VALUES (?, ?, ?, ?, ?, ?, ?)
                        """;

                    PreparedStatement ps =
                        con.prepareStatement(sql);

                    ps.setInt(1, roll);
                    ps.setString(2, name);
                    ps.setInt(3, java);
                    ps.setInt(4, python);
                    ps.setInt(5, dbms);
                    ps.setInt(6, total);
                    ps.setDouble(7, percentage);

                    int rows = ps.executeUpdate();

                    if (rows > 0) {
                        System.out.println(
                            "Student Added Successfully!"
                        );
                    }

                    ps.close();
                    break;

                case 2:
                    String query = "SELECT * FROM students";

                    Statement stmt = con.createStatement();
                    ResultSet rs = stmt.executeQuery(query);

                    System.out.println("\nStudent Records:");

                    while (rs.next()) {

                        System.out.println(
                            "Roll No: " + rs.getInt("roll_no")
                        );

                        System.out.println(
                            "Name: " + rs.getString("name")
                        );

                        System.out.println(
                            "Total: " + rs.getInt("total")
                        );

                        System.out.println(
                            "Percentage: " +
                            rs.getDouble("percentage")
                        );

                        System.out.println("-------------------");
                    }

                    rs.close();
                    stmt.close();
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

            con.close();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}