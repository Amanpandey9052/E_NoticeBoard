package in.ac.mitmeerut.controller;

import java.sql.SQLException;
import java.util.ArrayList;

import in.ac.mitmeerut.entity.Student;
import in.ac.mitmeerut.exception.InvalidStudentException;
import in.ac.mitmeerut.service.StudentService;

public class StudentController {
	StudentService service = new StudentService();
	
	public String handleStudentInsertRequest(int rollNo,String name,String departement,int year) throws SQLException, InvalidStudentException {
		Student student = new Student(rollNo,name,departement,year);
		int result = service.saveStudent(student);
		if(result>0) {
			return "Insertion Successful";
		}else {
			return "Insertion failed";
		}
	}

	public String handleUpdateStudentRequest(int rollNo, String name, String department, int year)throws SQLException,InvalidStudentException {
		// TODO Auto-generated method stub
		Student student = new Student(rollNo,name,department,year);
		int result = service.modifyStudent(student);
		
		return result+" student records updated.";
	}

	public String handleDeleteStudentRequest(int rollNo)throws SQLException,InvalidStudentException {
		// TODO Auto-generated method stub
		int result = service.removeStudent(rollNo);
		
		return result+" student records deleted.";
	}

	public Student handleSelectStudentRequest(int rollNo)throws SQLException,InvalidStudentException {
		// TODO Auto-generated method stub
		return service.getStudent(rollNo);
	}

	public ArrayList<Student> handleAllSelectStudentRequest() throws SQLException,InvalidStudentException{
		// TODO Auto-generated method stub
		return service.getAllStudent();
	}

	
}
