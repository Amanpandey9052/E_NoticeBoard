package in.ac.mitmeerut.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;

import in.ac.mitmeerut.entity.Notice;
import in.ac.mitmeerut.entity.NoticeCategory;
import in.ac.mitmeerut.entity.NoticeGroup;
import in.ac.mitmeerut.util.DBConnection;

public class NoticeTargetGroupRepository {

    public int assignNoticeTargetGroup(int noticeId, int groupId) throws SQLException {
        int resultRows = 0;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pStmt = con.prepareStatement("INSERT INTO notice_target_group VALUES (?,?)")) {
            pStmt.setInt(1, noticeId);
            pStmt.setInt(2, groupId);
            resultRows = pStmt.executeUpdate();
        }
        return resultRows;
    }

   
    public int deleteNoticeTargetGroup(int noticeId, int groupId) throws SQLException {
        int resultRows = 0;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pStmt = con.prepareStatement("DELETE FROM notice_target_group WHERE notice_id=? AND group_id=?")) {
            pStmt.setInt(1, noticeId);
            pStmt.setInt(2, groupId);
            resultRows = pStmt.executeUpdate();
        }
        return resultRows;
    }

    
    public ArrayList<NoticeGroup> getNoticeTargetGroups(int noticeId) throws SQLException {
        ArrayList<NoticeGroup> groups = new ArrayList<>();
        String query = "SELECT ng.group_id, ng.group_name " +
                       "FROM notice_group ng " +
                       "JOIN notice_target_group ntg ON ng.group_id = ntg.group_id " +
                       "WHERE ntg.notice_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pStmt = con.prepareStatement(query)) {
            pStmt.setInt(1, noticeId);
            try (ResultSet rs = pStmt.executeQuery()) {
                while (rs.next()) {
                    NoticeGroup group = new NoticeGroup();
                    group.setGroupId(rs.getInt("group_id"));
                    group.setGroupName(rs.getString("group_name"));
                    groups.add(group);
                }
            }
        }
        return groups;
    }

    
    public ArrayList<Notice> getNoticesInTargetGroup(int groupId) throws SQLException {
        ArrayList<Notice> notices = new ArrayList<>();
        String query = "SELECT n.notice_id, n.title, n.description, n.category, n.created_at " +
                       "FROM notice n " +
                       "JOIN notice_target_group ntg ON n.notice_id = ntg.notice_id " +
                       "WHERE ntg.group_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pStmt = con.prepareStatement(query)) {
            pStmt.setInt(1, groupId);
            try (ResultSet rs = pStmt.executeQuery()) {
                while (rs.next()) {
                    Notice notice = new Notice();
                    notice.setNoticeId(rs.getInt("notice_id"));
                    notice.setTitle(rs.getString("title"));
                    notice.setDescription(rs.getString("description"));
                    notice.setCategory(
                    	    NoticeCategory.valueOf(rs.getString("category"))
                    	);
                    notice.setCreatedAt(LocalDateTime.parse(rs.getString("created_at")));
                    notices.add(notice);
                }
            }
        }
        return notices;
    }
}