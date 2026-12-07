package in.ac.mitmeerut.controller;

import java.sql.SQLException;
import java.util.ArrayList;

import in.ac.mitmeerut.entity.Notice;
import in.ac.mitmeerut.entity.NoticeGroup;
import in.ac.mitmeerut.exception.InvalidNoticeGroupException;
import in.ac.mitmeerut.service.NoticeTargetGroupService;

public class NoticeTargetGroupController {
	
	NoticeTargetGroupService service = new NoticeTargetGroupService();
	
	public String handleAssignNoticeToTargetRequest(int noticeId,int groupId)throws SQLException, InvalidNoticeGroupException{
		
		int result = service.assignNoticeToTargetGroup(noticeId,groupId);
		
		if(result>0) {
			return "Notice assigned to Target Group successfully.";
		}else {
			return "Assignment failed.";
		}
	}
	
	public String handleRemoveNoticeTargetGroupRequest(int noticeId,int groupId)throws SQLException, InvalidNoticeGroupException{
		
		int result = service.removeNoticeFromTargetGroup(noticeId,groupId);
		
		return result + " Notice-target-group records deleted.";
	}
	
	public ArrayList<NoticeGroup> handlegetNoticeTargetGroupsRequest(int noticeId)throws SQLException, InvalidNoticeGroupException{
		
		return service.getTargetGroupOfNotice(noticeId);
	}
	
	public ArrayList<Notice> handleNoticeInTargetGroupRequest(int groupId)throws SQLException, InvalidNoticeGroupException{
		
		return service.getNoticeInTargetGroup(groupId);
		
	}
}
