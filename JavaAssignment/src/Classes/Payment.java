package Classes;

import java.io.Serializable;

public class Payment implements Serializable {
	private static final long serialVersionUID = 1L;
	protected int id;
	protected int appointment_id;
	protected int customer_id;
	protected boolean status;
	protected double price;
	protected DateTime paymentDate;
	protected String paymentMethod;
	protected boolean checked; //for counterstaff to check
	//has everything
	public Payment(int id, int appointment_id, int customer_id, boolean status, double price, DateTime paymentDate, String paymentMethod) {
		this.id = id;
		this.appointment_id = appointment_id;
		this.customer_id = customer_id;
		this.status =status;
		this.price = price;
		this.paymentDate = paymentDate;
		this.paymentMethod = paymentMethod;
	}
	//default new create
	public Payment(int id, int appointment_id, int customer_id, double price) {
		this.id = id;
		this.appointment_id = appointment_id;
		this.customer_id = customer_id;
		this.status = false;
		this.price = price;
		this.paymentDate = null;
		this.paymentMethod = "---";
	}
	
	public String ToString() {
		return "Payment" + ", id: " + id + ", appointment: " + appointment_id + ", customer_id: " + customer_id +
				", status: " + status + ", price: " + price+ ", paymentDate: " + paymentDate+ ", paymentMethod: " + paymentMethod;
	}
	public int getPaymentId() {
		return id;
	}
	
	public Boolean getStatus() {
		return status;
	}
	
	public void setStatus(Boolean status) {
		this.status = status;
	}
	
	public String getStatusAsString() {
		if (status) {return "Paid in full";}
		else {return "Outstanding";}
	}
	
	public double getPrice() {
		return price;
	}
	
	public void setPrice(double price) {
		this.price = price;
	}
	
	public int getAppointmentId() {
		return appointment_id;
	}
	
	public DateTime getPaymentDate() {
		return paymentDate;
	}
	
	public void setPaymentDate(DateTime paymentDate) {
		this.paymentDate = paymentDate;
	}
	
	public String getPaymentMethod() {
		return paymentMethod;
	}
	
	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	
	public int getCustomerId() {
		return customer_id;
	}
	
	public boolean hasChecked() {
		return checked;
	}
	
	public void setChecked(boolean checked) {
		this.checked = checked;
	}
}
