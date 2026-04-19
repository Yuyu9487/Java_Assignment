package Classes;

import java.io.Serializable;

public class Payment implements Serializable {
	protected int id;
	protected int appointmentId;
	protected int customerId;
	protected boolean status;
	protected double price;
	protected DateTime paymentDate;
	protected String paymentMethod;
	
	public Payment(int id, int appointmentId, int customerId, boolean status, double price, DateTime paymentDate, String paymentMethod) {
		this.id = id;
		this.appointmentId = appointmentId;
		this.customerId = customerId;
		this.status =status;
		this.price = price;
		this.paymentDate = paymentDate;
		this.paymentMethod = paymentMethod;
	}
	
	public String ToString() {
		return "Payment" + ", id: " + id + ", appointmentId: " + appointmentId + ", customerId: " + customerId +
				", status: " + status + ", price: " + price+ ", paymentDate: " + paymentDate+ ", paymentMethod: " + paymentMethod;
	}
	public int GetId() {
		return id;
	}
	
	public Boolean GetStatus() {
		return status;
	}
	
	public String GetStatusAsString() {
		if (status) {return "Paid in full";}
		else {return "Outstanding";}
	}
	
	public double GetPrice() {
		return price;
	}
	
	public int GetAppointmentId() {
		return appointmentId;
	}
	
	public DateTime GetPaymentDate() {
		return paymentDate;
	}
	
	public String GetPaymentMethod() {
		return paymentMethod;
	}
	
	public int GetCustomerId() {
		return customerId;
	}
}
