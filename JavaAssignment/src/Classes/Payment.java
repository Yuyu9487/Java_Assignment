package Classes;

import java.io.Serializable;

public class Payment implements Serializable {
	protected int id;
	protected int appointmentID;
	protected Customer customer;
	protected boolean status;
	protected double price;
	protected DateTime paymentDate;
	protected String paymentMethod;
	
	public Payment(int id, int appointmentID, Customer customer, boolean status, double price, DateTime paymentDate, String paymentMethod) {
		this.id = id;
		this.appointmentID = appointmentID;
		this.customer = customer;
		this.status =status;
		this.price = price;
		this.paymentDate = paymentDate;
		this.paymentMethod = paymentMethod;
	}
	
	public Payment(int id, int appointmentID, Customer customer, double price) {
		this.id = id;
		this.appointmentID = appointmentID;
		this.customer = customer;
		this.status = false;
		this.price = price;
		this.paymentDate = null;
		this.paymentMethod = "---";
	}
	
	public String ToString() {
		return "Payment" + ", id: " + id + ", appointment: " + appointmentID + ", customer: " + customer +
				", status: " + status + ", price: " + price+ ", paymentDate: " + paymentDate+ ", paymentMethod: " + paymentMethod;
	}
	public int GetPaymentId() {
		return id;
	}
	
	public Boolean GetStatus() {
		return status;
	}
	
	public void SetStatus(Boolean status) {
		this.status = status;
	}
	
	public String GetStatusAsString() {
		if (status) {return "Paid in full";}
		else {return "Outstanding";}
	}
	
	public double GetPrice() {
		return price;
	}
	
	public int GetAppointmentID() {
		return appointmentID;
	}
	
	public DateTime GetPaymentDate() {
		return paymentDate;
	}
	
	public void SetPaymentDate(DateTime paymentDate) {
		this.paymentDate = paymentDate;
	}
	
	public String GetPaymentMethod() {
		return paymentMethod;
	}
	
	public void SetPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	
	public Customer GetCustomer() {
		return customer;
	}
}
