package in.ac.mitmeerut.service;

import java.sql.SQLException;
import java.util.ArrayList;

import in.ac.mitmeerut.entity.Notice;
import in.ac.mitmeerut.entity.NoticeGroup;
import in.ac.mitmeerut.exception.InvalidNoticeGroupException;
import in.ac.mitmeerut.repository.NoticeTargetGroupRepository;

public class NoticeTargetGroupService {
	
	NoticeTargetGroupRepository repository = new NoticeTargetGroupRepository();
	
	public int assignNoticeToTargetGroup(int noticeId,int groupId) throws SQLException,InvalidNoticeGroupException{
		if(noticeId<=0 || groupId<=0)
			throw new InvalidNoticeGroupException("Notice id or group id cannot be less than or equal to zero.");
		else
			return repository.assignNoticeTargetGroup(noticeId, groupId);
	}
	
	public int removeNoticeFromTargetGroup(int noticeId,int groupId)throws SQLException,InvalidNoticeGroupException{
		if(noticeId<=0 || groupId<=0)
			throw new InvalidNoticeGroupException("Notice id or group id cannot be less than or equal to zero.");
		else
			return repository.deleteNoticeTargetGroup(noticeId, groupId);
	}
	
	public ArrayList<NoticeGroup> getTargetGroupOfNotice(int noticeId)throws SQLException,InvalidNoticeGroupException{
		if(noticeId<=0)
			throw new InvalidNoticeGroupException("Notice id cannot be less than or equal to zero.");
		else
			return repository.getNoticeTargetGroups(noticeId);
	}
	
	public ArrayList<Notice> getNoticeInTargetGroup(int groupId)throws SQLException,InvalidNoticeGroupException{
		if(groupId<=0)
			throw new InvalidNoticeGroupException("Group id cannot be less than or equal to zero.");
		else
			return repository. getNoticesInTargetGroup(groupId);
	}

}
