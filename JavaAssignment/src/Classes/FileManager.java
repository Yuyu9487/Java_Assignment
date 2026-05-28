package Classes;
import java.awt.Image;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.event.*;

import java.io.*;
import java.util.*;

import javax.swing.*;

public abstract class FileManager {
	private static final String usersPath = "datas/users.dat";
	private static final String appointmentsPath = "datas/appointments.dat";
	private static final String paymentsPath = "datas/payments.dat";
	private static final String feedbacksPath = "datas/feedbacks.dat";
	private static final String commentsPath = "datas/comments.dat";
	private static final String servicesPath = "datas/services.dat";
	
// ----------------------- Form Function ----------------------- //
	
	public static Color changeColor(Color color, double factor) { //0.## for darker, 1.## for brighter
	    int r = (int) (color.getRed()   * factor);
	    int g = (int) (color.getGreen() * factor);
	    int b = (int) (color.getBlue()  * factor);
		return new Color(r, g, b);
	}

	public static String formatPrice(double price) {
		return "RM" + String.format("%.2f", price);
	}

	public static void addHoverEffect(JButton button, Color normal) { //default
	    Color darker  = changeColor(normal, 0.8);
	    addHoverEffect(button,normal,darker);
	}

	public static void addHoverEffect(JButton button, Color normal, Color hover ) { //custom hover color
	    button.setBackground(normal);
	    button.setFocusPainted(false);
	    button.setOpaque(true);
	    button.setBorder(BorderFactory.createLineBorder(hover));
	    button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); //hand cursor when hovering

	    button.addMouseListener(new MouseAdapter() {
	        @Override
	        public void mouseEntered(MouseEvent e) {
	            button.setBackground(hover);
	            button.setBorder(BorderFactory.createLineBorder(changeColor(hover,0.8))); //even darker border color
	        }
	        @Override
	        public void mouseExited(MouseEvent e) {
	            button.setBackground(normal);
	            button.setBorder(BorderFactory.createLineBorder(hover));
	        }
	    });
	}

	public static void addPanelEffect(JPanel panel, Color normal) { //default for panel
	    Color darker  = changeColor(normal, 0.8);
	    addPanelEffect(panel,normal,darker);
	}

	public static void addPanelEffect(JPanel panel, Color normal, Color hover) { //custom hover color
		panel.setBackground(normal);
		panel.setOpaque(true);
		panel.setBorder(BorderFactory.createLineBorder(hover));
		panel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); //hand cursor when hovering

		panel.addMouseListener(new MouseAdapter() {
	        @Override
	        public void mouseEntered(MouseEvent e) {
	        	panel.setBackground(hover);
	        	panel.setBorder(BorderFactory.createLineBorder(changeColor(hover,0.8))); //even darker border color
	        }
	        @Override
	        public void mouseExited(MouseEvent e) {
	        	panel.setBackground(normal);
	        	panel.setBorder(BorderFactory.createLineBorder(hover));
	        }
	    });
	}
	
	public static void addPasswordToggle(JPasswordField passwordField, JButton toggleButton, Color color) {
	    boolean[] passwordVisible = {false}; //array so lambda can modify

	    //hidden by default
	    passwordField.setEchoChar('•');
	    FileManager.loadButtonImages("src/Images/showPassword.png", new ImageIcon(), toggleButton);
	    FileManager.addHoverEffect(toggleButton, color);
	    toggleButton.addActionListener(e -> {
	        passwordVisible[0] = !passwordVisible[0]; //toggle

	        if (passwordVisible[0]) {
	            passwordField.setEchoChar((char) 0);  //set to be null so it show original text
	            FileManager.loadButtonImages("src/Images/hidePassword.png", new ImageIcon(), toggleButton);
	        } else {
	            passwordField.setEchoChar('•'); //hide
	            FileManager.loadButtonImages("src/Images/showPassword.png", new ImageIcon(), toggleButton);
	        }
	    });
	}

	public static void loadLabelImages(String filePath, ImageIcon imageIcon, JLabel label) {
		imageIcon = new ImageIcon(filePath); //imageIcon can be put directly in JLabel
		Image scaledImage = imageIcon.getImage(); //Convert to Image to auto resize
		scaledImage = scaledImage.getScaledInstance(label.getWidth(), label.getHeight(), Image.SCALE_SMOOTH);
		label.setIcon(new ImageIcon(scaledImage)); //convert back to imageIcon to use
	}

	public static void loadButtonImages(String filePath, ImageIcon imageIcon, JButton button) {
		imageIcon = new ImageIcon(filePath); //imageIcon can be put directly in JLabel
		Image scaledImage = imageIcon.getImage(); //Convert to Image to auto resize
		scaledImage = scaledImage.getScaledInstance(button.getWidth(), button.getHeight(), Image.SCALE_SMOOTH);
		button.setIcon(new ImageIcon(scaledImage)); //convert back to imageIcon to use
	}
	
// ----------------------- Validation Function ----------------------- //
	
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

// ----------------------- File Function ----------------------- //
	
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
	
	public static void editUser(User user) {
	    List<User> users = readUsers();
	    if (users == null) return;

	    for (int i = 0; i < users.size(); i++) {
	        if (users.get(i).GetId() == user.GetId()) {
	        	users.set(i, user);
	            break;
	        }
	    }

		writeUsersInFile(users);
	}
	
	public static void removeUser(int id) {
		List<User> users = null;
		users = readUsers();
		if(users == null) return;
		
		for (int i = 0; i < users.size(); i++) {
	        if (users.get(i).GetId() == id) {
	        	users.remove(i);
	            break;
	        }
	    }
		
		writeUsersInFile(users);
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
		
		for(int i = 0; i < users.size(); i++) {
			if(users.get(i).GetId() >= id) id = users.get(i).GetId() + 1;
		}
		
		return id;
	}
	
	public static User readUserById(int id) {
	    List<User> users = readUsers();
	    if (users == null) return null;
	    for (User u : users) {
	        if (u.GetId() == id) {
	            return u;
	        }
	    }
	    return null;
	}

	public static int getAppointmentNextID() {
		List<Appointment> appointments = null;
		appointments = readAppointments();
		int id = 0;
		
		for(int i = 0; i < appointments.size(); i++) {
			if(appointments.get(i).getAppointmentId() >= id) id = appointments.get(i).getAppointmentId() + 1;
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
	
	public static void writeAppointment(Appointment appointment, double price) {
		List<Appointment> appointments = null;
		appointments = readAppointments();
		if(appointments == null) return;
		appointments.add(appointment);

		writeAppointmentsInFile(appointments);
		FileManager.writePayment(new Payment(FileManager.getPaymentNextID(), appointment.getAppointmentId(), appointment.getCustomerId(), price));
		FileManager.writeFeedback(new Feedback(FileManager.getFeedbackNextID(),appointment.getAppointmentId(),appointment.getTechnicianId()));
		FileManager.writeComment(new Comment(FileManager.getCommentNextID(), appointment.getAppointmentId(), 0));
		FileManager.writeComment(new Comment(FileManager.getCommentNextID(), appointment.getAppointmentId(), 1));
	}
	
	public static void editAppointment(Appointment appointment) {
	    List<Appointment> appointments = readAppointments();
	    if (appointments == null) return;

	    for (int i = 0; i < appointments.size(); i++) {
	        if (appointments.get(i).getAppointmentId() == appointment.getAppointmentId()) {
	            appointments.set(i, appointment);
	            break;
	        }
	    }
	    
        writeAppointmentsInFile(appointments);
	}
	
	public static List<Appointment> readAppointmentsSortedByDate() {
	    List<Appointment> appointments = readAppointments();
	    if (appointments == null) return null;
	    Collections.sort(appointments, (a, b) -> 
	        b.getDate().getZonedDateTime().compareTo(a.getDate().getZonedDateTime())
	    );
	    return appointments;
	}
	
	public static Appointment readAppointmentById(int id) {
		List<Appointment> appointments = null;
		appointments = readAppointments();
		if(appointments != null) {
			for (Appointment a : appointments) {
				if(a.getAppointmentId() == id) {
					return a;
				}
			}
		}
		return null;
	}
	
	public static void removeAppointment(int id) {
		List<Appointment> appointments = null;
		List<Payment> payments = null;
		appointments = readAppointments();
		payments = readPayments();
		if(appointments == null) return;
		if(payments == null) return;
		
		for (int i = 0; i < appointments.size(); i++) {
	        if (appointments.get(i).getAppointmentId() == id) {
	        	for(int j = 0; j < payments.size(); j++) {
	        		if (payments.get(j).getAppointmentId() == id) {
	        			if(payments.get(j).getStatus() == false) {
	        	            appointments.remove(i);
	        				payments.remove(j);
	        				removeFeedbackByAppointmentId(appointments.get(i).getAppointmentId());
	        				removeCommentByAppointmentId(appointments.get(i).getAppointmentId());
	        				writePaymentsInFile(payments);
	        		        writeAppointmentsInFile(appointments);
	        		        return;
	        			} else {
	        		        JOptionPane.showMessageDialog(null, "The payment of appointment has been pay, can't delete!", "Payment Paid!", JOptionPane.WARNING_MESSAGE);
	        			}
		        		break;
	        		}
	        	}
	            break;
	        }
	    }
	}

	public static int getPaymentNextID() {
		List<Payment> payments = null;
		payments = readPayments();
		int id = 0;
		
		for(int i = 0; i < payments.size(); i++) {
			if(payments.get(i).getPaymentId() >= id) id = payments.get(i).getPaymentId() + 1;
		}
		
		return id;
	}
	
	public static Payment getPaymentByAppointmentId(int appointmentId) {
	    List<Payment> payments = readPayments();
	    if (payments == null) return null;
	    for (Payment p : payments) {
	        if (p.getAppointmentId() == appointmentId) {
	            return p;
	        }
	    }
	    return null;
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
	
	public static Payment readPaymentById(int id) {
		List<Payment> payments = null;
		payments = readPayments();
		if(payments != null) {
			for (Payment p : payments) {
				if(p.getAppointmentId() == id) {
					return p;
				}
			}
		}
		return null;
	}
	
	public static void writePayment(Payment payment) {
		List<Payment> payments = null;
		payments = readPayments();
		if(payments == null) return;
		payments.add(payment);
		
		writePaymentsInFile(payments);
	}
	
	public static void editPayment(Payment payment) {
	    List<Payment> payments = readPayments();
	    if (payments == null) return;
	    
	    for (int i = 0; i < payments.size(); i++) {
	        if (payments.get(i).getAppointmentId() == payment.getAppointmentId()) {
	        	payments.set(i, payment);
	            break;
	        }
	    }

        writePaymentsInFile(payments);
	}
	
	public static void removePayment(int id) {
		List<Payment> payments = null;
		payments = readPayments();
		if(payments == null) return;
		
		for(int i = 0; i < payments.size(); i++) {
			if(payments.get(i).getPaymentId() == id) {
				payments.remove(i);
				break;
			}
		}

		writePaymentsInFile(payments);
	}
	
//feedback
	public static Feedback getFeedbackByAppointmentId(int appointmentId) {
	    List<Feedback> feedbacks = readFeedbacks();
	    if (feedbacks == null) return null;
	    for (Feedback f : feedbacks) {
	        if (f.getAppointmentId() == appointmentId) {
	            return f;
	        }
	    }
	    return null;
	}
	
	public static int getFeedbackNextID() {
		List<Feedback> feedbacks = null;
		feedbacks = readFeedbacks();
		int id = 0;
		
		for(int i = 0; i < feedbacks.size(); i++) {
			if(feedbacks.get(i).getFeedbackId() >= id) id = feedbacks.get(i).getFeedbackId() + 1;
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
	
	public static void editFeedback(Feedback feedback) {
	    List<Feedback> feedbacks = readFeedbacks();
	    if (feedbacks == null) return;
	    
	    for (int i = 0; i < feedbacks.size(); i++) {
	        if (feedbacks.get(i).getFeedbackId() == feedback.getFeedbackId()) {
	        	feedbacks.set(i, feedback);
	            break;
	        }
	    }
	    
        writeFeedbacksInFile(feedbacks);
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
		
		for(int i = 0; i < feedbacks.size(); i++) {
			if(feedbacks.get(i).getFeedbackId() == id) {
				feedbacks.remove(i);
				break;
			}
		}

		writeFeedbacksInFile(feedbacks);
	}
	
	public static void removeFeedbackByAppointmentId(int id) {
		List<Feedback> feedbacks = null;
		feedbacks = readFeedbacks();
		if(feedbacks == null) return;
		
		for(int i = 0; i < feedbacks.size(); i++) {
			if(feedbacks.get(i).getAppointmentId() == id) {
				feedbacks.remove(i);
				break;
			}
		}

		writeFeedbacksInFile(feedbacks);
	}
	
//comment
	// type 0 = counterStaff, type 1 = technician
	public static Comment getCommentByAppointmentId(int appointmentId, int type) {
	    List<Comment> comments = readComments();
	    if (comments == null) return null;
	    for (Comment c : comments) {
	        if (c.getAppointmentId() == appointmentId && c.getCommentType() == type) {
	            return c;
	        }
	    }
	    return null;
	}
	
	public static int getCommentNextID() {
		List<Comment> comments = null;
		comments = readComments();
		int id = 0;
		
		for(int i = 0; i < comments.size(); i++) {
			if(comments.get(i).getCommentId() >= id) id = comments.get(i).getCommentId() + 1;
		}
		
		return id;
	}
	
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
	
	public static Comment readCommentByAppointmentId(int id) {
		List<Comment> comments = null;
		comments = readComments();
		if(comments != null) {
			for (Comment c : comments) {
				if(c.getAppointmentId() == id) {
					return c;
				}
			}
		}
		return null;
	}
	
	public static void writeComment(Comment comment) {
		List<Comment> comments = null;
		comments = readComments();
		if(comments == null) return;
		comments.add(comment);
		
		writeCommentsInFile(comments);
	}
	
	public static void editComment(Comment comment) {
	    List<Comment> comments = readComments();
	    if (comments == null) return;
	   //comment exist, editing by replacing
	    for (int i = 0; i < comments.size(); i++) {
	    	if (comments.get(i).getCommentId() == comment.getCommentId()) {
	            comments.set(i, comment);
	            break;
	        }
	    }
	    
        writeCommentsInFile(comments);
	}
	
	public static void removeComment(int commentID) {
		List<Comment> comments = null;
		comments = readComments();
		if(comments == null) return;
		
		for(int i = 0; i < comments.size(); i++) {
			if(comments.get(i).getCommentId() == commentID) {
				comments.remove(i);
				break;
			}
		}
		
		writeCommentsInFile(comments);
	}
	
	public static void removeCommentByAppointmentId(int id) {
		List<Comment> comments = null;
		comments = readComments();
		if(comments == null) return;
		
		for(int i = 0; i < comments.size(); i++) {
			if(comments.get(i).getAppointmentId() == id) {
				comments.remove(i);
				break;
			}
		}
		
		writeCommentsInFile(comments);
	}
	
	private static void writeServicesInFile(List<Service> services) {
		try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(servicesPath))){
			oos.writeObject(services);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static void initServicesData(){
		writeServicesInFile(new ArrayList<Service>());
	}
	
	public static List<Service> readServices(){
		List<Service> services = null;
		
		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(servicesPath))){
			Object object = ois.readObject();
			services = (List<Service>) object;
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return services;
	}
	
	public static void writeSerives(Service service) {
		List<Service> services = null;
		services = readServices();
		if(services == null) return;
		services.add(service);
		
		writeServicesInFile(services);
	}
	
	public static void removeSerive(int id) {
		List<Service> services = null;
		services = readServices();
		if(services == null) return;
		
		for (int i = 0; i < services.size(); i++) {
	        if (services.get(i).getId() == id) {
	        	services.remove(i);
	            break;
	        }
	    }
		
		writeServicesInFile(services);
	}
	
	public static int getServiceNextID() {
		List<Service> services = null;
		services = readServices();
		int id = 0;
		
		for(int i = 0; i < services.size(); i++) {
			if(services.get(i).getId() >= id) id = services.get(i).getId() + 1;
		}
		
		return id;
	}
	
	public static Service readLastService(){
		List<Service> services = null;
		
		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(servicesPath))){
			Object object = ois.readObject();
			services = (List<Service>) object;
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return services == null ? null : services.getLast();
	}
}
