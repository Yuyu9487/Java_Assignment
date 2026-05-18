package Classes;

import java.util.List;

import javax.swing.table.DefaultTableModel;

public class CounterStaff extends User{
	public CounterStaff(int id, String name, String contact, int role, String email) {
		super(id, name, contact, role, email);
	}
	
	public CounterStaff(int id, String name, String contact, int role, String email, String password) {
		super(id, name, contact, role, email, password);
	}
	
	@Override
	public String ToString() {
		return "Counter Staff" + ", id: " + id + ", name: " + name + ", contact: " + contact +
				", role: " + GetRole() + ", email: " + email;
	}
	
	public DefaultTableModel getCustomrTable() {
		String[] column = {"ID","Name","Contact","Email"};
		List<User> users = FileManager.readUsers();
		DefaultTableModel model = new DefaultTableModel(column,0){ //prevent editing, enabled can't be used cause it be cannot select
			@Override
		    public boolean isCellEditable(int row, int column) {
		        return false;
		    }
		};
		for (User user : users) {
			// filter users with role index
			if (user.GetRoleIndex() == User.Customer) {
				model.addRow(new Object[] {
						user.GetId(),
						user.GetName(),
						user.GetContact(),
						user.GetEmail()
					});
			}
		}
		return model;
	}
	
	public DefaultTableModel getCustomrTable(String filterName) {
		String[] column = {"ID","Name","Contact","Email"};
		List<User> users = FileManager.readUsers();
		DefaultTableModel model = new DefaultTableModel(column,0){ //prevent editing, enabled can't be used cause it be cannot select
			@Override
		    public boolean isCellEditable(int row, int column) {
		        return false;
		    }
		};
		for (User user : users) {
			// filter users with role index
			if (user.GetRoleIndex() == User.Customer) {
				if(filterName.isBlank() || user.GetName().contains(filterName))
				{
					model.addRow(new Object[] {
							user.GetId(),
							user.GetName(),
							user.GetContact(),
							user.GetEmail()
						});
				}
			}
		}
		return model;
	}
	
	public DefaultTableModel getAppointmentTable(String filterName, String appointmentStatus, String paymentStatus){
		String[] column = {"ID","Date","Time","Number Plate","Appointment Type","Appointment Status","Price","Payment Status","Customer Name","Technician Name"};
		List<Appointment> appointments = FileManager.readAppointmentsSortedByDate();
		DefaultTableModel model = new DefaultTableModel(column,0){ //prevent editing, enabled can't be used cause it cause it be cannot select
			@Override
		    public boolean isCellEditable(int row, int column) {
		        return false;
		    }
		};
		for (Appointment appointment : appointments) {
			// filter function
			if (appointment.getCounterStaffId() == this.GetId()) {
				Payment payment = FileManager.getPaymentByAppointmentId(appointment.getAppointmentId());
				if ((appointmentStatus != "Any" && !appointmentStatus.equals(appointment.getStatus())) ||
						(paymentStatus != "Any" && !paymentStatus.equals(payment.getStatusAsString()))) {
					continue;
				}
				if(filterName != null && !filterName.isBlank()) {
					User customer = FileManager.readUserById(appointment.getCustomerId());
					if(!customer.GetName().contains(filterName)) continue;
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
						FileManager.readUserById(appointment.getCustomerId()).GetName(),
						FileManager.readUserById(appointment.getTechnicianId()).GetName(),
					});	
			}
		}
		return model;
	}
}
