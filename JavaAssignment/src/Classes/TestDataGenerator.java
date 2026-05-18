package Classes;
import java.io.Serializable;
import java.util.*;

public class TestDataGenerator  implements Serializable{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FileManager.initUsersData();
		FileManager.initPaymentsData();
		FileManager.initAppointmentsData();
		FileManager.initFeedbacksData();
		FileManager.initCommentsData();
		Manager m1 = new Manager(FileManager.getUserNextID(), "samy", "110", User.Manager, "s@.","123");
		FileManager.writeUser(m1);
		
		CounterStaff cs1 = new CounterStaff(FileManager.getUserNextID(), "yuyu", "110", User.CounterStaff, "y@.","123");
		FileManager.writeUser(cs1);
		
		Technician t1 = new Technician(FileManager.getUserNextID(), "guan", "110", User.Technician, "g@.","123");
		FileManager.writeUser(t1);
		
		Customer c1 = new Customer(FileManager.getUserNextID(), "kwx", "110", User.Customer, "k@.","123");
		FileManager.writeUser(c1);
		
		Customer c2 = new Customer(FileManager.getUserNextID(), "kwx2", "110", User.Customer, "k2@.","123");
		FileManager.writeUser(c2);
		
		// Sample Data — 5 Appointments
//		new Appointment(3, 1, 3, new DateTime(2026, 4, 20, 9, 30, 58),  "ABC1234", "Normal",  150.0);
//		new Appointment(3, 1, 3, new DateTime(2026, 4, 20, 9, 30, 58),  "ABC1234", "Normal",  150.0);
//		new Appointment(3, 1, 3, new DateTime(2026, 4, 20, 9, 30, 58),  "ABC1234", "Normal",  150.0);

		// customer 4 appointments — all pending
	    Appointment a3 = new Appointment(4, 1, 2, new DateTime(2026, 5, 20, 10, 0, 2), "XYZ5678", "Major");
	    FileManager.writeAppointment(a3, 200.0);
	    Appointment a4 = new Appointment(4, 1, 2, new DateTime(2026, 5, 21, 11, 0, 7), "DEF9999", "Normal");
	    FileManager.writeAppointment(a4, 200.0);
	    Appointment a5 = new Appointment(3, 1, 2, new DateTime(2026, 5, 22, 14, 0, 9), "GHI4321", "Major");
	    FileManager.writeAppointment(a5, 200.0);

	    // customer 3 — ongoing
	    Appointment a1 = new Appointment(3, 1, 2, new DateTime(2026, 4, 23, 15, 0, 10), "JKL8888", "Normal");
	    FileManager.writeAppointment(a1, 150.0);
	    a1.setStatus("Ongoing");
	    FileManager.editAppointment(a1);

	    // customer 3 — completed with feedback
	    Appointment a2 = new Appointment(3, 1, 2, new DateTime(2026, 4, 23, 15, 0, 10), "JKL8888", "Normal");
	    FileManager.writeAppointment(a2, 150.0);
	    a2.setStatus("Completed");
	    FileManager.editAppointment(a2);

	    Feedback fora2 = FileManager.getFeedbackByAppointmentId(a2.getAppointmentId());
	    fora2.setFeedback("Your car engine leaked alot of oil.");
	    FileManager.editFeedback(fora2);

		List<User> users = FileManager.readUsers();
		
		for(User u : users) {
			System.out.println(u.ToString() + ", Password: " + u.GetPassword());
		}
		
		List<Payment> payment = FileManager.readPayments();
		
		for(Payment u : payment) {
			System.out.println(u.ToString());
		}
		
		List<Appointment> appointments = FileManager.readAppointments();
		
		for(Appointment u : appointments) {
			System.out.println(u.ToString());
		}
		
		List<Feedback> feedbacks = FileManager.readFeedbacks();

		for(Feedback u : feedbacks) {
			System.out.println(u.ToString());
		}
		
		List<Comment> comments = FileManager.readComments();
		
		for(Comment u : comments) {
			System.out.println(u.ToString());
		}
	}

}
