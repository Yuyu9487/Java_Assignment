package Classes;
import java.io.Serializable;

public class Comment implements Serializable{
	private int appointmentID;
	private int type; //counterstaff / technician
	private String commentText;
	
	public static final int CounterStaff = 0;
	public static final int Technician = 1;
	
	public Comment(int appointmentID, int type, String commentText) {
		this.appointmentID = appointmentID;
		this.type = type;
		this.commentText = commentText;
	}
	
	public Comment(int appointmentID, int type) {
		this.appointmentID = appointmentID;
		this.type = type;
		this.commentText = null;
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
