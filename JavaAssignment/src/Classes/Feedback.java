package Classes;
import java.io.Serializable;

public class Feedback implements Serializable{
	private int id;
	private int appointment_id;
	private int technician_id;
	private String feedback;
	private boolean checked = false;
	
	public final String HAVENT = "Technician haven't given a feedback yet.";
	//has everything
	public Feedback(int id, int appointment_id, int technician, String feedback) { //with feedback
		this.id = id;
		this.appointment_id = appointment_id;
		this.technician_id = technician;
		this.feedback = feedback;
	}
	//default
	public Feedback(int id, int appointment_id, int technician) { //created when first creating appointment
		this.id = id;
		this.appointment_id = appointment_id;
		this.technician_id = technician;
		this.feedback = HAVENT;
	}
	
	public int getFeedbackId() {
		return id;
	}
	
	public int getAppointmentId() {
		return appointment_id;
	}
	
	public int getTechnician() {
		return technician_id;
	}
	
	public String getFeedback() {
		return feedback;
	}
	
	public void setFeedback(String feedback) {
		this.feedback = feedback;
	}
	
	public boolean hasChecked() {
		return checked;
	}
	
	public void setChecked(boolean checked) {
		this.checked = checked;
	}
	
	public String ToString() {
		return "Id: " + id + ", appointment_id: " + appointment_id + ", Technician: " + technician_id + ", Feedback: " + feedback;
	}

}
