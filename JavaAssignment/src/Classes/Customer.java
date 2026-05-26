package Classes;

import java.util.List;

import javax.swing.table.DefaultTableModel;

public class Customer extends User {
	private static final long serialVersionUID = 1L;

	public Customer(int id, String name, String contact, String email) {
		super(id, name, contact, Customer, email);
	}
	public Customer(int id, String name, String contact, String email, String password) {
		super(id, name, contact, Customer, email, password);
	}

	public void editComment(int appID, int commentType, int rating,String commentText) {
		Comment newComment = FileManager.getCommentByAppointmentId(appID, commentType);
	    newComment.setRating(rating);
		newComment.setCommentText(commentText);
	    FileManager.editComment(newComment);
	}
	//loading all payment info
	public DefaultTableModel loadPaymentInfo() {
		String[] column = {"Appointment ID","Number Plate","Payment Method","Payment Time","Price"};
		List<Payment> payments = FileManager.readPayments();
		DefaultTableModel model = new DefaultTableModel(column,0);
		for (Payment payment : payments) {
			if (payment.getCustomerId() == this.GetId() && payment.getStatus() == true) {
				model.addRow(new Object[] {
					payment.getAppointmentId(),
					FileManager.readAppointmentById(payment.getAppointmentId()).getNumberPlate(),
					payment.getPaymentMethod(),
					payment.getPaymentDate().getFullTime(),
					FileManager.formatPrice(payment.getPrice())
				});
			}
		}
		return model;
	}
	
	//load appointment
	public DefaultTableModel loadAppointmentInfo (String appFilter, String payFilter) {
		String[] column = {"ID","Date","Time","Number Plate","Appointment Type","Appointment Status","Price","Payment Status","Technician Name","Counter Staff Name"};
		List<Appointment> appointments = FileManager.readAppointmentsSortedByDate();
		DefaultTableModel model = new DefaultTableModel(column,0){ //prevent editing, enabled can't be used cause it cause it be cannot select
			@Override
		    public boolean isCellEditable(int row, int column) {
		        return false;
		    }
		};
		for (Appointment appointment : appointments) {
			Payment payment = FileManager.getPaymentByAppointmentId(appointment.getAppointmentId());
			if (appointment.getCustomerId() == this.GetId()) {//filter
				if (!appFilter.equals("Any") && !appFilter.equals(appointment.getStatus()) ) {
					continue;
				}
				if (!payFilter.equals("Any") && !payFilter.equals(payment.getStatusAsString())) {
					continue;
				}
				model.addRow(new Object[] {
						appointment.getAppointmentId(),
						appointment.getDate().getDate(),
						appointment.getDate().getTime(),
						appointment.getNumberPlate(),
						appointment.getAppointmentType(),
						appointment.getStatus(),
						FileManager.formatPrice(payment.getPrice()),
						payment.getStatusAsString(),
						FileManager.readUserById(appointment.getTechnicianId()).GetName(),
						FileManager.readUserById(appointment.getCounterStaffId()).GetName(),
					});	
			}
		}
		return model;
	}	
	
	public void editPayment(int appID, String method) {
		Payment newPayment = FileManager.getPaymentByAppointmentId(appID);
        newPayment.setStatus(true);//set to true
        newPayment.setPaymentDate(new DateTime());//records the payment date
        newPayment.setPaymentMethod(method);
        FileManager.editPayment(newPayment);
	}
	
	
	
	@Override
	public String ToString() {
		return "Customer" + ", id: " + id + ", name: " + name + ", contact: " + contact +
				", role: " + GetRole() + ", email: " + email;
	}
}
