package Classes;
import java.io.Serializable;

public class Comment implements Serializable{
	private int id;
	private int appointmentID;
	private int type; //counterstaff / technician
	private String commentText;
	private boolean readed = false;
	
	public static final int CounterStaff = 0;
	public static final int Technician = 1;
	
	public Comment(int id, int appointmentID, int type, String commentText) {
		this.id = id;
		this.appointmentID = appointmentID;
		this.type = type;
		this.commentText = commentText;
	}
	
	public Comment(int id,int appointmentID, int type) {
		this.id = id;
		this.appointmentID = appointmentID;
		this.type = type;
		this.commentText = null;
	}
	
	public int getCommentId() {
		return id;
	}
	
	public int getAppointmentId(){
		return appointmentID;
	}
	
	public int getCommentType(){
		return type;
	}
	
	public String getCommentText() {
		return commentText;
	}
	
	public void setCommentText(String commentText) {
		this.commentText = commentText;
	}
	
	public String ToString() {
		return "AppointmentID: " + appointmentID + ", Type: " + type + ", Comment: " + commentText;
	}
}
