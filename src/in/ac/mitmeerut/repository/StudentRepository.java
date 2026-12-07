package in.ac.mitmeerut.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import in.ac.mitmeerut.entity.Student;
import in.ac.mitmeerut.util.DBConnection;

public class StudentRepository {
	//private int id;
	//private String name;
	//private String department;
	//private int year;
	
	
	public StudentRepository() {
		
	}
	
	public int insertStudent(Student student) throws SQLException {
		int rowsInserted = 0;
		try(Connection con = DBConnection.getConnection();
		PreparedStatement pStmt = con.prepareStatement("insert into student values(?,?,?,?)")){
		
			pStmt.setInt(1,student.getId());
			pStmt.setString(2, student.getName());
			pStmt.setString(3, student.getDepartment());
			pStmt.setInt(4, student.getYear());
		
			rowsInserted = pStmt.executeUpdate();
		}
		return rowsInserted;
	}
	
	public int updateStudent(Student student)throws SQLException{
		int rowUpdated = 0;
		try(Connection con = DBConnection.getConnection();
		PreparedStatement pStmt = con.prepareStatement("update student set name=?,department=?,year=? where id=?")){
		
			pStmt.setString(1,student.getName());
			pStmt.setString(2, student.getDepartment());
			pStmt.setInt(3, student.getYear());
			pStmt.setInt(4, student.getId());
		
			rowUpdated = pStmt.executeUpdate();
		}
		return rowUpdated;
	}
	
	public int deleteStudent(int rollNo)throws SQLException{
		int rowsDeleted;
		try(Connection con =  DBConnection.getConnection();
		PreparedStatement pStmt = con.prepareStatement("delete from student where id=?");){
		
			pStmt.setInt(1, rollNo);
		
			rowsDeleted = pStmt.executeUpdate();
		
		}
		return rowsDeleted;
	}
	
	public Student selectStudent(int id)throws SQLException{
		Student student;
		try(Connection con =  DBConnection.getConnection();
		PreparedStatement pStmt = con.prepareStatement("select * from student where id=?");){
		
			pStmt.setInt(1, id);
		
			ResultSet rs = pStmt.executeQuery();
		
			student = new Student();
			student.setId(rs.getInt("id"));
			student.setName(rs.getString("name"));
			student.setDepartment(rs.getString("department"));
			student.setYear(rs.getInt("year"));
		
			rs.close();
		}
		return student;
	}
	
	public ArrayList<Student> selectAllStudent()throws SQLException{
		ArrayList<Student> arr = new ArrayList<>();
		
		try(Connection con =  DBConnection.getConnection();
		PreparedStatement pStmt = con.prepareStatement("Select * from student");){
		
			ResultSet rs = pStmt.executeQuery();
		
			while(rs.next()) {
				Student obj = new Student(rs.getInt("id"),rs.getString("name"),rs.getString("department"),rs.getInt("year"));
				arr.add(obj);
			}
		
			rs.close();
		}
		return arr;
	}
	
	

}
