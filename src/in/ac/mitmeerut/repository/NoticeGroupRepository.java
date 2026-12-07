package in.ac.mitmeerut.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import in.ac.mitmeerut.entity.NoticeGroup;
import in.ac.mitmeerut.util.DBConnection;


public class NoticeGroupRepository {
	public int insertNoticeGroup(NoticeGroup noticeGroup) throws SQLException {
		int resultRows = 0;
		try (Connection con = DBConnection.getConnection();
				PreparedStatement pStmt = con.prepareStatement("insert into notice_group values (?,?)")) {
			pStmt.setInt(1, noticeGroup.getGroupId());
			pStmt.setString(2, noticeGroup.getGroupName());

			resultRows = pStmt.executeUpdate();
		}

		return resultRows;

	}

	public int updateNoticeGroup(NoticeGroup noticeGroup) throws SQLException {
		int resultRows = 0;
		try (Connection con = DBConnection.getConnection();
				PreparedStatement pStmt = con
						.prepareStatement("update notice_group set group_name=? where group_id=?")) {
			pStmt.setString(1, noticeGroup.getGroupName());
			pStmt.setInt(2, noticeGroup.getGroupId());

			resultRows = pStmt.executeUpdate();
		}

		return resultRows;
	}
	
	public int deleteNoticeGroup(int groupId) throws SQLException {
		int resultRows = 0;
		try (Connection con = DBConnection.getConnection();
				PreparedStatement pStmt = con
						.prepareStatement("delete from notice_group where group_id=?")) {
			pStmt.setInt(1, groupId);

			resultRows = pStmt.executeUpdate();
		}

		return resultRows;
	}
	
	public NoticeGroup selectNoticeGroup(int groupId) throws SQLException {
		NoticeGroup noticeGroup;
		try (Connection con = DBConnection.getConnection();
				PreparedStatement pStmt = con
						.prepareStatement("select * from notice_group where group_id=?")) {
			pStmt.setInt(1, groupId);

			try(ResultSet rs = pStmt.executeQuery()){
				if(rs.next()) {
					noticeGroup = new NoticeGroup();
					noticeGroup.setGroupId(rs.getInt("group_id"));
					noticeGroup.setGroupName(rs.getString("group_name"));
				}else {
					noticeGroup = null;
				}
			}		
		}
		return noticeGroup;

	}
	
	public ArrayList<NoticeGroup> selectAllNoticeGroups() throws SQLException 
	{
		ArrayList<NoticeGroup> listNoticeGroups = new ArrayList<>();
		try (Connection con = DBConnection.getConnection();
				PreparedStatement pStmt = con
						.prepareStatement("select * from notice_group")) 
		{
			
			try(ResultSet rs = pStmt.executeQuery()){
				
				while(rs.next())
				{
					NoticeGroup noticeGroup = new NoticeGroup(rs.getInt("group_id"),
							rs.getString("group_name"));
					
					listNoticeGroups.add(noticeGroup);	
				}
						
				rs.close();
			}
			
			
			
		}
		return listNoticeGroups;
	}
}