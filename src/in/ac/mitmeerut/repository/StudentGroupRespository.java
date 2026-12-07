package in.ac.mitmeerut.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import in.ac.mitmeerut.entity.NoticeGroup;
import in.ac.mitmeerut.entity.Student;
import in.ac.mitmeerut.util.DBConnection;

public class StudentGroupRespository {
	
	public int assignStudentToGroup(int id,int groupId)throws SQLException{
		int resultRows=0;
		try(Connection con = DBConnection.getConnection();
				PreparedStatement pStmt = con.prepareStatement("INSERT INTO student_group VALUES(?, ?)")){
			pStmt.setInt(1,id);
			pStmt.setInt(2, groupId);
			
			resultRows = pStmt.executeUpdate();
			
		}
		return resultRows;
	}
	
	public int removeStudentFromGroup(int id,int groupId) throws SQLException {
		int resultRows = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pStmt =
                     con.prepareStatement(
                             "DELETE FROM student_group WHERE student_id=? AND group_id=?")) {

            pStmt.setInt(1, id);
            pStmt.setInt(2, groupId);

            resultRows = pStmt.executeUpdate();
        }

        return resultRows;

	}
	
	public ArrayList<NoticeGroup> getGroupsOfStudent(int id) throws SQLException {

	    ArrayList<NoticeGroup> groups = new ArrayList<>();

	    String query =
	    		"SELECT ng.group_id, ng.group_name " +
	    		"FROM notice_group ng, student_group sg " +
	    		"WHERE ng.group_id = sg.group_id AND sg.student_id = ?";

	    try(Connection con = DBConnection.getConnection();
	        PreparedStatement pStmt = con.prepareStatement(query)) {

	        pStmt.setInt(1, id);

	        ResultSet rs = pStmt.executeQuery();

	        while(rs.next()) {

	            NoticeGroup group = new NoticeGroup(
	                rs.getInt("group_id"),
	                rs.getString("group_name")
	            );

	            groups.add(group);
	        }
	    }

	    return groups;
	}
	
	public ArrayList<Student> getStudentsInNoticeGroup(int groupId) throws SQLException {

        ArrayList<Student> students = new ArrayList<>();

        String query =
        		"SELECT s.id,s.name,s.department,s.year " +
        		"FROM student s, student_group sg " +
        		"WHERE s.id = sg.student_id AND sg.group_id = ?";;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pStmt = con.prepareStatement(query)) {

            pStmt.setInt(1, groupId);

            ResultSet rs = pStmt.executeQuery();

            while (rs.next()) {

                Student student = new Student();

                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setDepartment(rs.getString("department"));
                student.setYear(rs.getInt("year"));

                students.add(student);
            }
        }

        return students;
    }
}
