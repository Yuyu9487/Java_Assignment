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
		Manager m1 = new Manager(FileManager.getUserNextID(), "Sam George", "0126786767", "sam@gmail.com","123");
		FileManager.writeUser(m1);
		
		CounterStaff cs1 = new CounterStaff(FileManager.getUserNextID(), "Yap Hao Yu", "0198184237", "yuyu@gmail.com","123");
		FileManager.writeUser(cs1);
		
		CounterStaff cs2 = new CounterStaff(FileManager.getUserNextID(), "Ayla", "0167676767", "ayla@gmail.com","123");
		FileManager.writeUser(cs2);
		
		Technician t1 = new Technician(FileManager.getUserNextID(), "Guan Wui Xuan", "0167891234", "guan@gmail.com","123");
		FileManager.writeUser(t1);
		
		Technician t2 = new Technician(FileManager.getUserNextID(), "Kevin", "0198187676", "kevin@gmail.com","123");
		FileManager.writeUser(t2);
		
		Customer c1 = new Customer(FileManager.getUserNextID(), "Kaw Wen Xuan", "0126796969", "kaw@gmail.com","123");
		FileManager.writeUser(c1);
		
		Customer c2 = new Customer(FileManager.getUserNextID(), "Jimmy Yeap", "0187278989", "jim@gmail.com","123");
		FileManager.writeUser(c2);
		
		Customer c3 = new Customer(FileManager.getUserNextID(), "Gay Lord", "0198235678", "gay@gmail.com","123");
		FileManager.writeUser(c3);
		
		Customer c4 = new Customer(FileManager.getUserNextID(), "Hell Oh Tey", "0123965769", "hello@gmail.com","123");
		FileManager.writeUser(c4);
		
		//service
		Service service = new Service(FileManager.getServiceNextID(), 50.0, 20.0, 15.0, 28.0, 70.0, 45.0);
		FileManager.writeSerives(service);

	    Appointment a3 = new Appointment(5, 1, 3, new DateTime(2026, 6, 20, 10, 0, 0), "XYZ5678", "Major");
	    FileManager.writeAppointment(a3, FileManager.readLastService().getMajorServicePrice());
	    Appointment a4 = new Appointment(5, 1, 3, new DateTime(2026, 6, 2, 11, 0, 0), "DEF9999", "Normal");
	    FileManager.writeAppointment(a4, FileManager.readLastService().getNormalServicePrice());
	    Appointment a5 = new Appointment(6, 2, 4, new DateTime(2026, 6, 7, 14, 0, 0), "GHI4321", "Major");
	    FileManager.writeAppointment(a5, FileManager.readLastService().getMajorServicePrice());
	    Appointment a6 = new Appointment(6, 2, 3, new DateTime(2026, 6, 10, 14, 0, 0), "GHI4421", "Major");
	    FileManager.writeAppointment(a6, FileManager.readLastService().getMajorServicePrice());
	    Appointment a7 = new Appointment(6, 1, 4, new DateTime(2026, 6, 14, 14, 0, 0), "GHI9321", "Major");
	    FileManager.writeAppointment(a7, FileManager.readLastService().getMajorServicePrice());

	    Appointment a1 = new Appointment(5, 1, 3, new DateTime(2026, 4, 23, 12, 0, 0), "JKL8888", "Normal");
	    FileManager.writeAppointment(a1, FileManager.readLastService().getNormalServicePrice());
	    a1.setStatus("Ongoing");
	    FileManager.editAppointment(a1);

	    Appointment a2 = new Appointment(5, 1, 3, new DateTime(2026, 4, 23, 15, 10, 0), "JKL8888", "Major");
	    FileManager.writeAppointment(a2, FileManager.readLastService().getMajorServicePrice());
	    a2.setStatus("Completed");
	    FileManager.editAppointment(a2);
	    
	    Feedback fora2 = FileManager.getFeedbackByAppointmentId(a2.getAppointmentId());
	    fora2.setFeedback("Your car engine leaked alot of oil.");
	    FileManager.editFeedback(fora2);

	    // customer 3 — completed with feedback
	    Appointment coment_1 = new Appointment(5, 1, 3, new DateTime(2026, 4, 23, 15, 0, 10), "JKL8888", "Normal");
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
	    p1.setPaymentMethod("Visa");
	    p1.setPaymentDate(new DateTime(2026, 4, 24, 18, 10, 29));
	    p1.setStatus(true);  // mark as paid
	    FileManager.editPayment(p1);

	    Payment p2 = FileManager.getPaymentByAppointmentId(a1.getAppointmentId());
	    p2.setPaymentMethod("Online Banking");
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
