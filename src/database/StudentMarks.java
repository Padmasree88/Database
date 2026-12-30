package database;

import java.sql.Connection;

import java.sql.PreparedStatement;

import java.sql.SQLException;

 import java.util.Scanner;
 public class StudentMarks {


public static void main(String[] args) {

Scanner sc = new Scanner(System.in);

System.out.print("Enter Student Name: ");

String name = sc.nextLine();
sc.nextLine();

System.out.print("Enter Roll Number: ");

int roll_number = sc.nextInt(); 

System.out.print("Enter Marks: ");
double marks=sc.nextDouble();


String sql = "INSERT INTO students "
        + "(name,roll_number,marks) "
        + "VALUES (?, ?, ?)";

try (Connection con = DBConnection.getConnection();
  PreparedStatement ps = con.prepareStatement(sql)) {

 ps.setString(1, name);
 ps.setInt(2, roll_number);
 ps.setDouble(3, marks);
 

 int result = ps.executeUpdate();

 if (result > 0) {
     System.out.println("Student Inserted Successfully!");
 }

} catch (SQLException e) {

 e.printStackTrace();

}

sc.close();
}
}

 
 
