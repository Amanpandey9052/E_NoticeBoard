package in.ac.mitmeerut.controller;

import java.sql.SQLException;
import java.util.ArrayList;

import in.ac.mitmeerut.entity.NoticeGroup;
import in.ac.mitmeerut.exception.InvalidNoticeGroupException;
import in.ac.mitmeerut.service.NoticeGroupService;

public class NoticeGroupController {
	NoticeGroupService service = new NoticeGroupService();
	
	public String handleInsertNoticeGroupRequest(int id,String name) throws SQLException, InvalidNoticeGroupException {
		NoticeGroup noticeGroup = new NoticeGroup(id,name);
		int result = service.saveNoticeGroup(noticeGroup);
		if(result>0)
			return "Insertion Successful.";
		else
			return "Insertion Failed.";
	}

	public String handleUpdateNoticeGroupRequest(int id, String name) throws SQLException, InvalidNoticeGroupException {
		NoticeGroup noticeGroup = new NoticeGroup(id,name);
		int result = service.modifyNoticeGroup(noticeGroup);
		
		return result+" notice group records updated.";
		
	}
	
	public String handleDeleteNoticeGroupRequest(int id) throws SQLException, InvalidNoticeGroupException {
		
		int result = service.removeNoticeGroup(id);
		
		return result+" notice group records deleted.";
		
	}
	
	public NoticeGroup handleSelectNoticeGroupRequest(int id) throws SQLException, InvalidNoticeGroupException {
		
		return service.getNoticeGroup(id);
		
	}
	
	public ArrayList<NoticeGroup> handleSelectAllNoticeGroupsRequest() throws SQLException, InvalidNoticeGroupException {
		
		return service.getAllNoticeGroups();
		
	}
}
