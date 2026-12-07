package in.ac.mitmeerut.service;

import java.sql.SQLException;
import java.util.ArrayList;

import in.ac.mitmeerut.entity.Notice;
import in.ac.mitmeerut.exception.InvalidNoticeCategory;
import in.ac.mitmeerut.exception.InvalidNoticeException;
import in.ac.mitmeerut.repository.NoticeRepository;

public class NoticeService {
	NoticeRepository repository = new NoticeRepository();
	
	public int saveNotice(Notice notice)
	        throws SQLException, InvalidNoticeException, InvalidNoticeCategory {

	    if (notice.getTitle() == null || notice.getTitle().isBlank()
	            || notice.getDescription() == null || notice.getDescription().isBlank()) {

	        throw new InvalidNoticeException(
	            "Title and description cannot be empty or null."
	        );
	    }

	    if (notice.getCategory() == null) {
	        throw new InvalidNoticeCategory(
	            "Category cannot be null."
	        );
	    }

	    if (notice.getCreatedAt() == null) {
	        throw new InvalidNoticeException(
	            "Created date cannot be null."
	        );
	    }

	    return repository.insertNotice(notice);
	}

	public int modifyNotice(Notice notice) throws SQLException,InvalidNoticeException {
		if(notice.getTitle().length()==0 || notice.getTitle()==null || notice.getDescription().length()==0 || notice.getDescription()==null || notice.getCategory()==null || notice.getCreatedAt()==null)
			throw new InvalidNoticeException("Title cannot be empty or null.");
		else
			return repository.updateNotice(notice);
	}

	public int removeNotice(int id) throws SQLException,InvalidNoticeException {
		// TODO Auto-generated method stub
		if(id<=0)
			throw new InvalidNoticeException("Id cannot be less than or equal to zero.");
		else
			return repository.deleteNotice(id);
	}

	public Notice getNotice(int id)throws SQLException,InvalidNoticeException {
		if(id<=0)
			throw new InvalidNoticeException("Id cannot be less than or equal to zero.");
		else
			return repository.selectNotice(id);
	}

	public ArrayList<Notice> getAllNotices() throws SQLException,InvalidNoticeException {
		if(repository.selectAllNotices().isEmpty())
			throw new InvalidNoticeException("No notices found.");
		else
			return repository.selectAllNotices();
	}

}
