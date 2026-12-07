package in.ac.mitmeerut.service;

import java.sql.SQLException;
import java.util.ArrayList;

import in.ac.mitmeerut.entity.Admin;
import in.ac.mitmeerut.exception.InvalidAdminException;
import in.ac.mitmeerut.repository.AdminRepository;

public class AdminService {
	AdminRepository repository = new AdminRepository();
	
	public int saveAdmin(Admin admin) throws SQLException, InvalidAdminException {
		
		if(admin.getName().length()==0 || admin.getName()==null || admin.getId()<=0)
			throw new InvalidAdminException("Name or id cannot be empty or null or less than 0.");
		else
			return repository.insertAdmin(admin);
	}

	public int modifyAdmin(Admin admin) throws SQLException, InvalidAdminException {
		
		if(admin.getName().length()==0 || admin.getName()==null || admin.getId()<=0)
			throw new InvalidAdminException("Name or id cannot be empty or null or less than 0.");
		else
			return repository.updateAdmin(admin);	
	}
	
	public int removeAdmin(int id) throws SQLException, InvalidAdminException {
		if(id<=0)
			throw new InvalidAdminException("Id cannot be less than or equal to zero.");
		else
			return repository.deleteAdmin(id);	
	}
	
	public Admin getAdmin(int id) throws SQLException, InvalidAdminException {
		if(id<=0)
			throw new InvalidAdminException("Id cannot be less than or equal to zero.");
		else
			return repository.selectAdmin(id);	
	}
	
	public ArrayList<Admin> getAllAdmins() throws SQLException, InvalidAdminException {
		if(repository.selectAllAdmin().isEmpty())
			throw new InvalidAdminException("No admins found.");
		else
			return repository.selectAllAdmin();
	}
}
