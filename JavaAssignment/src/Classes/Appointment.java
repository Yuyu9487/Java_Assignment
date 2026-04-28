package Classes;
import java.io.Serializable;

public class Appointment implements Serializable {
	protected int appointment_id;
	protected int customer_id;
	protected int counterStaff_id;
	protected int technician_id;
	protected String number_plate;
	protected String appointment_type; //Normal Major
	protected String status; //Completed, Ongoing, Pending
	protected DateTime date;
	protected boolean checked1 = false; //for notification, initial
	protected boolean checked2 = false; //notification, used when user checks after appointment is done
	
	//default create a appointment which creates all dependent class(payment...), create datetime first
	public Appointment(int customer, int counterStaff, int technician, DateTime date, String number_plate, String appointment_type, double price) {
		this.appointment_id = FileManager.getAppointmentNextID();
		this.customer_id = customer;
		this.counterStaff_id = counterStaff;
		this.technician_id = technician;
		this.number_plate = number_plate;
		this.appointment_type = appointment_type;
		this.status = "Pending";
		this.date = date;
		FileManager.writeAppointment(this);
		FileManager.writePayment(new Payment(FileManager.getPaymentNextID(), this.appointment_id, customer, price));
		FileManager.writeFeedback(new Feedback(FileManager.getFeedbackNextID(),this.appointment_id,this.technician_id));
		FileManager.writeComment(new Comment(FileManager.getCommentNextID(), this.appointment_id, 0));
		FileManager.writeComment(new Comment(FileManager.getCommentNextID(), this.appointment_id, 1));
	}
	
	//use when already created payment, comment and feedback(those depend on appointment)
	public Appointment(int appointment_id, int customer, int counterStaff, int technician, DateTime date, String number_plate, String appointment_type, String status) {
		this.appointment_id = appointment_id;
		this.number_plate = number_plate;
		this.appointment_type = appointment_type;
		this.status = status;
		this.customer_id = customer;
		this.counterStaff_id = counterStaff;
		this.technician_id = technician;
		this.date = date;
	}
	
	public String ToString() {
		return "appointment id: " + appointment_id + ", customer: " + customer_id + ", counter staff: " + counterStaff_id + ", technician" + technician_id + 
				", number plate: " + number_plate + ", appointment type: " + appointment_type +
				", date： " + date + ", status: " + status;
	}
	
	public int getAppointmentId() {
		return appointment_id;
	}
	
	public String getNumberPlate() {
		return number_plate;
	}
	
	public String getAppointmentType() {
		return appointment_type;
	}
	
	public String getStatus() {
		return status;
	}
	
	public void setStatus(String status) {
		this.status = status;
	}
	
	public int getCustomerId() {
		return customer_id;
	}
	
	public int getCounterStaffId() {
		return counterStaff_id;
	}
	
	public int getTechnicianId() {
		return technician_id;
	}
	
	public DateTime getDate() {
		return date;
	}
	
	public boolean hasChecked1() {
		return checked1;
	}
	
	public void setChecked1(boolean checked) {
		this.checked1 = checked;
	}
	
	public boolean hasChecked2() {
		return checked2;
	}
	
	public void setChecked2(boolean checked) {
		this.checked2 = checked;
	}
}
