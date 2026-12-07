package in.ac.mitmeerut.entity;

public class Student {
	private int id;
	private String name;
	private String department;
	private int year;
	
	public Student() {
		
	}
	
	public Student(int id, String name, String department, int year) {
		super();
		this.id = id;
		this.name = name;
		this.department = department;
		this.year = year;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", department=" + department + ", year=" + year + "]";
	}
		
}
