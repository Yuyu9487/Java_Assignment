package Classes;
import java.io.Serializable;
import java.util.*;

public class TestDataGenerator  implements Serializable{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FileManager.initUsersData();
		FileManager.initPaymentsData();
		FileManager.initAppointmentsData();
		Manager m1 = new Manager(FileManager.getUserNextID(), "samy", "110", User.Manager, "s@.","123");
		FileManager.writeUser(m1);
		
		CounterStaff cs1 = new CounterStaff(FileManager.getUserNextID(), "yuyu", "110", User.CounterStaff, "y@.","123");
		FileManager.writeUser(cs1);
		
		Technician t1 = new Technician(FileManager.getUserNextID(), "guan", "110", User.Technician, "g@.","123");
		FileManager.writeUser(t1);
		
		Customer c1 = new Customer(FileManager.getUserNextID(), "kwx", "110", User.Customer, "k@.","123");
		FileManager.writeUser(c1);
		Payment p1 = new Payment(FileManager.getPaymentNextID(), 1,3, true, 100, new DateTime(), "Card");
		FileManager.writePayment(p1);
		
		Payment p2 = new Payment(FileManager.getPaymentNextID(), 1,3, false, 100, new DateTime(), "Card");
		FileManager.writePayment(p2);
		
		Appointment a1 = new Appointment(
			    FileManager.getAppointmentNextID(),
			    c1,
			    cs1,
			    t1,
			    p1,
			    new DateTime(),
			    "ABC1234",
			    "Repair",
			    "Pending"
			);
		FileManager.writeAppointment(a1);

		Appointment a2 = new Appointment(
			    FileManager.getAppointmentNextID(),
			    c1,
			    cs1,
			    t1,
			    p2,
			    new DateTime(),
			    "ABC1234",
			    "Repair",
			    "Completed"
			);
		FileManager.writeAppointment(a2);

		List<User> users = FileManager.readUsers();
		
		for(User u : users) {
			System.out.println(u.ToString());
		}
		
		List<Payment> payment = FileManager.readPayments();
		
		for(Payment u : payment) {
			System.out.println(u.ToString());
		}
		
		List<Appointment> appointments = FileManager.readAppointments();
		
		for(Appointment u : appointments) {
			System.out.println(u.ToString());
		}
	}

}
