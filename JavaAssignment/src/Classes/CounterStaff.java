package Classes;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class CounterStaff extends User{
	private static final long serialVersionUID = 1L;
	public CounterStaff(int id, String name, String contact, String email) {
		super(id, name, contact, User.CounterStaff, email);
	}
	
	public CounterStaff(int id, String name, String contact, String email, String password) {
		super(id, name, contact, User.CounterStaff, email, password);
	}
	public CounterStaff(int id, String name, String contact, int role, String email, String password) {
		super(id, name, contact, role, email, password);
	}
	@Override
	public String ToString() {
		return "Counter Staff" + ", id: " + id + ", name: " + name + ", contact: " + contact +
				", role: " + GetRole() + ", email: " + email;
	}
	
	public void createCustomer(Customer customer) {
		customer.SetId(FileManager.getUserNextID());
		FileManager.writeUser(customer);
	}
	
	public void editCustomer(Customer customer) {
		FileManager.editUser(customer);
	}
	
	public void deleteCustomer(int Id) {
		FileManager.removeUser(Id);
	}
	
	public void createAppointmnet(Appointment appointment, double price) {
		FileManager.writeAppointment(appointment, price);
	}
	
	public void editAppointmnet(Appointment appointment, double price) {
		FileManager.editAppointment(appointment);
		List<Payment> payments = FileManager.readPayments();
		for(Payment p : payments) {
			if(p.getAppointmentId() == appointment.getAppointmentId()) {
				p.setPrice(price);
				FileManager.editPayment(p);
				break;
			}
		}
	}
	
	public void deleteAppointmnet(int Id) {
		FileManager.removeAppointment(Id);
	}
	
	private static List<Integer> covertStringToIntegerList(String numbers){
		List<Integer> integers = new ArrayList<Integer>();
		StringBuilder temp = new StringBuilder();
		if(numbers == null || numbers.isBlank()) return integers;
		for(char c : numbers.toCharArray()) {
			if(Character.isDigit(c)) temp.append(c);
			else if(!temp.isEmpty()){
				integers.add(Integer.parseInt(temp.toString()));
				temp = new StringBuilder();
			}
//			else {
//				JOptionPane.showMessageDialog(null, "The syntax of data is wrong, please enter again.", "Wrong Date Syntax!", 2);
//				return null;
//			}
		}
		
		if(!temp.isEmpty()) integers.add(Integer.parseInt(temp.toString()));
		
		return integers;
	}
	
	public static DateTime covertStringToDateTime(String date, String time) {
		List<Integer> covertedDate = covertStringToIntegerList(date);
		List<Integer> covertedTime = covertStringToIntegerList(time);
		if(covertedDate.size() != 3) {
			JOptionPane.showMessageDialog(null, "The syntax of date is wrong, please enter again.", "Wrong Date Syntax!", 2);
			return null;
		}
		if(covertedTime.size() != 2) {
			JOptionPane.showMessageDialog(null, "The syntax of time is wrong, please enter again.", "Wrong Time Syntax!", 2);
			return null;
		}
		
		DateTime dateTime = new DateTime(covertedDate.get(2),
				covertedDate.get(1),covertedDate.get(0),
				covertedTime.get(0),covertedTime.get(1), 0);
		if(dateTime.getZonedDateTime() == null) {
			JOptionPane.showMessageDialog(null, "The date or time is wrong, please enter again.", "Wrong Date Time!", 2);
			return null;
		}
		
		return dateTime;
	}
	
	public DefaultTableModel getUserTable(int role) {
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
			if (user.GetRoleIndex() == role) {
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
	
	public DefaultTableModel getUserTable(int role, String filterName) {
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
			if (user.GetRoleIndex() == role) {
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
		String[] column = {"ID","Date","Time","Number Plate","Appointment Type","Appointment Status","Price","Payment Status","Customer Name","Technician Name","Counter Staff Name"};
		List<Appointment> appointments = FileManager.readAppointmentsSortedByDate();
		DefaultTableModel model = new DefaultTableModel(column,0){ //prevent editing, enabled can't be used cause it cause it be cannot select
			@Override
		    public boolean isCellEditable(int row, int column) {
		        return false;
		    }
		};
		for (Appointment appointment : appointments) {
			// filter function
			Payment payment = FileManager.getPaymentByAppointmentId(appointment.getAppointmentId());
			if ((appointmentStatus != "Any" && !appointmentStatus.equals(appointment.getStatus())) ||
					(paymentStatus != "Any" && !paymentStatus.equals(payment.getStatusAsString()))) {
				continue;
			}
			if(filterName != null && !filterName.isBlank()) {
				User customer = FileManager.readUserById(appointment.getCustomerId());
				if(!customer.GetName().contains(filterName)) continue;
			}
			
			User customer = FileManager.readUserById(appointment.getCustomerId());
			User technician = FileManager.readUserById(appointment.getTechnicianId());
			User counterStaff = FileManager.readUserById(appointment.getCounterStaffId());
			
			model.addRow(new Object[] {
					appointment.getAppointmentId(),
					appointment.getDate().getDate(),
					appointment.getDate().getTime(),
					appointment.getNumberPlate(),
					appointment.getAppointmentType(),
					appointment.getStatus(),
					FileManager.formatPrice(payment.getPrice()),
					payment.getStatusAsString(),
					customer == null ? "---" : customer.GetName(),
					technician == null ? "---" : technician.GetName(),
					counterStaff == null ? "---" : counterStaff.GetName(),
				});
		}
		return model;
	}
	
	public DefaultTableModel getAppointmentTable(int customerId, String paymentStatus){
		String[] column = {"Appointment ID","Date","Status","Price","Payment Method"};
		List<Payment> payments = FileManager.readPayments();
		DefaultTableModel model = new DefaultTableModel(column,0){ //prevent editing, enabled can't be used cause it cause it be cannot select
			@Override
		    public boolean isCellEditable(int row, int column) {
		        return false;
		    }
		};
		for (Payment payment : payments) {
			// filter function
			if (payment.getCustomerId() == customerId) {
				if (paymentStatus != "Any" && !paymentStatus.equals(payment.getStatusAsString())) {
					continue;
				}
				String paymentDate = "---";
				if(payment.getPaymentDate() != null) paymentDate = payment.getPaymentDate().getDate();
				
				model.addRow(new Object[] {
						payment.getAppointmentId(),
						paymentDate,
						payment.getStatusAsString(),
						FileManager.formatPrice(payment.getPrice()),
						payment.getPaymentMethod()
					});	
			}
		}
		return model;
	}
}
