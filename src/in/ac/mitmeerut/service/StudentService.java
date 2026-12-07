package in.ac.mitmeerut.service;

import java.sql.SQLException;
import java.util.ArrayList;

import in.ac.mitmeerut.entity.Student;
import in.ac.mitmeerut.exception.InvalidStudentException;
import in.ac.mitmeerut.repository.StudentRepository;

public class StudentService {
	StudentRepository repository = new StudentRepository();
	
	public int saveStudent(Student student)throws SQLException,InvalidStudentException{
		if(student.getId() == 0) {
			throw new InvalidStudentException("Roll no must be provided and it should not be zero");
		}else if(student.getYear()<1 || student.getYear()>4) {
			throw new InvalidStudentException("Year must be between 1 to 4");
		}else if (student.getName().length() == 0 || student.getName() == null) {
			throw new InvalidStudentException("Name cannot be empty or null");
		}else if(student.getDepartment().length() ==0 && student.getDepartment() == null) {
			throw new InvalidStudentException("Department cannot be null or empty");
		}
		else {
			return repository.insertStudent(student);
		}
		
	}

	public int modifyStudent(Student student)throws SQLException,InvalidStudentException {
		// TODO Auto-generated method stub
		if(student.getId() == 0) {
			throw new InvalidStudentException("Roll no must be provided and it should not be zero");
		}else if(student.getYear()<1 || student.getYear()>4) {
			throw new InvalidStudentException("Year must be between 1 to 4");
		}else if (student.getName().length() == 0 || student.getName() == null) {
			throw new InvalidStudentException("Name cannot be empty or null");
		}else if(student.getDepartment().length() ==0 && student.getDepartment() == null) {
			throw new InvalidStudentException("Department cannot be null or empty");
		}
		else {
			return repository.updateStudent(student);
		}
	}

	public int removeStudent(int rollNo)throws SQLException,InvalidStudentException{
		// TODO Auto-generated method stub
		if(rollNo <= 0) {
			throw new InvalidStudentException("Roll no must be greater than zero");
		}else {
			return repository.deleteStudent(rollNo);
		}
	}

	public Student getStudent(int rollNo)throws SQLException,InvalidStudentException {
		if(rollNo <= 0) {
			throw new InvalidStudentException("Roll no must be greater than zero");
		}else {	
			return repository.selectStudent(rollNo);
		}
	}

	public ArrayList<Student> getAllStudent() throws SQLException,InvalidStudentException {
		if(repository.selectAllStudent().isEmpty()) {
			throw new InvalidStudentException("No students found.");
		}else {	
			return repository.selectAllStudent();
		}
	}
}
