package Classes;

public class Appointment {

	protected String number_plate;
	protected String appointment_type;
	protected String paid;
	protected String status;
	protected String appointment_id;
	protected User customer;
	protected User counterStaff;
	protected User technician;
	
	//can get customer info from User
	public Appointment(String appointment_id, User customer, User counterStaff, User technician, String number_plate, String appointment_type, String paid, String status) {
		
		this.appointment_id = appointment_id;
		this.number_plate = number_plate;
		this.paid = paid;
		this.appointment_type = appointment_type;
		this.paid = paid;
		this.status = status;
		this.customer = customer;
		
	}
	
	@Override
	public String toString() {
		return "appointment id: " + appointment_id + "customer: " + customer + "counter staff: " + counterStaff + "technician" + technician + 
				"number plate: " + number_plate + "appointment type: " + appointment_type
				  + "paid: " + paid + "status: " + status;
	}
}
