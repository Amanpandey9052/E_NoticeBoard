package in.ac.mitmeerut.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import in.ac.mitmeerut.entity.Admin;
import in.ac.mitmeerut.util.DBConnection;

public class AdminRepository {

	//id integer primary key,name text not null
	
//	Connection con;
//	PreparedStatement pStmt;
	
	public AdminRepository() {
		
	}
	
	public int insertAdmin(Admin admin)throws SQLException{
		int rowInserted = 0;
		try(Connection con = DBConnection.getConnection();
		PreparedStatement pStmt = con.prepareStatement("insert into admin values(?,?)")){
		
			pStmt.setInt(1,admin.getId());
			pStmt.setString(2, admin.getName());
		
			rowInserted = pStmt.executeUpdate();
		}
		
		return rowInserted;
	}
	
	public int updateAdmin(Admin admin)throws SQLException{
		int rowsUpdated = 0;
		try(Connection con = DBConnection.getConnection();
		PreparedStatement pStmt = con.prepareStatement("update admin set name=? where id=?")){
		
			pStmt.setString(1,admin.getName());
			pStmt.setInt(2, admin.getId());
		
			rowsUpdated = pStmt.executeUpdate();
		}
		
		return rowsUpdated;
	}
	
	public int deleteAdmin(int id)throws SQLException{
		int rowsDeleted = 0;
		try(Connection con = DBConnection.getConnection();
		PreparedStatement pStmt = con.prepareStatement("delete from admin where id=?")){
		
			pStmt.setInt(1,id);
		
			rowsDeleted = pStmt.executeUpdate();
		}
		
		return rowsDeleted;
	}
	
	public Admin selectAdmin(int id)throws SQLException{
		Admin admin=null;
		try(Connection con = DBConnection.getConnection();
		PreparedStatement pStmt = con.prepareStatement("select * from admin where id=?")){
		
			pStmt.setInt(1, id);
			
			try(ResultSet rs = pStmt.executeQuery()){
				if(rs.next()) {
					admin = new Admin();
					admin.setId(rs.getInt("id"));
					admin.setName(rs.getString("name"));
				}
			}		
		}
		
		return admin;
	}
	
	public ArrayList<Admin> selectAllAdmin()throws SQLException{
		ArrayList<Admin> arr = new ArrayList<>();
		
		try(Connection con = DBConnection.getConnection();
		PreparedStatement pStmt = con.prepareStatement("select * from admin")){
		
			try(ResultSet rs = pStmt.executeQuery()){
				while(rs.next()) {
					Admin admin = new Admin(rs.getInt("id"),rs.getString("name"));
				
					arr.add(admin);
				}
				rs.close();
			}	
		}
		return arr;
	}
	
}
