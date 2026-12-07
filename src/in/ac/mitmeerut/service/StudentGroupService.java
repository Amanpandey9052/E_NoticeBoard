package in.ac.mitmeerut.service;

import java.sql.SQLException;
import java.util.ArrayList;

import in.ac.mitmeerut.entity.NoticeGroup;
import in.ac.mitmeerut.entity.Student;
import in.ac.mitmeerut.repository.StudentGroupRespository;

public class StudentGroupService {

    StudentGroupRespository repository =
            new StudentGroupRespository();

    public int assignStudentToGroupService(int studentId, int groupId)
            throws SQLException, IllegalArgumentException {
    	if(studentId <= 0 || groupId <= 0) {
			throw new IllegalArgumentException("Student ID and Group ID must be greater than zero.");
		}
        	return repository.assignStudentToGroup(studentId, groupId);
    }

    public int removeStudentFromGroupService(int studentId, int groupId)
            throws SQLException, IllegalArgumentException {
    	if(studentId <= 0 || groupId <= 0) {
    			throw new IllegalArgumentException("Student ID and Group ID must be greater than zero.");
    	}else {
    		return repository.removeStudentFromGroup(studentId, groupId);
    	}	
    }

    public ArrayList<NoticeGroup> getGroupsOfStudentService(int studentId)
            throws SQLException,IllegalArgumentException {
    	if(studentId <= 0) {
    			throw new IllegalArgumentException("Student ID must be greater than zero.");
    	}else {
    		return repository.getGroupsOfStudent(studentId);
    	}
    }

    public ArrayList<Student> getStudentsInNoticeGroupService(int groupId)
            throws SQLException ,IllegalArgumentException {
    	if(groupId <= 0) {
    				throw new IllegalArgumentException("Group ID must be greater than zero.");
    	}else {
    		return repository.getStudentsInNoticeGroup(groupId);
    	}
    }
    
}