package Classes;
import java.io.Serializable;
import java.time.ZonedDateTime;
import java.util.*;

public class Appointment implements Serializable {
	private static final long serialVersionUID = 1L;
	
	protected int appointment_id;
	protected int customer_id;
	protected int counterStaff_id;
	protected int technician_id;
	protected String number_plate;
	protected String appointment_type; //Normal, Major
	protected String status; //Completed, Ongoing, Pending
	protected DateTime date;
	protected boolean checked1 = false; //for notification, initial
	protected boolean checked2 = false; //notification, used when user checks after appointment is done //for customer
	protected boolean checkedTech = false; //for informing technician
	
	//default create a appointment which creates all dependent class(payment...), create datetime first
	public Appointment(int customer, int counterStaff, int technician, DateTime date, String number_plate, String appointment_type) {
		this.appointment_id = FileManager.getAppointmentNextID();
		this.customer_id = customer;
		this.counterStaff_id = counterStaff;
		this.technician_id = technician;
		this.number_plate = number_plate;
		this.appointment_type = appointment_type;
		this.status = "Pending";
		this.date = date;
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
	
	public boolean hasCheckedTech() {
		return checkedTech;
	}
	
	public void setCheckedTech(boolean checked) {
		this.checkedTech = checked;
	}
	
	public boolean checkCollision() {
		List<Appointment> appointments = FileManager.readAppointments();
		for(Appointment a : appointments) {
			if(getAppointmentId() == a.getAppointmentId()) continue;
			if(getTechnicianId() == a.getTechnicianId() ||
					getNumberPlate().equals(a.getNumberPlate())) {
				ZonedDateTime myEndTime = getDate().getZonedDateTime();
				if(getAppointmentType().equals("Normal")) myEndTime = myEndTime.plusHours(Service.normalServiceHours);
				else myEndTime = myEndTime.plusHours(Service.majorServiceHours);

				ZonedDateTime anotherEndTime = a.getDate().getZonedDateTime();
				if(a.getAppointmentType().equals("Normal")) anotherEndTime = anotherEndTime.plusHours(Service.normalServiceHours);
				else anotherEndTime = anotherEndTime.plusHours(Service.majorServiceHours);
				
				if((!getDate().getZonedDateTime().isBefore(a.getDate().getZonedDateTime()) &&
						getDate().getZonedDateTime().isBefore(anotherEndTime)) ||
						(!myEndTime.isBefore(a.getDate().getZonedDateTime()) &&
								myEndTime.isBefore(anotherEndTime))) return true;
			}
		}
		return false;
	}
}
