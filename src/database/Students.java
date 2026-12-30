package database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class Students {
public static void main(String[] args) {
String sql = "SELECT * FROM students";

try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

while (rs.next()) {

System.out.println("Name: " + rs.getString("name"));
System.out.println("roll number: "+ rs.getString("roll number"));
System.out.println("marks: "+ rs.getInt("marks"));
System.out.println("_______________________");
}
}
catch (SQLException e) {
	e.printStackTrace();
}
}
}
