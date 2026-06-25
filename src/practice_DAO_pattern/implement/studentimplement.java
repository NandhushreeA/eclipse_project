package practice_DAO_pattern.implement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import practice_DAO_interface.student;
import practice_DAO_pattern.StudentManagement;
import utility.connector;

public class studentimplement implements student{
	 private Connection con;
	 
	  public studentimplement() {
		  this.con = connector.connector_method ();
	  }
	
	@Override
	public void studentdata(StudentManagement s) {
		String query = "Insert into student (name ,standard,email)values(?,?,?)";
		try {
			PreparedStatement ps = con.prepareStatement(query);
		ps.setString(1,s.getName());
		ps.setInt(2, s.getStandard());
		ps.setString(3,s.getEmail());
			 int i = ps.executeUpdate();
			if(i != 0) {
				System.out.println("data is added" +i);
			}
			else {
				System.out.println("data addition is failed");
			}
			 
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public List<student> display() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public student updatedata() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deletestudent() {
		// TODO Auto-generated method stub
		
	}

}
