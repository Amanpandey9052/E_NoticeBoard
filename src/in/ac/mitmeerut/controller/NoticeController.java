package in.ac.mitmeerut.controller;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;

import in.ac.mitmeerut.entity.Notice;
import in.ac.mitmeerut.entity.NoticeCategory;
import in.ac.mitmeerut.exception.InvalidNoticeCategory;
import in.ac.mitmeerut.exception.InvalidNoticeException;
import in.ac.mitmeerut.service.NoticeService;

public class NoticeController {
	NoticeService service = new NoticeService();
	
	public String handleInsertNoticeRequest(int id, String title, String description, NoticeCategory category,
			LocalDateTime createAt) throws SQLException ,InvalidNoticeException, InvalidNoticeCategory{
		Notice notice = new Notice(id, title, description, category, createAt);
		int result = service.saveNotice(notice);
		if (result > 0) {
			return "Insertion Successful.";
		} else {
			return "Insertion Failed.";
		}
	}
	
	public String hanndleUpdateNoticeRequest(int id, String title, String description, NoticeCategory category,
			LocalDateTime createAt)throws SQLException ,InvalidNoticeException {
		Notice notice = new Notice(id, title, description, category, createAt);
		int result = service.modifyNotice(notice);
		if (result > 0) {
			return "Update Successful.";
		} else {
			return "Update Failed.";
		}
	}

	public String handleDeleteNoticeRequest(int id) throws SQLException ,InvalidNoticeException {
		// TODO Auto-generated method stub
		int result = service.removeNotice(id);
		if (result > 0) {
			return "Deletion Successful.";
		} else {
			return "Deletion Failed.";
		}
	}

	public Notice handleSelectNoticeRequest(int id) throws SQLException ,InvalidNoticeException {
		// TODO Auto-generated method stub
		return service.getNotice(id);
	}

	public ArrayList<Notice> handleSelectAllNoticesRequest() throws SQLException ,InvalidNoticeException {
		// TODO Auto-generated method stub
		return service.getAllNotices();
	}

}
