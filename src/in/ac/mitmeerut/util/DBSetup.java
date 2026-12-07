package in.ac.mitmeerut.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DBSetup {
	final String CREATE_STUDENT_QUERY = """
			CREATE TABLE IF NOT EXISTS student(id integer primary key,name text not null,department text not null,year integer not null);
			""" ;
	final String CREATE_ADMIN_QUERY = """
			CREATE TABLE IF NOT EXISTS admin(id integer primary key,name text not null);
			""";
	final String CREATE_NOTICE_GROUP_QUERY = """
			CREATE TABLE IF NOT EXISTS notice_group(group_id integer primary key,group_name text not null);
			""";
	final String CREATE_STUDENT_GROUP_QUERY = """
			CREATE TABLE IF NOT EXISTS student_group(student_id integer,group_id integer,primary key(student_id,group_id),foreign key(student_id)references student(id));
			""";
	final String CREATE_NOTICE_QUERY = """
			CREATE TABLE IF NOT EXISTS notice(notice_id integer primary key,title text not null,description text not null,category text not null,created_at text not null);
			""";
	final String CREATE_NOTICE_TARGET_GROUP_QUERY = """
			CREATE TABLE IF NOT EXISTS notice_target_group(notice_id integer,group_id integer,primary key(notice_id,group_id),foreign key(notice_id) references notice(notice_id),foreign key(group_id) references notice_group(group_id));
			""";
	
	public void createTables() throws SQLException {
		Connection con = DBConnection.getConnection();
		
		PreparedStatement pStmt = con.prepareStatement(CREATE_STUDENT_QUERY);
		pStmt.executeUpdate();
		
		pStmt = con.prepareStatement(CREATE_ADMIN_QUERY);
		pStmt.executeUpdate();
		
		pStmt = con.prepareStatement(CREATE_NOTICE_GROUP_QUERY);
		pStmt.executeUpdate();
		
		pStmt = con.prepareStatement(CREATE_STUDENT_GROUP_QUERY);
		pStmt.executeUpdate();
		
		pStmt = con.prepareStatement(CREATE_NOTICE_QUERY);
		pStmt.executeUpdate();
		
		pStmt = con.prepareStatement(CREATE_NOTICE_TARGET_GROUP_QUERY);
		pStmt.executeUpdate();
		
		pStmt.close();
		con.close();
	}
}
