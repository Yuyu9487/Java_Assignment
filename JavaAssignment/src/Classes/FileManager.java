package Classes;
import java.io.*;
import java.util.*;

import javax.swing.JOptionPane;

public abstract class FileManager {
	private static final String usersPath = "datas/users.dat";
	private static final String appointmentsPath = "datas/appointments.dat";
	private static final String paymentsPath = "datas/payments.dat";
	private static final String feedbacksPath = "datas/feedbacks.dat";
	private static final String commentsPath = "datas/comments.dat";
	
	private static void writeUsersInFile(List<User> users) {
		try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(usersPath))){
			oos.writeObject(users);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static void initUsersData(){
		writeUsersInFile(new ArrayList<User>());
	}
	
	public static List<User> readUsers(){
		List<User> users = null;
		
		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(usersPath))){
			Object object = ois.readObject();
	        users = (List<User>) object;
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return users;
	}
	
	public static void writeUser(User user) {
		List<User> users = null;
		users = readUsers();
		if(users == null) return;
		users.add(user);
		
		writeUsersInFile(users);
	}
	
	public static void removeUser(int id) {
		List<User> users = null;
		users = readUsers();
		if(users == null) return;
		
		for(int i = 0; i < users.size(); i++) {
			if(users.get(i).GetId() == id) {
				users.remove(i);
				break;
			}
		}
		
		writeUsersInFile(users);
	}
	
	public static Boolean checkRepeatingEmail(String email) {
		List<User> users = FileManager.readUsers();
		for(User u : users) {
			if (u.GetEmail().equals(email)) {
				JOptionPane.showMessageDialog(null, "Email is already in use!", "Failed!", 2);
				return false;
			}
		}
		return true;
	}
	
	public static Boolean checkRepeatingEmailOtherThanUser(User editingUser, String newEmail) {
		List<User> users = FileManager.readUsers();
		for(User u : users) {
			if (u.GetEmail().equals(newEmail) && u.GetId() != (editingUser.GetId())) {
				JOptionPane.showMessageDialog(null, "Email is already in use!", "Failed!", 2);
				return false;
			}
		}
		return true;
	}
	
	public static Boolean checkValidName(String name) {
		if (name.isBlank()){
			JOptionPane.showMessageDialog(null, "Please enter name!", "Failed!", 2);
			return false;
		}
		else {return true;}
	}
	public static Boolean checkValidEmail(String email) {
		if (email.isBlank() || !email.contains("@") || !email.contains(".")){
			JOptionPane.showMessageDialog(null, "Please enter a valid email format containing @ and .", "Failed!", 2);
			return false;
		}
		else {return true;}
	}
	
	public static Boolean checkValidPassword(String password) {
		if (password.isBlank()){
			JOptionPane.showMessageDialog(null, "Passwords can't be empty!", "Failed!", 2);
			return false;
		}
		else {return true;}
	}
	
	public static Boolean checkSamePassword(String Password1, String Password2) {
		if (Password1.isBlank() || Password2.isBlank() || !Password1.equals(Password2)){
			JOptionPane.showMessageDialog(null, "Passwords must be the same and can't be empty!", "Failed!", 2);
			return false;
		}
		else {return true;}
	}
	
	public static Boolean checkValidContact(String contact) {
		if (contact.isBlank() || !contact.matches("\\d+")){
			JOptionPane.showMessageDialog(null, "Contact number must only contains digits.", "Failed!", 2);
			return false;
		}
		else {return true;}
	}
	
	public static User login(String email, String password) {
		List<User> users = FileManager.readUsers();
		for(User u : users) {
			if (u.GetEmail().equals(email)) {
				if (u.GetPassword().equals(password)) {
					
					return u;
				}
				else {
					JOptionPane.showMessageDialog(null, "Password is incorrect!", "Login Failed!", 2);
					return null;
				}
			}
		}
		JOptionPane.showMessageDialog(null, "User doesn't exist!", "Login Failed!", 2);
		return null;
		
	}
	
	public static int getUserNextID() {
		List<User> users = null;
		users = readUsers();
		int id = 0;
		
		while(id < 100000) {
			boolean foundID = false;
			for(int i = 0; i < users.size(); i++) {
				if(users.get(i).GetId() == id) {
					foundID = true;
					break;
				}
			}
			if(!foundID) break;
			id ++;
		}
		
		return id;
	}
	
	public static int getPaymentNextID() {
		List<Payment> payments = null;
		payments = readPayments();
		int id = 0;
		
		while(id < 100000) {
			boolean foundID = false;
			for(int i = 0; i < payments.size(); i++) {
				if(payments.get(i).GetPaymentId() == id) {
					foundID = true;
					break;
				}
			}
			if(!foundID) break;
			id ++;
		}
		return id;
	}
	
	public static int getAppointmentNextID() {
		List<Appointment> appointments = null;
		appointments = readAppointments();
		int id = 0;
		
		while(id < 100000) {
			boolean foundID = false;
			for(int i = 0; i < appointments.size(); i++) {
				if(appointments.get(i).GetAppointmentId() == id) {
					foundID = true;
					break;
				}
			}
			if(!foundID) break;
			id ++;
		}
		
		return id;
	}

	
	private static void writeAppointmentsInFile(List<Appointment> appointments) {
		try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(appointmentsPath))){
			oos.writeObject(appointments);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static void initAppointmentsData(){
		writeAppointmentsInFile(new ArrayList<Appointment>());
	}
	
	public static List<Appointment> readAppointments(){
		List<Appointment> appointments = null;
		
		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(appointmentsPath))){
			Object object = ois.readObject();
			appointments = (List<Appointment>) object;
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return appointments;
	}
	
	public static void writeAppointment(Appointment appointment) {
		List<Appointment> appointments = null;
		appointments = readAppointments();
		if(appointments == null) return;
		appointments.add(appointment);

		writeAppointmentsInFile(appointments);
	}
	
	public static void writeOrEditAppointment(Appointment appointment) {
	    List<Appointment> appointments = readAppointments();
	    if (appointments == null) return;

	    for (int i = 0; i < appointments.size(); i++) {
	        if (appointments.get(i).GetAppointmentId() == appointment.GetAppointmentId()) {
	            appointments.set(i, appointment);
	            writeAppointmentsInFile(appointments);
	            return;
	        }
	    }
	    appointments.add(appointment);
	    writeAppointmentsInFile(appointments);
	}
	
	public static Appointment readAppointmentById(int id) {
		List<Appointment> appointments = null;
		appointments = readAppointments();
		if(appointments != null) {
			for (Appointment a : appointments) {
				if(a.GetAppointmentId() == id) {
					return a;
				}
			}
		}
		return null;
	}
	
	public static void removeAppointment(int id) {
		List<Appointment> appointments = null;
		appointments = readAppointments();
		if(appointments == null) return;
		
//		for(int i = 0; i < appointments.size(); i++) {
//			if(appointments.get(i).GetId() == id) {
//				appointments.remove(i);
//				break;
//			}
//		}

		writeAppointmentsInFile(appointments);
	}
	
	private static void writePaymentsInFile(List<Payment> payments) {
		try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(paymentsPath))){
			oos.writeObject(payments);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static void initPaymentsData(){
		writePaymentsInFile(new ArrayList<Payment>());
	}
	
	public static List<Payment> readPayments(){
		List<Payment> payments = null;
		
		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(paymentsPath))){
			Object object = ois.readObject();
			payments = (List<Payment>) object;
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return payments;
	}
	
	public static void writePayment(Payment payment) {
		List<Payment> payments = null;
		payments = readPayments();
		if(payments == null) return;
		payments.add(payment);
		
		writePaymentsInFile(payments);
	}
	
	public static void writeOrEditPayment(Payment payment) {
	    List<Payment> payments = readPayments();
	    if (payments == null) return;
	   //check payment exist, editing by replacing
	    for (int i = 0; i < payments.size(); i++) {
	    	Payment p = payments.get(i);
	    	if (p.GetPaymentId() == payment.GetPaymentId()) {
	    		payments.set(i, payment);
	            writePaymentsInFile(payments);
	            return;
	        }
	    }
	    // write payment if not exist
	    payments.add(payment);
	    writePaymentsInFile(payments);
	}
	
	public static void removePayment(int id) {
		List<Payment> payments = null;
		payments = readPayments();
		if(payments == null) return;
		
//		for(int i = 0; i < payments.size(); i++) {
//			if(payments.get(i).GetId() == id) {
//				payments.remove(i);
//				break;
//			}
//		}

		writePaymentsInFile(payments);
	}
	
	public static int getFeedbackNextID() {
		List<Feedback> feedbacks = null;
		feedbacks = readFeedbacks();
		int id = 0;
		
		while(id < 100000) {
			boolean foundID = false;
			for(int i = 0; i < feedbacks.size(); i++) {
				if(feedbacks.get(i).getFeedbackId() == id) {
					foundID = true;
					break;
				}
			}
			if(!foundID) break;
			id ++;
		}
		return id;
	}
	
	private static void writeFeedbacksInFile(List<Feedback> feedbacks) {
		try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(feedbacksPath))){
			oos.writeObject(feedbacks);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static void initFeedbacksData(){
		writeFeedbacksInFile(new ArrayList<Feedback>());
	}
	
	public static List<Feedback> readFeedbacks(){
		List<Feedback> feedbacks = null;
		
		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(feedbacksPath))){
			Object object = ois.readObject();
			feedbacks = (List<Feedback>) object;
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return feedbacks;
	}
	
	public static void writeFeedback(Feedback feedback) {
		List<Feedback> feedbacks = null;
		feedbacks = readFeedbacks();
		if(feedbacks == null) return;
		feedbacks.add(feedback);
		
		writeFeedbacksInFile(feedbacks);
	}
	
	public static void removeFeedback(int id) {
		List<Feedback> feedbacks = null;
		feedbacks = readFeedbacks();
		if(feedbacks == null) return;
		
//		for(int i = 0; i < feedbacks.size(); i++) {
//			if(feedbacks.get(i).GetId() == id) {
//				feedbacks.remove(i);
//				break;
//			}
//		}
		
		writeFeedbacksInFile(feedbacks);
	}

	
//comment
	private static void writeCommentsInFile(List<Comment> comments) {
		try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(commentsPath))){
			oos.writeObject(comments);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static void initCommentsData(){
		writeCommentsInFile(new ArrayList<Comment>());
	}
	
	public static List<Comment> readComments(){
		List<Comment> comments = null;
		
		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(commentsPath))){
			Object object = ois.readObject();
			comments = (List<Comment>) object;
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return comments;
	}
	
	public static void writeComment(Comment comment) {
		List<Comment> comments = null;
		comments = readComments();
		if(comments == null) return;
		comments.add(comment);
		
		writeCommentsInFile(comments);
	}
	
	public static void writeOrEditComment(Comment comment) {
	    List<Comment> comments = readComments();
	    if (comments == null) return;
	   //comment exist, editing by replacing
	    for (int i = 0; i < comments.size(); i++) {
	    	Comment c = comments.get(i);
	    	if (c.getAppointmentId() == comment.getAppointmentId() && c.getCommentType() == comment.getCommentType()) {
	            comments.set(i, comment);
	            writeCommentsInFile(comments);
	            return;
	        }
	    }
	    // write comment if not exist
	    comments.add(comment);
	    writeCommentsInFile(comments);
	}
	
	public static void removeComment(int appointmentId, int type) {
		List<Comment> comments = null;
		comments = readComments();
		if(comments == null) return;
		
		for(int i = 0; i < comments.size(); i++) {
			if(comments.get(i).getAppointmentId() == appointmentId && comments.get(i).getCommentType() == type) {
				comments.remove(i);
				break;
			}
		}
		
		writeCommentsInFile(comments);
	}

}
