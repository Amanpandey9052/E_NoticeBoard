package in.ac.mitmeerut.app;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

import in.ac.mitmeerut.controller.AdminController;
import in.ac.mitmeerut.controller.NoticeController;
import in.ac.mitmeerut.controller.NoticeGroupController;
import in.ac.mitmeerut.controller.NoticeTargetGroupController;
import in.ac.mitmeerut.controller.StudentController;
import in.ac.mitmeerut.controller.StudentGroupController;
import in.ac.mitmeerut.entity.Admin;
import in.ac.mitmeerut.entity.Notice;
import in.ac.mitmeerut.entity.NoticeCategory;
import in.ac.mitmeerut.entity.NoticeGroup;
import in.ac.mitmeerut.entity.Student;
import in.ac.mitmeerut.exception.InvalidAdminException;
import in.ac.mitmeerut.exception.InvalidNoticeCategory;
import in.ac.mitmeerut.exception.InvalidNoticeException;
import in.ac.mitmeerut.exception.InvalidNoticeGroupException;
import in.ac.mitmeerut.exception.InvalidStudentException;
import in.ac.mitmeerut.util.DBSetup;

public class NoticeBoardApp {

	static StudentController controller = new StudentController();
	static AdminController adminController = new AdminController();
	static NoticeGroupController noticeGroupController = new NoticeGroupController();
	static StudentGroupController studentGroupController =
	        new StudentGroupController();
	static NoticeTargetGroupController noticeTargetGroupController = new NoticeTargetGroupController();
	static NoticeController noticeController = new NoticeController();
	static Scanner sc = new Scanner(System.in);

	public static void createDB() {
		DBSetup obj = new DBSetup();

		try {
			obj.createTables();
			System.out.println("Tables created successfully.");
		} catch (SQLException e) {
			System.out.println("Table creation failed.");
			System.out.println(e);
		}
	}

	public static void runStudentModule() {
		boolean toContinue = false;

		do {

			System.out.println("1. Student Insertion");
			System.out.println("2. Student Updation");
			System.out.println("3. Student Deletion");
			System.out.println("4. Student Selection");
			System.out.println("5. Student Selection -- All");

			System.out.print("Enter your choice: ");
			int choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
				case 1:
					System.out.print("Enter the roll no: ");
					int rollNo = Integer.parseInt(sc.nextLine());
					System.out.print("Enter the name: ");
					String name = sc.nextLine();
					System.out.print("Enter the department: ");
					String department = sc.nextLine();
					System.out.print("Enter the year: ");
					int year = Integer.parseInt(sc.nextLine());
	
					try {
						String result = controller.handleStudentInsertRequest(rollNo, name, department, year);
						System.out.println(result);
	
					} catch (InvalidStudentException ise) {
						// TODO Auto-generated catch block
						System.out.println(ise.getMessage());
					} catch (SQLException se) {
						System.out.println(se.getMessage());
					}
	
					break;
				case 2:
					System.out.print("Enter the roll no: ");
					rollNo = Integer.parseInt(sc.nextLine());
					System.out.print("Enter the name: ");
					name = sc.nextLine();
					System.out.print("Enter the department: ");
					department = sc.nextLine();
					System.out.print("Enter the year: ");
					year = Integer.parseInt(sc.nextLine());
	
					try {
						String result = controller.handleUpdateStudentRequest(rollNo, name, department, year);
						System.out.println(result);
	
					} catch (InvalidStudentException ise) {
						// TODO Auto-generated catch block
						System.out.println(ise.getMessage());
					} catch (SQLException se) {
						System.out.println(se.getMessage());
					}
	
					break;
				case 3:
					System.out.print("Enter the roll no: ");
					rollNo = Integer.parseInt(sc.nextLine());
	
					try {
						String result = controller.handleDeleteStudentRequest(rollNo);
						System.out.println(result);
					} catch (InvalidStudentException ise) {
						// TODO Auto-generated catch block
						System.out.println(ise.getMessage());
					} catch (SQLException se) {
						System.out.println(se.getMessage());
					}
	
					break;
				case 4:
					System.out.print("Enter the roll no: ");
					rollNo = Integer.parseInt(sc.nextLine());
	
					try {
						Student result = controller.handleSelectStudentRequest(rollNo);
						System.out.println(result);
					} catch (InvalidStudentException ise) {
						// TODO Auto-generated catch block
						System.out.println(ise.getMessage());
					} catch (SQLException se) {
						System.out.println(se.getMessage());
					}
					break;
				case 5:
					try {
						ArrayList<Student> result = controller.handleAllSelectStudentRequest();
						System.out.println("Student records in the db: ");
						for (Student student : result)
							System.out.println(student);
					} catch (InvalidStudentException ise) {
						System.out.println(ise.getMessage());
					} catch (SQLException se) {
						System.out.println(se.getMessage());
					}
					break;
	
				default:
					System.out.println("Invalid Choice.");
			}

			System.out.print("Do you want to continue (y/n): ");
			toContinue = (sc.nextLine().charAt(0) == 'y' ? true : false);
		} while (toContinue);

		System.out.println("STUDENT MODULE TERMINATES HERE.");

	}
	
	public static void runAdminModule() {
		boolean toContinue = false;

		do {

			System.out.println("1. Admin Insertion");
			System.out.println("2. Admin Updation");
			System.out.println("3. Admin Deletion");
			System.out.println("4. Admin Selection");
			System.out.println("5. Admin Selection -- All");

			System.out.print("Enter your choice: ");
			int choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
				case 1:
					System.out.print("Enter the admin id: ");
					int id = Integer.parseInt(sc.nextLine());
					System.out.print("Enter the admin name: ");
					String name = sc.nextLine();
	
					try {
						String result = adminController.handleInsertAdminRequest(id, name);
						System.out.println(result);
	
					} catch (InvalidAdminException ise) {
						// TODO Auto-generated catch block
						System.out.println(ise.getMessage());
					} catch (SQLException se) {
						System.out.println(se.getMessage());
					}
	
					break;
				case 2:
					System.out.print("Enter the admin id: ");
					id = Integer.parseInt(sc.nextLine());
					System.out.print("Enter the admin name: ");
					name = sc.nextLine();
	
					try {
						String result = adminController.handleUpdateAdminRequest(id, name);
						System.out.println(result);
	
					} catch (InvalidAdminException ise) {
						// TODO Auto-generated catch block
						System.out.println(ise.getMessage());
					} catch (SQLException se) {
						System.out.println(se.getMessage());
					}
	
					break;
				case 3:
					System.out.print("Enter the group id: ");
					id = Integer.parseInt(sc.nextLine());
	
					try {
						String result = adminController.handleDeleteAdminRequest(id);
						System.out.println(result);
					} catch (InvalidAdminException ise) {
						// TODO Auto-generated catch block
						System.out.println(ise.getMessage());
					} catch (SQLException se) {
						System.out.println(se.getMessage());
					}
	
					break;
				case 4:
					System.out.print("Enter the id: ");
					id = Integer.parseInt(sc.nextLine());
	
					try {
						Admin result = adminController.handleSelectAdminRequest(id);
						System.out.println(result);
					} catch (InvalidAdminException ise) {
						// TODO Auto-generated catch block
						System.out.println(ise.getMessage());
					} catch (SQLException se) {
						System.out.println(se.getMessage());
					}
					break;
				case 5:
					try {
						ArrayList<Admin> result = adminController.handleSelectAllAdminsRequest();
						System.out.println("Admin records in the db: ");
						for (Admin admin : result)
							System.out.println(admin);
					} catch (InvalidAdminException ise) {
						System.out.println(ise.getMessage());
					} catch (SQLException se) {
						System.out.println(se.getMessage());
					}
					break;
	
				default:
					System.out.println("Invalid Choice.");
			}

			System.out.print("Do you want to continue (y/n): ");
			toContinue = (sc.nextLine().charAt(0) == 'y' ? true : false);
		} while (toContinue);

		System.out.println("ADMIN MODULE TERMINATES HERE.");

	}
	
	public static void runNoticeGroupModule() {
		boolean toContinue = false;

		do {

			System.out.println("1. NoticeGroup Insertion");
			System.out.println("2. NoticeGroup Updation");
			System.out.println("3. NoticeGroup Deletion");
			System.out.println("4. NoticeGroup Selection");
			System.out.println("5. NoticeGroup Selection -- All");

			System.out.print("Enter your choice: ");
			int choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
				case 1:
					System.out.print("Enter the group id: ");
					int id = Integer.parseInt(sc.nextLine());
					System.out.print("Enter the group name: ");
					String name = sc.nextLine();
	
					try {
						String result = noticeGroupController.handleInsertNoticeGroupRequest(id, name);
						System.out.println(result);
	
					} catch (InvalidNoticeGroupException ise) {
						// TODO Auto-generated catch block
						System.out.println(ise.getMessage());
					} catch (SQLException se) {
						System.out.println(se.getMessage());
					}
	
					break;
				case 2:
					System.out.print("Enter the group id: ");
					id = Integer.parseInt(sc.nextLine());
					System.out.print("Enter the group name: ");
					name = sc.nextLine();
	
					try {
						String result = noticeGroupController.handleUpdateNoticeGroupRequest(id, name);
						System.out.println(result);
	
					} catch (InvalidNoticeGroupException ise) {
						// TODO Auto-generated catch block
						System.out.println(ise.getMessage());
					} catch (SQLException se) {
						System.out.println(se.getMessage());
					}
	
					break;
				case 3:
					System.out.print("Enter the group id: ");
					id = Integer.parseInt(sc.nextLine());
	
					try {
						String result = noticeGroupController.handleDeleteNoticeGroupRequest(id);
						System.out.println(result);
					} catch (InvalidNoticeGroupException ise) {
						// TODO Auto-generated catch block
						System.out.println(ise.getMessage());
					} catch (SQLException se) {
						System.out.println(se.getMessage());
					}
	
					break;
				case 4:
					System.out.print("Enter the group id: ");
					id = Integer.parseInt(sc.nextLine());
	
					try {
						NoticeGroup result = noticeGroupController.handleSelectNoticeGroupRequest(id);
						System.out.println(result);
					} catch (InvalidNoticeGroupException ise) {
						// TODO Auto-generated catch block
						System.out.println(ise.getMessage());
					} catch (SQLException se) {
						System.out.println(se.getMessage());
					}
					break;
				case 5:
					try {
						ArrayList<NoticeGroup> result = noticeGroupController.handleSelectAllNoticeGroupsRequest();
						System.out.println("NoticeGroup records in the db: ");
						for (NoticeGroup noticeGroup : result)
							System.out.println(noticeGroup);
					} catch (InvalidNoticeGroupException ise) {
						System.out.println(ise.getMessage());
					} catch (SQLException se) {
						System.out.println(se.getMessage());
					}
					break;
	
				default:
					System.out.println("Invalid Choice.");
			}

			System.out.print("Do you want to continue (y/n): ");
			toContinue = (sc.nextLine().charAt(0) == 'y' ? true : false);
		} while (toContinue);

		System.out.println("NOTICE GROUP MODULE TERMINATES HERE.");

	}
	
	public static void runNoticeModule() throws InvalidNoticeCategory {
		boolean toContinue = false;

		do {

			System.out.println("1. Notice Insertion");
			System.out.println("2. Notice Updation");
			System.out.println("3. Notice Deletion");
			System.out.println("4. Notice Selection");
			System.out.println("5. Notice Selection -- All");

			System.out.print("Enter your choice: ");
			int choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
				case 1:
					System.out.print("Enter the notice id: ");
					int id = Integer.parseInt(sc.nextLine());
					System.out.print("Enter the notice title: ");
					String title = sc.nextLine();
					System.out.print("Enter the description: ");
					String description = sc.nextLine();
					System.out.print("Enter the notice category: ");
					NoticeCategory category = NoticeCategory.valueOf(sc.nextLine().toUpperCase());
					LocalDateTime createAt = LocalDateTime.now();
					try {
						String result = noticeController.handleInsertNoticeRequest(id, title,description,category,createAt);
						System.out.println(result);
	
					} catch (InvalidNoticeException ise) {
						// TODO Auto-generated catch block
						System.out.println(ise.getMessage());
					} catch (SQLException se) {
						System.out.println(se.getMessage());
					}
	
					break;
				case 2:
					System.out.print("Enter the notice id: ");
					id = Integer.parseInt(sc.nextLine());
					System.out.print("Enter the notice title: ");
					title = sc.nextLine();
					System.out.println("Enter the description: ");
					description = sc.nextLine();
					System.out.println("Enter the notice category: ");
					category = NoticeCategory.valueOf(sc.nextLine().toUpperCase());
					createAt = LocalDateTime.now();
	
					try {
						String result = noticeController.hanndleUpdateNoticeRequest(id, title,description,category,createAt);
						System.out.println(result);
	
					} catch (InvalidNoticeException ise) {
						// TODO Auto-generated catch block
						System.out.println(ise.getMessage());
					} catch (SQLException se) {
						System.out.println(se.getMessage());
					}
	
					break;
				case 3:
					System.out.print("Enter the notice id: ");
					id = Integer.parseInt(sc.nextLine());
	
					try {
						String result = noticeController.handleDeleteNoticeRequest(id);
						System.out.println(result);
					} catch (InvalidNoticeException ise) {
						// TODO Auto-generated catch block
						System.out.println(ise.getMessage());
					} catch (SQLException se) {
						System.out.println(se.getMessage());
					}
	
					break;
				case 4:
					System.out.print("Enter the id: ");
					id = Integer.parseInt(sc.nextLine());
	
					try {
						Notice result = noticeController.handleSelectNoticeRequest(id);
						System.out.println(result);
					} catch (InvalidNoticeException ise) {
						// TODO Auto-generated catch block
						System.out.println(ise.getMessage());
					} catch (SQLException se) {
						System.out.println(se.getMessage());
					}
					break;
				case 5:
					try {
						ArrayList<Notice> result = noticeController.handleSelectAllNoticesRequest();
						System.out.println("Notice records in the db: ");
						for (Notice notice : result)
							System.out.println(notice);
					} catch (InvalidNoticeException ise) {
						System.out.println(ise.getMessage());
					} catch (SQLException se) {
						System.out.println(se.getMessage());
					}
					break;
	
				default:
					System.out.println("Invalid Choice.");
			}

			System.out.print("Do you want to continue (y/n): ");
			toContinue = (sc.nextLine().charAt(0) == 'y' ? true : false);
		} while (toContinue);

		System.out.println("ADMIN MODULE TERMINATES HERE.");

	}
	
	
	public static void runStudentGroupModule() {

	    boolean toContinue = false;

	    do {

	        System.out.println("1. Assign Student To Group");
	        System.out.println("2. Remove Student From Group");
	        System.out.println("3. Show Groups Of Students");
	        System.out.println("4. Show Students In Group");

	        System.out.print("Enter your choice: ");
	        int choice = Integer.parseInt(sc.nextLine());

	        try {

	            switch(choice) {

	            case 1:

	                System.out.print("Enter Student Id: ");
	                int studentId =
	                        Integer.parseInt(sc.nextLine());

	                System.out.print("Enter Group Id: ");
	                int groupId =
	                        Integer.parseInt(sc.nextLine());

	                try {

	                    String result =
	                            studentGroupController
	                            .handleAssignStudentToGroupRequest(
	                                    studentId,
	                                    groupId);

	                    System.out.println(result);

	                } catch (SQLException e) {

	                    System.out.println(
	                            "Error occurred while assigning student to group: "
	                            + e.getMessage()
	                    );
	                }

	                break;

	            case 2:

	                System.out.print("Enter Student Id: ");
	                studentId =
	                        Integer.parseInt(sc.nextLine());

	                System.out.print("Enter Group Id: ");
	                groupId =
	                        Integer.parseInt(sc.nextLine());

	                String result =
	                        studentGroupController
	                        .handleRemoveStudentFromGroupRequest(
	                                studentId,
	                                groupId);

	                System.out.println(result);

	                break;

	            case 3:

	                System.out.print("Enter Student Id: ");
	                studentId =
	                        Integer.parseInt(sc.nextLine());

	                ArrayList<NoticeGroup> groups =
	                        studentGroupController
	                        .handleGroupsOfStudentRequest(
	                                studentId);

	                for(NoticeGroup group : groups)
	                    System.out.println(group);

	                break;

	            case 4:

	                System.out.print("Enter Group Id: ");
	                groupId =
	                        Integer.parseInt(sc.nextLine());

	                ArrayList<Student> students =
	                        studentGroupController
	                        .handleStudentsInGroupRequest(
	                                groupId);

	                for(Student student : students)
	                    System.out.println(student);

	                break;

	            default:
	                System.out.println("Invalid Choice.");
	            }

	        }
	        catch(SQLException e) {
	            System.out.println(e.getMessage());
	        }

	        System.out.print(
	                "Do you want to continue(y/n): ");

	        toContinue =
	                sc.nextLine().charAt(0) == 'y';

	    } while(toContinue);

	    System.out.println(
	            "STUDENT GROUP MODULE TERMINATES HERE.");
	}
	
	public static void runNoticeTargetGroupModule() throws InvalidNoticeGroupException {

	    boolean toContinue = false;

	    do {

	        System.out.println("1. Assign Notice To Target");
	        System.out.println("2. Remove Notice From Target");
	        System.out.println("3. Show Groups Of Notice Targets");
	        System.out.println("4. Show Notice Targets In Group");

	        System.out.print("Enter your choice: ");
	        int choice = Integer.parseInt(sc.nextLine());

	        try {

	            switch(choice) {

	            case 1:

	                System.out.print("Enter Notice Id: ");
	                int noticeId =
	                        Integer.parseInt(sc.nextLine());

	                System.out.print("Enter Group Id: ");
	                int groupId =
	                        Integer.parseInt(sc.nextLine());

	                String result =
	                        noticeTargetGroupController
	                        .handleAssignNoticeToTargetRequest(
	                                noticeId,
	                                groupId);

	                System.out.println(result);

	                break;

	            case 2:

	                System.out.print("Enter Notice Id: ");
	                noticeId =
	                        Integer.parseInt(sc.nextLine());

	                System.out.print("Enter Group Id: ");
	                groupId =
	                        Integer.parseInt(sc.nextLine());

	                result =
	                		noticeTargetGroupController
	                        .handleRemoveNoticeTargetGroupRequest(
	                                noticeId,
	                                groupId);

	                System.out.println(result);

	                break;

	            case 3:

	                System.out.print("Enter Notice Id: ");
	                noticeId =
	                        Integer.parseInt(sc.nextLine());

	                ArrayList<NoticeGroup> noticeIds =
	                		noticeTargetGroupController
	                        .handlegetNoticeTargetGroupsRequest(
	                                noticeId);

	                for(NoticeGroup noticeId1 : noticeIds)
	                    System.out.println(noticeId1);

	                break;

	            case 4:

	                System.out.print("Enter Group Id: ");
	                groupId =
	                        Integer.parseInt(sc.nextLine());

	                ArrayList<Notice> notices =
	                		noticeTargetGroupController
	                        .handleNoticeInTargetGroupRequest(
	                                groupId);

	                for(Notice notice : notices)
	                    System.out.println(notice);

	                break;

	            default:
	                System.out.println("Invalid Choice.");
	            }

	        }
	        catch(SQLException e) {
	            System.out.println(e.getMessage());
	        }

	        System.out.print(
	                "Do you want to continue(y/n): ");

	        toContinue =
	                sc.nextLine().charAt(0) == 'y';

	    } while(toContinue);

	    System.out.println(
	            "STUDENT GROUP MODULE TERMINATES HERE.");
	}


	public static void main(String[] args) throws InvalidNoticeGroupException, InvalidNoticeCategory {

		// createDB();

		boolean modulesToContinue = false;

		do {

			System.out.println(" ---- APPLICATION MODULES ----");
			System.out.println("1. STUDENT");
			System.out.println("2. ADMIN");
			System.out.println("3. NOTICE GROUP");
			System.out.println("4. NOTICE");
			System.out.println("5. STUDENT GROUP MAPPING");
			System.out.println("6. NOTICE TARGET GROUP MAPPING");

			System.out.print("Which module do you want to use: ");
			int choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
				case 1:
					runStudentModule();
					break;
				case 2:
					runAdminModule();
					break;
				case 3:
					runNoticeGroupModule();
					break;
				case 4:
					runNoticeModule();
					break;
				case 5:
				    runStudentGroupModule();
				    break;
				case 6:
					runNoticeTargetGroupModule();
					break;
				default:
					System.out.println("Invalid Choice.");
			}

			System.out.print("Do you still want to access modules of this application (y/n): ");
			modulesToContinue = (sc.nextLine().charAt(0) == 'y' ? true : false);

		} while (modulesToContinue);

		System.out.println("APPLICATION TERMINATES HERE.");
		sc.close();

	}

}
