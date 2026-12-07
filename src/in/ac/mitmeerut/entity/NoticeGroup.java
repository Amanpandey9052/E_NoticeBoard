package in.ac.mitmeerut.entity;

public class NoticeGroup {
	private int groupId;
	private String groupName;
	
	public NoticeGroup(int groupId, String groupName) {
		super();
		this.groupId = groupId;
		this.groupName = groupName;
	}

	public NoticeGroup() {
		// TODO Auto-generated constructor stub
	}

	public int getGroupId() {
		return groupId;
	}

	public void setGroupId(int groupId) {
		this.groupId = groupId;
	}

	public String getGroupName() {
		return groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	@Override
	public String toString() {
		return "NoticeGroup [groupId=" + groupId + ", groupName=" + groupName + "]";
	}
	
}
