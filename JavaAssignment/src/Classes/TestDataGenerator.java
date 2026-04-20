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
		
		Payment p1 = new Payment(FileManager.getPaymentNextID(),0,c1, true, 100, new DateTime(), "Card");
		FileManager.writePayment(p1);
		
		Payment p2 = new Payment(FileManager.getPaymentNextID(),1,c1, 100);
		FileManager.writePayment(p2);
		
		Payment p3 = new Payment(FileManager.getPaymentNextID(),2,c2, 100);
		FileManager.writePayment(p3);
		
		Feedback f1 = new Feedback(FileManager.getFeedbackNextID(), 0, t1, "Testing");
		FileManager.writeFeedback(f1);
		
		Feedback f2 = new Feedback(FileManager.getFeedbackNextID(), 1, t1);
		FileManager.writeFeedback(f2);
		
		Feedback f3 = new Feedback(FileManager.getFeedbackNextID(), 2, t1, "Testing");
		FileManager.writeFeedback(f3);
		
		Comment cm1 = new Comment(0, Comment.CounterStaff,"Yeaaaaaaa");
		FileManager.writeComment(cm1);
		Comment cm2 = new Comment(0, Comment.Technician,"Testing");
		FileManager.writeComment(cm2);
		Comment cm3 = new Comment(1, Comment.CounterStaff);
		FileManager.writeComment(cm3);
		Comment cm4 = new Comment(1, Comment.Technician,"Testing");
		FileManager.writeComment(cm4);
		Comment cm5 = new Comment(2, Comment.CounterStaff);
		FileManager.writeComment(cm5);
		Comment cm6 = new Comment(2, Comment.Technician,"Testing");
		FileManager.writeComment(cm6);
		
		Appointment a1 = new Appointment(
			    FileManager.getAppointmentNextID(),
			    c1,
			    cs1,
			    t1,
			    p1,
			    new DateTime(),
			    "ABC1234",
			    "Repair",
			    "Pending",
			    f1,
			    cm1,
			    cm2
			);
		FileManager.writeAppointment(a1);

		Appointment a2 = new Appointment(
			    FileManager.getAppointmentNextID(),
			    c1,
			    cs1,
			    t1,
			    p2,
			    new DateTime(),
			    "ABC69",
			    "Repair",
			    "Completed",
			    f2,
			    cm3,
			    cm4
			);
		FileManager.writeAppointment(a2);
		
		Appointment a3 = new Appointment(
			    FileManager.getAppointmentNextID(),
			    c2,
			    cs1,
			    t1,
			    p3,
			    new DateTime(),
			    "ABC67",
			    "Repair",
			    "Completed",
			    f3,
			    cm5,
			    cm6
			);
		FileManager.writeAppointment(a3);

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
