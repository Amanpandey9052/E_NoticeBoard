package in.ac.mitmeerut.service;

import java.sql.SQLException;
import java.util.ArrayList;

import in.ac.mitmeerut.entity.NoticeGroup;
import in.ac.mitmeerut.exception.InvalidNoticeGroupException;
import in.ac.mitmeerut.repository.NoticeGroupRepository;

public class NoticeGroupService {
	NoticeGroupRepository repository = new NoticeGroupRepository();
	
	public int saveNoticeGroup(NoticeGroup noticeGroup) throws SQLException, InvalidNoticeGroupException {
		
		if(noticeGroup.getGroupName().length()==0 || noticeGroup.getGroupName()==null || noticeGroup.getGroupId()<=0)
			throw new InvalidNoticeGroupException("Group name or id cannot be empty or null or less than equal to 0.");
		else
			return repository.insertNoticeGroup(noticeGroup);
	}

	public int modifyNoticeGroup(NoticeGroup noticeGroup) throws SQLException, InvalidNoticeGroupException {
		
		if(noticeGroup.getGroupName().length()==0 || noticeGroup.getGroupName()==null || noticeGroup.getGroupId()<=0)
			throw new InvalidNoticeGroupException("Group name or id cannot be empty or null or less than equal to 0.");
		else
			return repository.updateNoticeGroup(noticeGroup);	
	}
	
	public int removeNoticeGroup(int id) throws SQLException, InvalidNoticeGroupException {
		if(id<=0)
			throw new InvalidNoticeGroupException("Id cannot be less than or equal to zero.");
		else
			return repository.deleteNoticeGroup(id);	
	}
	
	public NoticeGroup getNoticeGroup(int id) throws SQLException, InvalidNoticeGroupException {
		if(id<=0)
			throw new InvalidNoticeGroupException("Id cannot be less than or equal to zero.");
		else
			return repository.selectNoticeGroup(id);	
	}
	
	public ArrayList<NoticeGroup> getAllNoticeGroups() throws SQLException, InvalidNoticeGroupException {
		if(repository.selectAllNoticeGroups().isEmpty())
			throw new InvalidNoticeGroupException("No notice groups found.");
		else
			return repository.selectAllNoticeGroups();	
	}
}
