package Classes;
import java.io.Serializable;

public class Appointment implements Serializable {

	protected String number_plate;
	protected String appointment_type;
	protected String status; //Completed, Ongoing, Pending
	protected int appointment_id;
	protected User customer;
	protected User counterStaff;
	protected User technician;
	protected Payment payment;
	protected DateTime date;
	
	
	//can get customer info from User
	public Appointment(int appointment_id, User customer, User counterStaff, User technician, Payment payment, DateTime date, String number_plate, String appointment_type, String status) {
		this.payment = payment;
		this.appointment_id = appointment_id;
		this.number_plate = number_plate;
		this.appointment_type = appointment_type;
		this.status = status;
		this.customer = customer;
		this.counterStaff = counterStaff;
		this.technician = technician;
		this.date = date;
	}
	
	public String ToString() {
		return "appointment id: " + appointment_id + ", customer: " + customer + ", counter staff: " + counterStaff + ", technician" + technician + 
				", payment: " + payment + ", number plate: " + number_plate + ", appointment type: " + appointment_type +
				", date： " + date + ", status: " + status;
	}
	
	public int GetAppointmentId() {
		return appointment_id;
	}
	
	public String GetNumberPlate() {
		return number_plate;
	}
	
	public String GetAppointmentType() {
		return appointment_type;
	}
	
	public String GetStatus() {
		return status;
	}
	
	public User GetCustomer() {
		return customer;
	}
	
	public User GetCounterStaff() {
		return counterStaff;
	}
	
	public User GetTechnician() {
		return technician;
	}
	
	public Payment GetPayment() {
		return payment;
	}
	
	public DateTime GetDate() {
		return date;
	}
}
