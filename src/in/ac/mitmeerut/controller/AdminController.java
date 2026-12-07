package in.ac.mitmeerut.controller;

import java.sql.SQLException;
import java.util.ArrayList;

import in.ac.mitmeerut.entity.Admin;
import in.ac.mitmeerut.exception.InvalidAdminException;
import in.ac.mitmeerut.service.AdminService;

public class AdminController {
	AdminService service = new AdminService();
	
	public String handleInsertAdminRequest(int id,String name) throws SQLException, InvalidAdminException {
		Admin admin = new Admin(id,name);
		int result = service.saveAdmin(admin);
		if(result>0)
			return "Insertion Successful.";
		else
			return "Insertion Failed.";
	}

	public String handleUpdateAdminRequest(int id, String name) throws SQLException, InvalidAdminException {
		Admin admin = new Admin(id,name);
		int result = service.modifyAdmin(admin);
		
		if(result>0)
			return "Update Successful.";
		else
			return "Update Failed.";
		
	}
	
	public String handleDeleteAdminRequest(int id) throws SQLException, InvalidAdminException {
		
		int result = service.removeAdmin(id);
		
		if(result>0)
			return "Deletion Successful.";
		else
			return "Deletion Failed.";
		
	}
	
	public Admin handleSelectAdminRequest(int id) throws SQLException, InvalidAdminException {
		
		return service.getAdmin(id);
		
	}
	
	public ArrayList<Admin> handleSelectAllAdminsRequest() throws SQLException, InvalidAdminException {
		
		return service.getAllAdmins();
		
	}
}
