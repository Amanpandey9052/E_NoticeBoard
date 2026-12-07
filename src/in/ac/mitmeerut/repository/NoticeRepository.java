package in.ac.mitmeerut.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;

import in.ac.mitmeerut.entity.Notice;
import in.ac.mitmeerut.entity.NoticeCategory;
import in.ac.mitmeerut.util.DBConnection;

public class NoticeRepository {
//	private int noticeId;
//	private String title;
//	private String description;
//	private String category;
//	private LocalDateTime createdAt;
	
	public int insertNotice(Notice notice)throws SQLException{
		int rowInserted = 0;
		try(Connection con = DBConnection.getConnection();
		PreparedStatement pStmt = con.prepareStatement("insert into notice values(?,?,?,?,?)")){
		
			pStmt.setInt(1,notice.getNoticeId());
			pStmt.setString(2, notice.getTitle());
			pStmt.setString(3, notice.getDescription());
			pStmt.setString(4, notice.getCategory().name());
			pStmt.setString(5, notice.getCreatedAt().toString());
		
			rowInserted = pStmt.executeUpdate();
		}
		
		return rowInserted;
	}
	
	public int updateNotice(Notice notice)throws SQLException{
		int rowUpdated=0;
		try(Connection con = DBConnection.getConnection();
				PreparedStatement pStmt=con.prepareStatement("Update notice set title=?,description=?,category=?,created_at=? where notice_id=?")){
			
			pStmt.setString(1, notice.getTitle());
			pStmt.setString(2, notice.getDescription());
			pStmt.setString(3, notice.getCategory().name());
			pStmt.setString(4, notice.getCreatedAt().toString());
			pStmt.setInt(5, notice.getNoticeId());
			
			rowUpdated=pStmt.executeUpdate();
		}
		return rowUpdated;
	}
	
	
	public int deleteNotice(int id)throws SQLException{
		int rowsDeleted = 0;
		try(Connection con = DBConnection.getConnection();
		PreparedStatement pStmt = con.prepareStatement("delete from notice where notice_id=?")){
		
			pStmt.setInt(1,id);
		
			rowsDeleted = pStmt.executeUpdate();
		}
		
		return rowsDeleted;
	}
	
	public Notice selectNotice(int id) throws SQLException {
		Notice notice;
		try (Connection con = DBConnection.getConnection();
				PreparedStatement pStmt = con.prepareStatement("select * from notice where notice_id=?")) {
			pStmt.setInt(1, id);
			try (ResultSet rs = pStmt.executeQuery()) {
				if (rs.next()) {
					notice = new Notice();
					notice.setNoticeId(rs.getInt("notice_id"));
					notice.setTitle(rs.getString("title"));
					notice.setDescription(rs.getString("description"));
					notice.setCategory(NoticeCategory.valueOf(rs.getString("category")));
					notice.setCreatedAt(
						    LocalDateTime.parse(rs.getString("created_at"))
						);
				}else {
					notice = null;
				}
			}
		}
		return notice;
	}
	
	public ArrayList<Notice> selectAllNotices() throws SQLException
	{
		ArrayList<Notice> arr = new ArrayList<>();
		try(Connection con = DBConnection.getConnection();
				PreparedStatement pStmt = con.prepareStatement("select * from notice")){
			try(ResultSet rs = pStmt.executeQuery()){
				while(rs.next()) {
					Notice notice = new Notice();
					notice.setNoticeId(rs.getInt("notice_id"));
					notice.setTitle(rs.getString("title"));
					notice.setDescription(rs.getString("description"));
					notice.setCategory(NoticeCategory.valueOf(rs.getString("category")));
					notice.setCreatedAt(
						    LocalDateTime.parse(rs.getString("created_at"))
						);
					arr.add(notice);
				}
				rs.close();
			}
		}
		return arr;
	}
	
}
