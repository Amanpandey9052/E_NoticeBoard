package in.ac.mitmeerut.controller;

import java.sql.SQLException;
import java.util.ArrayList;

import in.ac.mitmeerut.entity.NoticeGroup;
import in.ac.mitmeerut.entity.Student;
import in.ac.mitmeerut.service.StudentGroupService;

public class StudentGroupController {

    StudentGroupService service =
            new StudentGroupService();

    public String handleAssignStudentToGroupRequest(
            int studentId,
            int groupId)
            throws SQLException {

        int result =
                service.assignStudentToGroupService(studentId, groupId);

        if(result > 0)
            return "Student assigned successfully.";
        else
            return "Assignment failed.";
    }

    public String handleRemoveStudentFromGroupRequest(
            int studentId,
            int groupId)
            throws SQLException {

        int result =
                service.removeStudentFromGroupService(studentId, groupId);

        return result + " student-group records deleted.";
    }

    public ArrayList<NoticeGroup> handleGroupsOfStudentRequest(
            int studentId)
            throws SQLException {

        return service.getGroupsOfStudentService(studentId);
    }

    public ArrayList<Student> handleStudentsInGroupRequest(
            int groupId)
            throws SQLException {

        return service.getStudentsInNoticeGroupService(groupId);
    }
}