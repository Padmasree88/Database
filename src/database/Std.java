package database;
import java.sql.Connection;
import java.sql.PreparedStatement;

import java.sql.SQLException;
public class Std {
	public static void main(String[] args) {
		String sql="UPDATE students SET marks = ? WHERE roll_number =  ?";
		try(Connection con = DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
			ps.setdouble(1,"63");
			ps.setInt(2, 123);
			int result=ps.executeUpdate();
			if(result>0) {
				System.out.println("Students Updated Successfully!");
			}else {
				System.out.println("Students Not Found!");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
