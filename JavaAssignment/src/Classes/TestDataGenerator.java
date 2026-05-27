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
		FileManager.initServicesData();
		
		// Create Users
		Manager m1 = new Manager(FileManager.getUserNextID(), "samy", "110", "s@.","123");
		FileManager.writeUser(m1);
		
		CounterStaff cs1 = new CounterStaff(FileManager.getUserNextID(), "yuyu", "110", "y@.","123");
		FileManager.writeUser(cs1);
		
		Technician t1 = new Technician(FileManager.getUserNextID(), "guan", "110", "g@.","123");
		FileManager.writeUser(t1);
		
		Customer c1 = new Customer(FileManager.getUserNextID(), "kwx", "110", "k@.","123");
		FileManager.writeUser(c1);
		
		Customer c2 = new Customer(FileManager.getUserNextID(), "kwx2", "110", "k2@.","123");
		FileManager.writeUser(c2);
		
		// Sample Data — 5 Appointments
//		new Appointment(3, 1, 3, new DateTime(2026, 4, 20, 9, 30, 58),  "ABC1234", "Normal",  150.0);
//		new Appointment(3, 1, 3, new DateTime(2026, 4, 20, 9, 30, 58),  "ABC1234", "Normal",  150.0);
//		new Appointment(3, 1, 3, new DateTime(2026, 4, 20, 9, 30, 58),  "ABC1234", "Normal",  150.0);
		
		// service
		Service service = new Service(FileManager.getServiceNextID(), 50.0, 20.0, 15.0, 28.0, 70.0, 45.0);
		FileManager.writeSerives(service);

		// customer 4 appointments — all pending
	    Appointment a3 = new Appointment(4, 1, 2, new DateTime(2026, 5, 20, 10, 0, 0), "XYZ5678", "Major");
	    FileManager.writeAppointment(a3, FileManager.readLastService().getMajorServicePrice());
	    Appointment a4 = new Appointment(4, 1, 2, new DateTime(2026, 5, 21, 11, 0, 0), "DEF9999", "Normal");
	    FileManager.writeAppointment(a4, FileManager.readLastService().getNormalServicePrice());
	    Appointment a5 = new Appointment(3, 1, 2, new DateTime(2026, 5, 22, 14, 0, 0), "GHI4321", "Major");
	    FileManager.writeAppointment(a5, FileManager.readLastService().getMajorServicePrice());

	    // customer 3 — ongoing
	    Appointment a1 = new Appointment(3, 1, 2, new DateTime(2026, 4, 23, 12, 0, 0), "JKL8888", "Normal");
	    FileManager.writeAppointment(a1, FileManager.readLastService().getNormalServicePrice());
	    a1.setStatus("Ongoing");
	    FileManager.editAppointment(a1);

	    // customer 3 — completed with feedback
	    Appointment a2 = new Appointment(3, 1, 2, new DateTime(2026, 4, 23, 15, 10, 0), "JKL8888", "Major");
	    FileManager.writeAppointment(a2, FileManager.readLastService().getNormalServicePrice());
	    a2.setStatus("Completed");
	    FileManager.editAppointment(a2);

	    Feedback fora2 = FileManager.getFeedbackByAppointmentId(a2.getAppointmentId());
	    fora2.setFeedback("Your car engine leaked alot of oil.");
	    FileManager.editFeedback(fora2);

	    // customer 3 — completed with feedback
	    Appointment coment_1 = new Appointment(3, 1, 2, new DateTime(2026, 4, 23, 15, 0, 10), "JKL8888", "Normal");
	    FileManager.writeAppointment(coment_1, FileManager.readLastService().getNormalServicePrice());
	    coment_1.setStatus("Completed");
	    FileManager.editAppointment(coment_1);

	    // ADD THESE — set ratings on the comments for a2
	    Comment CounterStaff_comment = FileManager.getCommentByAppointmentId(a2.getAppointmentId(), Comment.CounterStaff);
	    CounterStaff_comment.setRating(4);
	    CounterStaff_comment.setCommentText("Counter staff was helpful.");
	    FileManager.editComment(CounterStaff_comment);

	    Comment techComment = FileManager.getCommentByAppointmentId(a2.getAppointmentId(), Comment.Technician);
	    techComment.setRating(5);
	    techComment.setCommentText("Technician did a great job.");
	    FileManager.editComment(techComment);
	    
	    // mark some payments as paid
	    Payment p1 = FileManager.getPaymentByAppointmentId(a2.getAppointmentId());
	    p1.setPaymentDate(new DateTime(2026, 4, 24, 18, 10, 29));
	    p1.setStatus(true);  // mark as paid
	    FileManager.editPayment(p1);

	    Payment p2 = FileManager.getPaymentByAppointmentId(a1.getAppointmentId());
	    p2.setPaymentDate(new DateTime(2026, 4, 23, 16, 0, 0));
	    p2.setStatus(true);  // mark as paid
	    FileManager.editPayment(p2);
	    
	    
	    
		List<User> users = FileManager.readUsers();
		
		for(User u : users) {
			System.out.println(u.ToString() + ", Password: " + u.GetPassword());
		}
		
		List<Payment> payment = FileManager.readPayments();
		
		for(Payment p : payment) {
			System.out.println(p.ToString());
		}
		
		List<Appointment> appointments = FileManager.readAppointments();
		
		for(Appointment a : appointments) {
			System.out.println(a.ToString());
		}
		
		List<Feedback> feedbacks = FileManager.readFeedbacks();

		for(Feedback f : feedbacks) {
			System.out.println(f.ToString());
		}
		
		List<Comment> comments = FileManager.readComments();
		
		for(Comment c : comments) {
			System.out.println(c.ToString());
		}
	}

}
