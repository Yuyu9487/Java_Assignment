package Forms;
import Classes.*;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;

import java.util.*;
import java.util.List;

public class CustomerPanel  extends JPanel {
	final int WIDTH = 1000;
	final int HEIGHT = 750;
	final Font DEFAULT_FONT = new Font("Serif", Font.PLAIN, 15);
	final Font TITLE_FONT = new Font("Serif", Font.PLAIN, 30);
	final Font SMALL_FONT = new Font("Serif", Font.BOLD, 12);
	
	private JLabel profileTitle;
	
	private JPanel activePanel = null;
	// Menu
	private JPanel menuPanel;
	private JButton profileButton;
	private JButton appointmentButton;
	private JButton paymentButton;
	private JButton logoutButton;
	// Profile
	private JPanel profilePanel;
	private JLabel profileTitleLabel;
	private JLabel profileDescriptionLabel;
	private JLabel profileNameLabel;
	private JLabel profileEmailLabel;
	private JLabel profileContactLabel;
	private JLabel profilePasswordLabel1;
	private JLabel profilePasswordLabel2;
	
	private JTextField profileTbName;
	private JTextField profileTbEmail;
	private JTextField profileTbContact;
	private JTextField profileTbPassword1;
	private JTextField profileTbPassword2;
	
	private JButton profileEditButton;
	private JButton profileSaveButton;
	private JButton profileCancelButton;
	private JButton profileChangePasswordButton;
	private JButton profileChangePasswordSaveButton;
	private JButton profileChangePasswordCancelButton;
	
	// Appointment
	private JPanel appointmentPanel;
	private JLabel appointmentTitleLabel;
	private JLabel appointmentDescriptionLabel1;
	private JLabel appointmentDescriptionLabel2;
	
	private JComboBox<String> appointmentFilter1;
	private JComboBox<String> appointmentFilter2;
	
	private JButton appointmentMakePayment;
	private JButton appointmentMakeCounterStaffComment;
	private JButton appointmentMakeTechicianComment;
	private JButton appointmentViewFeedback;
	
	private JTable appointmentTable;
	
	// View Feedback
	private JPanel feedbackPanel;
	private JLabel feedbackTitleLabel;
	private JLabel feedbackDescriptionLabel;
	private JLabel feedbackNumberPlate;
	private JLabel feedbackTextLabel;
	private JTextArea feedbackText;
	
	private JButton feedbackClose;
	
	// Make Comment for CounterStaff
	private JPanel commentPanel;
	private JLabel commentTitleLabel;
	private JLabel commentDescriptionLabel;
	private JLabel commentName;
	private JLabel commentEmail;
	private JLabel commentContact;
	private JLabel commentTextLabel;
	private JTextArea commentText;
	
	private JButton commentSave;
	private JButton commentClose;
	
	private int commentType;
	
	// Make Payment
	private JPanel makePaymentPanel;
	private JLabel makePaymentTitleLabel;
	private JLabel makePaymentDescriptionLabel;
	private JLabel makePaymentAppointmentId;
	private JLabel makePaymentDate;
	private JLabel makePaymentTime;
	private JLabel makePaymentNumberPlate;
	private JLabel makePaymentPrice;
	private JLabel makePaymentMethod;
	
	private JComboBox<String> makePaymentMethodCb;
	private JButton makePaymentSave;
	private JButton makePaymentClose;
	private JTable paymentTable;

	
	
	// Payment 
	private JPanel paymentPanel;
	private JLabel paymentTitleLabel;
	private JLabel paymentDescriptionLabel;
	
	public CustomerPanel(User customer) {
		JFrame window = new JFrame();
		window.setTitle("Customer");
		window.setSize(1000, 750);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		window.setLayout(null);
		
		this.setSize(WIDTH, HEIGHT);
		this.setLayout(null);
		initializeComponents(customer);
		window.add(this);
		window.setVisible(true);
		
	}
	
	public void changeActivePanel(JPanel clickedPanel) {
		if (activePanel == clickedPanel && activePanel.isVisible() == true) {
			activePanel.setVisible(false);
		}
		else if (activePanel != null) {
			activePanel.setVisible(false);
			activePanel = clickedPanel;
			activePanel.setVisible(true);
		}
		else {
			activePanel = clickedPanel;
			activePanel.setVisible(true);
		}
	}
	
	public static void main(String[] args) {
		
	}
	
	private void initializeComponents(User customer) {
		profileTitle = new JLabel("Profile Picture here");
		profileTitle.setLocation(20, 20);
		profileTitle.setSize(150, 150);
		this.add(profileTitle);
		
		// Panels
		
		menuPanel = new JPanel();
		menuPanel.setLocation(20, 190);
		menuPanel.setSize(150, 500);
		menuPanel.setBackground(Color.lightGray);
		menuPanel.setLayout(null);
		this.add(menuPanel);
		
		profilePanel = new JPanel();
		profilePanel.setLocation(190, 20);
		profilePanel.setSize(780, 670);
		profilePanel.setBackground(Color.lightGray);
		profilePanel.setLayout(null);
		profilePanel.setVisible(false);
		this.add(profilePanel);
		
		feedbackPanel = new JPanel();
		feedbackPanel.setLocation(190, 20);
		feedbackPanel.setSize(780, 670);
		feedbackPanel.setBackground(Color.lightGray);
		feedbackPanel.setLayout(null);
		feedbackPanel.setVisible(false);
		this.add(feedbackPanel);
		
		commentPanel = new JPanel();
		commentPanel.setLocation(190, 20);
		commentPanel.setSize(780, 670);
		commentPanel.setBackground(Color.lightGray);
		commentPanel.setLayout(null);
		commentPanel.setVisible(false);
		this.add(commentPanel);
		
		makePaymentPanel = new JPanel();
		makePaymentPanel.setLocation(190, 20);
		makePaymentPanel.setSize(780, 670);
		makePaymentPanel.setBackground(Color.lightGray);
		makePaymentPanel.setLayout(null);
		makePaymentPanel.setVisible(false);
		this.add(makePaymentPanel);
		
		appointmentPanel = new JPanel();
		appointmentPanel.setLocation(190, 20);
		appointmentPanel.setSize(780, 670);
		appointmentPanel.setBackground(Color.lightGray);
		appointmentPanel.setLayout(null);
		appointmentPanel.setVisible(false);
		this.add(appointmentPanel);
		
		paymentPanel = new JPanel();
		paymentPanel.setLocation(190, 20);
		paymentPanel.setSize(780, 670);
		paymentPanel.setBackground(Color.lightGray);
		paymentPanel.setLayout(null);
		paymentPanel.setVisible(false);
		this.add(paymentPanel);
		
		// Menu Panel Components
		
		profileButton = new JButton("Profile");
		profileButton.setLocation(20, 20);
		profileButton.setSize(110, 50);
		profileButton.addActionListener(e -> {
			changeActivePanel(profilePanel);
		});
		menuPanel.add(profileButton);
		
		appointmentButton = new JButton("Appointments");
		appointmentButton.setLocation(20, 90);
		appointmentButton.setSize(110, 50);
		appointmentButton.setFont(SMALL_FONT);
		appointmentButton.addActionListener(e -> {
			changeActivePanel(appointmentPanel);
		});
		menuPanel.add(appointmentButton);
		
		paymentButton = new JButton("Payment");
		paymentButton.setLocation(20, 160);
		paymentButton.setSize(110, 50);
		paymentButton.addActionListener(e -> {
			changeActivePanel(paymentPanel);
		});
		menuPanel.add(paymentButton);
		
		logoutButton = new JButton("Logout");
		logoutButton.setLocation(20, 420);
		logoutButton.setSize(110, 50);
		logoutButton.addActionListener(e -> {
			if (JOptionPane.showConfirmDialog(null, "Do you want to Logout?","Logout?",2) == 0){
				JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
				frame.dispose();
				new HomePanel();
			}
		});
		menuPanel.add(logoutButton);
		initializeComponentsProfile(customer);
		initializeComponentsPayment(customer);
		initializeComponentsAppointment(customer);
	}
		// Profile Panel Components
	private void initializeComponentsProfile(User customer) {
		profileTitleLabel = new JLabel("Profile");
		profileTitleLabel.setLocation(20,0);
		profileTitleLabel.setSize(200,50);
		profileTitleLabel.setFont(TITLE_FONT);
		profileTitleLabel.setVisible(true);
		profilePanel.add(profileTitleLabel);
		
		profileDescriptionLabel = new JLabel("Edit Profile");
		profileDescriptionLabel.setLocation(20, 30);
		profileDescriptionLabel.setSize(200, 50);
		profileDescriptionLabel.setFont(DEFAULT_FONT);
		profileDescriptionLabel.setVisible(true);
		profilePanel.add(profileDescriptionLabel);
		
		profileNameLabel = new JLabel("Name :");
		profileNameLabel.setLocation(20, 70);
		profileNameLabel.setSize(200, 50);
		profileNameLabel.setFont(DEFAULT_FONT);
		profileNameLabel.setVisible(true);
		profilePanel.add(profileNameLabel);
		
		profileTbName = new JTextField();
		profileTbName.setSize(740, 30);
		profileTbName.setLocation(20, 110);
		profileTbName.setFont(DEFAULT_FONT);
		profileTbName.setEditable(false);
		profileTbName.setVisible(true);
		profilePanel.add(profileTbName);
		
		profileEmailLabel = new JLabel("Email :");
		profileEmailLabel.setLocation(20, 150);
		profileEmailLabel.setSize(200, 50);
		profileEmailLabel.setFont(DEFAULT_FONT);
		profileEmailLabel.setVisible(true);
		profilePanel.add(profileEmailLabel);
		
		profileTbEmail = new JTextField();
		profileTbEmail.setSize(740, 30);
		profileTbEmail.setLocation(20, 190);
		profileTbEmail.setFont(DEFAULT_FONT);
		profileTbEmail.setEditable(false);
		profileTbEmail.setVisible(true);
		profilePanel.add(profileTbEmail);
		
		profileContactLabel = new JLabel("Contact :");
		profileContactLabel.setLocation(20, 230);
		profileContactLabel.setSize(200, 50);
		profileContactLabel.setFont(DEFAULT_FONT);
		profileContactLabel.setVisible(true);
		profilePanel.add(profileContactLabel);
		
		profileTbContact = new JTextField();
		profileTbContact.setSize(740, 30);
		profileTbContact.setLocation(20, 270);
		profileTbContact.setFont(DEFAULT_FONT);
		profileTbContact.setEditable(false);
		profileTbContact.setVisible(true);
		profilePanel.add(profileTbContact);
		
		profileEditButton = new JButton("Edit");
		profileEditButton.setSize(120,50);
		profileEditButton.setLocation(640, 350);
		profileEditButton.setFont(DEFAULT_FONT);
		profileEditButton.setVisible(true);
		profileEditButton.addActionListener(e ->{
			profileTbName.setEditable(true);
			profileTbEmail.setEditable(true);
			profileTbContact.setEditable(true);
			profileSaveButton.setVisible(true);
			profileCancelButton.setVisible(true);
			profileEditButton.setVisible(false);
			profileChangePasswordButton.setVisible(false);
		});
		profilePanel.add(profileEditButton);
		
		profileSaveButton = new JButton("Save");
		profileSaveButton.setSize(120, 50);
		profileSaveButton.setLocation(500, 350);
		profileSaveButton.setFont(DEFAULT_FONT);
		profileSaveButton.setVisible(false);
		profileSaveButton.addActionListener(e ->{
			if (!FileManager.checkValidName(profileTbName.getText())) {return;}
			else if (!FileManager.checkValidEmail(profileTbEmail.getText())) {return;}
			else if (!FileManager.checkValidContact(profileTbContact.getText())) {return;}
			else if (!FileManager.checkRepeatingEmailOtherThanUser(customer,profileTbEmail.getText())) {return;}
			else {
				FileManager.removeUser(customer.GetId());
				customer.SetName(profileTbName.getText());
				customer.SetContact(profileTbContact.getText());
				customer.SetEmail(profileTbEmail.getText());
				FileManager.writeUser(customer);
				JOptionPane.showMessageDialog(null, "Profile Changed Successfully!", "Success!", 1);
				profileTbName.setEditable(false);
				profileTbEmail.setEditable(false);
				profileTbContact.setEditable(false);
				profileSaveButton.setVisible(false);
				profileCancelButton.setVisible(false);
				profileEditButton.setVisible(true);
				profileChangePasswordButton.setVisible(true);
			}
		});
		profilePanel.add(profileSaveButton);
		
		profileCancelButton = new JButton("Cancel");
		profileCancelButton.setSize(120, 50);
		profileCancelButton.setLocation(640, 350);
		profileCancelButton.setFont(DEFAULT_FONT);
		profileCancelButton.setVisible(false);
		profileCancelButton.addActionListener(e ->{
			profileTbName.setEditable(false);
			profileTbEmail.setEditable(false);
			profileTbContact.setEditable(false);
			profileSaveButton.setVisible(false);
			profileCancelButton.setVisible(false);
			profileEditButton.setVisible(true);
			profileChangePasswordButton.setVisible(true);
			loadProfileInfo(customer);
		});
		profilePanel.add(profileCancelButton);
		
		profileChangePasswordButton = new JButton("<html><center>Change Password</center></html>");
		profileChangePasswordButton.setSize(120, 50);
		profileChangePasswordButton.setLocation(500, 350);
		profileChangePasswordButton.setFont(DEFAULT_FONT);
		profileChangePasswordButton.setVisible(true);
		profileChangePasswordButton.addActionListener(e ->{
			profileNameLabel.setVisible(false);
			profileEmailLabel.setVisible(false);
			profileContactLabel.setVisible(false);
			profileTbName.setVisible(false);
			profileTbEmail.setVisible(false);
			profileTbContact.setVisible(false);
			profileSaveButton.setVisible(false);
			profileCancelButton.setVisible(false);
			profileEditButton.setVisible(false);
			profileChangePasswordButton.setVisible(false);
			profilePasswordLabel1.setVisible(true);
			profilePasswordLabel2.setVisible(true);
			profileTbPassword1.setVisible(true);
			profileTbPassword2.setVisible(true);
			profileChangePasswordSaveButton.setVisible(true);
			profileChangePasswordCancelButton.setVisible(true);
		});
		profilePanel.add(profileChangePasswordButton);
		
		profilePasswordLabel1 = new JLabel("New Password :");
		profilePasswordLabel1.setLocation(20, 70);
		profilePasswordLabel1.setSize(200, 50);
		profilePasswordLabel1.setFont(DEFAULT_FONT);
		profilePasswordLabel1.setVisible(false);
		profilePanel.add(profilePasswordLabel1);
		
		profileTbPassword1 = new JTextField();
		profileTbPassword1.setSize(740, 30);
		profileTbPassword1.setLocation(20, 110);
		profileTbPassword1.setFont(DEFAULT_FONT);
		profileTbPassword1.setVisible(false);
		profilePanel.add(profileTbPassword1);
		
		profilePasswordLabel2 = new JLabel("Confirm New Password:");
		profilePasswordLabel2.setLocation(20, 150);
		profilePasswordLabel2.setSize(200, 50);
		profilePasswordLabel2.setFont(DEFAULT_FONT);
		profilePasswordLabel2.setVisible(false);
		profilePanel.add(profilePasswordLabel2);
		
		profileTbPassword2 = new JTextField();
		profileTbPassword2.setSize(740, 30);
		profileTbPassword2.setLocation(20, 190);
		profileTbPassword2.setFont(DEFAULT_FONT);
		profileTbPassword2.setVisible(false);
		profilePanel.add(profileTbPassword2);
		
		profileChangePasswordSaveButton = new JButton("<html><center>Save Password</center></html>");
		profileChangePasswordSaveButton.setSize(120, 50);
		profileChangePasswordSaveButton.setLocation(500, 350);
		profileChangePasswordSaveButton.setFont(DEFAULT_FONT);
		profileChangePasswordSaveButton.setVisible(false);
		profileChangePasswordSaveButton.addActionListener(e ->{
			if (!FileManager.checkSamePassword(profileTbPassword1.getText(), profileTbPassword2.getText())){return;}
			else {
				if (JOptionPane.showConfirmDialog(null, "Are you sure you want to change password?", "Change Password?", 2) ==0) {
					FileManager.removeUser(customer.GetId());
					customer.SetPassword(profileTbPassword1.getText());
					FileManager.writeUser(customer);
					JOptionPane.showMessageDialog(null, "Passwords Changed Successfully!", "Success!", 1);
				}
				profileNameLabel.setVisible(true);
				profileEmailLabel.setVisible(true);
				profileContactLabel.setVisible(true);
				profileTbName.setVisible(true);
				profileTbEmail.setVisible(true);
				profileTbContact.setVisible(true);
				profileSaveButton.setVisible(false);
				profileCancelButton.setVisible(false);
				profileEditButton.setVisible(true);
				profileChangePasswordButton.setVisible(true);
				profilePasswordLabel1.setVisible(false);
				profilePasswordLabel2.setVisible(false);
				profileTbPassword1.setVisible(false);
				profileTbPassword2.setVisible(false);
				profileChangePasswordSaveButton.setVisible(false);
				profileChangePasswordCancelButton.setVisible(false);
				profileTbPassword1.setText(null);
				profileTbPassword2.setText(null);
			}
			
		});
		profilePanel.add(profileChangePasswordSaveButton);
		
		profileChangePasswordCancelButton = new JButton("Cancel");
		profileChangePasswordCancelButton.setSize(120,50);
		profileChangePasswordCancelButton.setLocation(640, 350);
		profileChangePasswordCancelButton.setFont(DEFAULT_FONT);
		profileChangePasswordCancelButton.setVisible(false);
		profileChangePasswordCancelButton.addActionListener(e ->{
			profileNameLabel.setVisible(true);
			profileEmailLabel.setVisible(true);
			profileContactLabel.setVisible(true);
			profileTbName.setVisible(true);
			profileTbEmail.setVisible(true);
			profileTbContact.setVisible(true);
			profileSaveButton.setVisible(false);
			profileCancelButton.setVisible(false);
			profileEditButton.setVisible(true);
			profileChangePasswordButton.setVisible(true);
			profilePasswordLabel1.setVisible(false);
			profilePasswordLabel2.setVisible(false);
			profileTbPassword1.setVisible(false);
			profileTbPassword2.setVisible(false);
			profileChangePasswordSaveButton.setVisible(false);
			profileChangePasswordCancelButton.setVisible(false);
			profileTbPassword1.setText(null);
			profileTbPassword2.setText(null);
		});
		profilePanel.add(profileChangePasswordCancelButton);
		loadProfileInfo(customer);
	}
	
	private void loadProfileInfo(User customer) {
		profileTbName.setText(customer.GetName());
		profileTbEmail.setText(customer.GetEmail());
		profileTbContact.setText(customer.GetContact());
	}
	
	private void initializeComponentsPayment(User customer) {
		paymentTable = new JTable(loadPaymentInfo(customer));
		paymentTable.setVisible(true);
		paymentTable.setEnabled(false);
		paymentTable.getTableHeader().setReorderingAllowed(false);
		paymentTable.getTableHeader().setResizingAllowed(false);	
		paymentTable.setRowHeight(25);
		paymentTable.getColumnModel().getColumn(0).setPreferredWidth(50);
		paymentTable.getColumnModel().getColumn(1).setPreferredWidth(50);
		paymentTable.getColumnModel().getColumn(2).setPreferredWidth(150);
		paymentTable.getColumnModel().getColumn(3).setPreferredWidth(150);
		paymentTable.getColumnModel().getColumn(4).setPreferredWidth(50);
		paymentTable.setFont(DEFAULT_FONT);
		
		JScrollPane paymentScroll = new JScrollPane(paymentTable);
		paymentScroll.setBounds(20, 75, 740, 500);
		paymentScroll.setVisible(true);
		paymentPanel.add(paymentScroll);
		
		paymentTitleLabel = new JLabel("Payment History");
		paymentTitleLabel.setLocation(20,0);
		paymentTitleLabel.setSize(400,50);
		paymentTitleLabel.setFont(TITLE_FONT);
		paymentTitleLabel.setVisible(true);
		paymentPanel.add(paymentTitleLabel);
		
		paymentDescriptionLabel = new JLabel("The following are all the payments paid.");
		paymentDescriptionLabel.setLocation(20, 30);
		paymentDescriptionLabel.setSize(400, 50);
		paymentDescriptionLabel.setFont(DEFAULT_FONT);
		paymentDescriptionLabel.setVisible(true);
		paymentPanel.add(paymentDescriptionLabel);
	}
	
	private DefaultTableModel loadPaymentInfo(User customer) {
		String[] column = {"Payment ID","Appointment ID","Payment Method","Payment Date","Price"};
		java.util.List<Payment> payments = FileManager.readPayments();
		DefaultTableModel model = new DefaultTableModel(column,0);
		for (Payment payment : payments) {
			if (payment.GetCustomer().GetId() == customer.GetId() && payment.GetStatus() == true) {
				model.addRow(new Object[] {
					payment.GetPaymentId(),
					payment.GetAppointmentID(),
					payment.GetPaymentMethod(),
					payment.GetPaymentDate().getFullTime(),
					payment.GetPrice()
				});
			}
		}
		return model;
	}
	
	private void initializeComponentsAppointment(User customer) {
		String[] filter1 = {"Any","Completed","Ongoing","Pending"};
		appointmentFilter1 = new JComboBox<>(filter1);
		appointmentFilter1.setLocation(160, 45);
		appointmentFilter1.setSize(150, 25);
		appointmentFilter1.setFont(DEFAULT_FONT);
		appointmentFilter1.setVisible(true);
		appointmentFilter1.addActionListener(e -> {
			appointmentTable.setModel(loadAppointmentInfo(customer));
			setAppointmentColumnWidth();
		});
		appointmentPanel.add(appointmentFilter1);
		
		String[] filter2 = {"Any","Paid in full","Outstanding"};
		appointmentFilter2 = new JComboBox<>(filter2);
		appointmentFilter2.setLocation(160, 75);
		appointmentFilter2.setSize(150, 25);
		appointmentFilter2.setFont(DEFAULT_FONT);
		appointmentFilter2.setVisible(true);
		appointmentFilter2.addActionListener(e -> {
			appointmentTable.setModel(loadAppointmentInfo(customer));
			setAppointmentColumnWidth();
		});
		appointmentPanel.add(appointmentFilter2);
		
		appointmentTable = new JTable(loadAppointmentInfo(customer));
		appointmentTable.setVisible(true);
		appointmentTable.setRowSelectionAllowed(true);
		appointmentTable.getTableHeader().setReorderingAllowed(false);
		appointmentTable.getTableHeader().setResizingAllowed(false);	
		appointmentTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		appointmentTable.setRowHeight(25);
		appointmentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		setAppointmentColumnWidth();
		
		appointmentTable.setFont(DEFAULT_FONT);
		
		JScrollPane appointmentScroll = new JScrollPane(appointmentTable);
		
		appointmentScroll.setBounds(20, 105, 740, 475);
		appointmentScroll.setVisible(true);
		appointmentPanel.add(appointmentScroll);
		
		appointmentTitleLabel = new JLabel("Appointment");
		appointmentTitleLabel.setLocation(20,0);
		appointmentTitleLabel.setSize(400,50);
		appointmentTitleLabel.setFont(TITLE_FONT);
		appointmentTitleLabel.setVisible(true);
		appointmentPanel.add(appointmentTitleLabel);
		
		appointmentDescriptionLabel1 = new JLabel("Appointment Status ：");
		appointmentDescriptionLabel1.setLocation(20, 30);
		appointmentDescriptionLabel1.setSize(400, 50);
		appointmentDescriptionLabel1.setFont(DEFAULT_FONT);
		appointmentDescriptionLabel1.setVisible(true);
		appointmentPanel.add(appointmentDescriptionLabel1);
		
		appointmentDescriptionLabel2 = new JLabel("Payment Status ：");
		appointmentDescriptionLabel2.setLocation(20, 60);
		appointmentDescriptionLabel2.setSize(400, 50);
		appointmentDescriptionLabel2.setFont(DEFAULT_FONT);
		appointmentDescriptionLabel2.setVisible(true);
		appointmentPanel.add(appointmentDescriptionLabel2);
		
		//feedback
		feedbackTitleLabel = new JLabel("Feedback");
		feedbackTitleLabel.setLocation(20,0);
		feedbackTitleLabel.setSize(200,50);
		feedbackTitleLabel.setFont(TITLE_FONT);
		feedbackTitleLabel.setVisible(true);
		feedbackPanel.add(feedbackTitleLabel);
		
		feedbackDescriptionLabel = new JLabel("Feedback given by technician based on your vehicle.");
		feedbackDescriptionLabel.setLocation(20, 30);
		feedbackDescriptionLabel.setSize(400, 50);
		feedbackDescriptionLabel.setFont(DEFAULT_FONT);
		feedbackDescriptionLabel.setVisible(true);
		feedbackPanel.add(feedbackDescriptionLabel);
		
		feedbackNumberPlate = new JLabel("Number Plate: ");
		feedbackNumberPlate.setLocation(20, 70);
		feedbackNumberPlate.setSize(200, 50);
		feedbackNumberPlate.setFont(DEFAULT_FONT);
		feedbackNumberPlate.setVisible(true);
		feedbackPanel.add(feedbackNumberPlate);
		
		feedbackTextLabel = new JLabel("Feedback: ");
		feedbackTextLabel.setLocation(20, 110);
		feedbackTextLabel.setSize(200, 50);
		feedbackTextLabel.setFont(DEFAULT_FONT);
		feedbackTextLabel.setVisible(true);
		feedbackPanel.add(feedbackTextLabel);
		
		feedbackText = new JTextArea();
		feedbackText.setLocation(20, 150);
		feedbackText.setSize(740, 400);
		feedbackText.setFont(DEFAULT_FONT);
		feedbackText.setEditable(false);
		feedbackText.setVisible(true);
		feedbackPanel.add(feedbackText);
		
		feedbackClose = new JButton("<html><center>Close Feedback</center></html>");
		feedbackClose.setSize(120,50);
		feedbackClose.setLocation(640, 600);
		feedbackClose.setFont(DEFAULT_FONT);
		feedbackClose.setVisible(true);
		feedbackClose.addActionListener(e ->{
			
			changeActivePanel(appointmentPanel);
		});
		feedbackPanel.add(feedbackClose);

		
		appointmentViewFeedback = new JButton("<html><center>View Feedback</center></html>");
		appointmentViewFeedback.setSize(120,60);
		appointmentViewFeedback.setLocation(640, 600);
		appointmentViewFeedback.setFont(DEFAULT_FONT);
		appointmentViewFeedback.setVisible(true);
		appointmentViewFeedback.addActionListener(e ->{
			int selectedAppointmentIndex = appointmentTable.getSelectedRow();
			if (selectedAppointmentIndex != -1) {
				Appointment selectedAppointmentInfo = FileManager.readAppointmentById((int)appointmentTable.getValueAt(selectedAppointmentIndex, 0));
				changeActivePanel(feedbackPanel);
				feedbackNumberPlate.setText("Number Plate: " + selectedAppointmentInfo.GetNumberPlate());
				feedbackText.setText(selectedAppointmentInfo.GetFeedback().getFeedback());
			}
			else {
				JOptionPane.showMessageDialog(null, "Please select an appointment to show more details.", "Failed!", 2);
			}
		});
		appointmentPanel.add(appointmentViewFeedback);
		
		// Comment
		commentTitleLabel = new JLabel("Comment");
		commentTitleLabel.setLocation(20,0);
		commentTitleLabel.setSize(200,50);
		commentTitleLabel.setFont(TITLE_FONT);
		commentTitleLabel.setVisible(true);
		commentPanel.add(commentTitleLabel);
		
		commentDescriptionLabel = new JLabel();
		commentDescriptionLabel.setLocation(20, 30);
		commentDescriptionLabel.setSize(400, 50);
		commentDescriptionLabel.setFont(DEFAULT_FONT);
		commentDescriptionLabel.setVisible(true);
		commentPanel.add(commentDescriptionLabel);
		
		commentName = new JLabel();
		commentName.setLocation(20, 70);
		commentName.setSize(200, 50);
		commentName.setFont(DEFAULT_FONT);
		commentName.setVisible(true);
		commentPanel.add(commentName);
		
		commentEmail = new JLabel();
		commentEmail.setLocation(20, 90);
		commentEmail.setSize(200, 50);
		commentEmail.setFont(DEFAULT_FONT);
		commentEmail.setVisible(true);
		commentPanel.add(commentEmail);
		
		commentContact = new JLabel();
		commentContact.setLocation(20, 110);
		commentContact.setSize(200, 50);
		commentContact.setFont(DEFAULT_FONT);
		commentContact.setVisible(true);
		commentPanel.add(commentContact);
		
		commentTextLabel = new JLabel("Leave a comment:");
		commentTextLabel.setLocation(20, 130);
		commentTextLabel.setSize(200, 50);
		commentTextLabel.setFont(DEFAULT_FONT);
		commentTextLabel.setVisible(true);
		commentPanel.add(commentTextLabel);
		
		commentText = new JTextArea();
		commentText.setLocation(20, 170);
		commentText.setSize(740, 400);
		commentText.setFont(DEFAULT_FONT);
		commentText.setVisible(true);
		commentPanel.add(commentText);
		
		commentClose = new JButton("Cancel");
		commentClose.setSize(120,50);
		commentClose.setLocation(640, 600);
		commentClose.setFont(DEFAULT_FONT);
		commentClose.setVisible(true);
		commentClose.addActionListener(e ->{
			changeActivePanel(appointmentPanel);
		});
		commentPanel.add(commentClose);
				
		commentSave = new JButton("Save");
		commentSave.setSize(120,50);
		commentSave.setLocation(500, 600);
		commentSave.setFont(DEFAULT_FONT);
		commentSave.setVisible(true);
		commentSave.addActionListener(e ->{
			int selectedAppointmentIndex = appointmentTable.getSelectedRow();
			if (JOptionPane.showConfirmDialog(null, "Are you sure you want to submit your comment?", "Submit Comment", 2) ==0) {
				Appointment selectedAppointmentInfo = FileManager.readAppointmentById((int)appointmentTable.getValueAt(selectedAppointmentIndex, 0));
				Comment newComment;
				switch (commentType) {
	            case Comment.CounterStaff:
	                newComment = selectedAppointmentInfo.GetCounterStaffComment();
	                newComment.setCommentText(commentText.getText());
	                FileManager.writeOrEditComment(newComment);
	                FileManager.writeOrEditAppointment(selectedAppointmentInfo);
	                break;
	            case Comment.Technician:
	                newComment = selectedAppointmentInfo.GetTechnicianComment();
	                newComment.setCommentText(commentText.getText());
	                FileManager.writeOrEditComment(newComment);
	                FileManager.writeOrEditAppointment(selectedAppointmentInfo);
	                break;
	            default:
	                JOptionPane.showMessageDialog(null, "Invalid Comment Type", "Failed!", 2);
	                break;
	        }
	        appointmentTable.setModel(loadAppointmentInfo(customer));
	        setAppointmentColumnWidth();
	        changeActivePanel(appointmentPanel);
	    }
			
		});
		commentPanel.add(commentSave);
		
		appointmentMakeTechicianComment = new JButton("<html><center>Make Comment For Technician<center></html>");
		appointmentMakeTechicianComment.setSize(120,60);
		appointmentMakeTechicianComment.setLocation(500, 600);
		appointmentMakeTechicianComment.setFont(SMALL_FONT);
		appointmentMakeTechicianComment.setVisible(true);
		appointmentMakeTechicianComment.addActionListener(e ->{
			int selectedAppointmentIndex = appointmentTable.getSelectedRow();
			if (selectedAppointmentIndex != -1) {
				Appointment selectedAppointmentInfo = FileManager.readAppointmentById((int)appointmentTable.getValueAt(selectedAppointmentIndex, 0));
				changeActivePanel(commentPanel);
				commentType = Comment.Technician;
				commentDescriptionLabel.setText("Leaving comment to the Technician who serviced your vehicle.");
				commentName.setText("Name: " + selectedAppointmentInfo.GetTechnician().GetName());
				commentEmail.setText("Email: " + selectedAppointmentInfo.GetTechnician().GetEmail());
				commentContact.setText("Contact: " + selectedAppointmentInfo.GetTechnician().GetContact());
				commentText.setText(selectedAppointmentInfo.GetTechnicianComment().getCommentText());
			}
			else {
				JOptionPane.showMessageDialog(null, "Please select an appointment to leave comments", "Failed!", 2);
			}
		});
		appointmentPanel.add(appointmentMakeTechicianComment);
		
		appointmentMakeCounterStaffComment = new JButton("<html><center>Make Comment For Counter Staff</center></html>");
		appointmentMakeCounterStaffComment.setSize(120,60);
		appointmentMakeCounterStaffComment.setLocation(360, 600);
		appointmentMakeCounterStaffComment.setFont(SMALL_FONT);
		appointmentMakeCounterStaffComment.setVisible(true);
		appointmentMakeCounterStaffComment.addActionListener(e ->{
			int selectedAppointmentIndex = appointmentTable.getSelectedRow();
			if (selectedAppointmentIndex != -1) {
				Appointment selectedAppointmentInfo = FileManager.readAppointmentById((int)appointmentTable.getValueAt(selectedAppointmentIndex, 0));
				changeActivePanel(commentPanel);
				commentDescriptionLabel.setText("Leaving comment to the Counter Staff who served you.");
				commentName.setText("Name: " + selectedAppointmentInfo.GetCounterStaff().GetName());
				commentEmail.setText("Email: " + selectedAppointmentInfo.GetCounterStaff().GetEmail());
				commentContact.setText("Contact: " + selectedAppointmentInfo.GetCounterStaff().GetContact());
				commentText.setText(selectedAppointmentInfo.GetCounterStaffComment().getCommentText());
			}
			else {
				JOptionPane.showMessageDialog(null, "Please select an appointment to leave comments", "Failed!", 2);
			}
		});
		appointmentPanel.add(appointmentMakeCounterStaffComment);
		
		// Make Payment
		makePaymentTitleLabel = new JLabel("Make Payment");
		makePaymentTitleLabel.setLocation(20,0);
		makePaymentTitleLabel.setSize(200,50);
		makePaymentTitleLabel.setFont(TITLE_FONT);
		makePaymentTitleLabel.setVisible(true);
		makePaymentPanel.add(makePaymentTitleLabel);
		
		makePaymentDescriptionLabel = new JLabel("Pay outstanding fees for appointments.");
		makePaymentDescriptionLabel.setLocation(20, 30);
		makePaymentDescriptionLabel.setSize(400, 50);
		makePaymentDescriptionLabel.setFont(DEFAULT_FONT);
		makePaymentDescriptionLabel.setVisible(true);
		makePaymentPanel.add(makePaymentDescriptionLabel);
		
		makePaymentAppointmentId = new JLabel();
		makePaymentAppointmentId.setLocation(20, 70);
		makePaymentAppointmentId.setSize(200, 50);
		makePaymentAppointmentId.setFont(DEFAULT_FONT);
		makePaymentAppointmentId.setVisible(true);
		makePaymentPanel.add(makePaymentAppointmentId);
		
		makePaymentDate = new JLabel();
		makePaymentDate.setLocation(20, 100);
		makePaymentDate.setSize(200, 50);
		makePaymentDate.setFont(DEFAULT_FONT);
		makePaymentDate.setVisible(true);
		makePaymentPanel.add(makePaymentDate);
		
		makePaymentTime = new JLabel();
		makePaymentTime.setLocation(20, 130);
		makePaymentTime.setSize(200, 50);
		makePaymentTime.setFont(DEFAULT_FONT);
		makePaymentTime.setVisible(true);
		makePaymentPanel.add(makePaymentTime);
		
		makePaymentNumberPlate = new JLabel();
		makePaymentNumberPlate.setLocation(20, 160);
		makePaymentNumberPlate.setSize(200, 50);
		makePaymentNumberPlate.setFont(DEFAULT_FONT);
		makePaymentNumberPlate.setVisible(true);
		makePaymentPanel.add(makePaymentNumberPlate);
		
		makePaymentPrice = new JLabel();
		makePaymentPrice.setLocation(20, 190);
		makePaymentPrice.setSize(200, 50);
		makePaymentPrice.setFont(DEFAULT_FONT);
		makePaymentPrice.setVisible(true);
		makePaymentPanel.add(makePaymentPrice);
		
		makePaymentMethod = new JLabel("Payment Method: ");
		makePaymentMethod.setLocation(20, 220);
		makePaymentMethod.setSize(200, 50);
		makePaymentMethod.setFont(DEFAULT_FONT);
		makePaymentMethod.setVisible(true);
		makePaymentPanel.add(makePaymentMethod);
		
		String[] paymentMethod = {"---","Visa","MasterCard","Online Banking","Touch'n Go"};
		makePaymentMethodCb = new JComboBox<>(paymentMethod);
		makePaymentMethodCb.setLocation(135, 235);
		makePaymentMethodCb.setSize(150, 25);
		makePaymentMethodCb.setFont(DEFAULT_FONT);
		makePaymentMethodCb.setVisible(true);
		makePaymentMethodCb.addActionListener(e -> {
			
		});
		makePaymentPanel.add(makePaymentMethodCb);
		
		makePaymentClose = new JButton("Cancel");
		makePaymentClose.setSize(120,50);
		makePaymentClose.setLocation(640, 600);
		makePaymentClose.setFont(DEFAULT_FONT);
		makePaymentClose.setVisible(true);
		makePaymentClose.addActionListener(e ->{
			changeActivePanel(appointmentPanel);
		});
		makePaymentPanel.add(makePaymentClose);
				
		makePaymentSave = new JButton("Save");
		makePaymentSave.setSize(120,50);
		makePaymentSave.setLocation(500, 600);
		makePaymentSave.setFont(DEFAULT_FONT);
		makePaymentSave.setVisible(true);
		makePaymentSave.addActionListener(e ->{
			int selectedAppointmentIndex = appointmentTable.getSelectedRow();
			if (makePaymentMethodCb.getSelectedIndex() != 0) {
				if (JOptionPane.showConfirmDialog(null, "Are you sure you want to make payment for this appointment.", "Make Payment?", 2) ==0) {
					Appointment selectedAppointmentInfo = FileManager.readAppointmentById((int)appointmentTable.getValueAt(selectedAppointmentIndex, 0));
					Payment newPayment = selectedAppointmentInfo.GetPayment();
	                newPayment.SetStatus(true);
	                newPayment.SetPaymentDate(new DateTime());
	                newPayment.SetPaymentMethod((String) makePaymentMethodCb.getSelectedItem());
	                FileManager.writeOrEditPayment(newPayment);
	                FileManager.writeOrEditAppointment(selectedAppointmentInfo);
		        }
				paymentTable.setModel(loadPaymentInfo(customer));
		        changeActivePanel(appointmentPanel);
			}
			else JOptionPane.showMessageDialog(null, "Please choose a payment method!", "Failed!", 2);
		});
		makePaymentPanel.add(makePaymentSave);
		
		appointmentMakePayment = new JButton("<html><center>Make Payment</center></html>");
		appointmentMakePayment.setSize(120,60);
		appointmentMakePayment.setLocation(220, 600);
		appointmentMakePayment.setFont(DEFAULT_FONT);
		appointmentMakePayment.setVisible(true);
		appointmentMakePayment.addActionListener(e ->{
			int selectedAppointmentIndex = appointmentTable.getSelectedRow();
			if (selectedAppointmentIndex != -1) {
				Appointment selectedAppointmentInfo = FileManager.readAppointmentById((int)appointmentTable.getValueAt(selectedAppointmentIndex, 0));
				if (selectedAppointmentInfo.GetPayment().GetStatus()) {
					JOptionPane.showMessageDialog(null, "Payment are already made for this appointment.", "Failed!", 2);
				}
				else { 
					changeActivePanel(makePaymentPanel);
					makePaymentAppointmentId.setText("Appointment ID: " + selectedAppointmentInfo.GetAppointmentId());
					makePaymentDate.setText("Date: " + selectedAppointmentInfo.GetDate().getDate());
					makePaymentTime.setText("Time: " + selectedAppointmentInfo.GetDate().getTime());
					makePaymentNumberPlate.setText("Number Plate: "+selectedAppointmentInfo.GetNumberPlate());
					makePaymentPrice.setText("Price: " + selectedAppointmentInfo.GetPayment().GetPrice());
				}
			}
			else {
				JOptionPane.showMessageDialog(null, "Please select an appointment to make payments", "Failed!", 2);
			}
		});
		appointmentPanel.add(appointmentMakePayment);
	}
	
	private void setAppointmentColumnWidth() {
		appointmentTable.getColumnModel().getColumn(0).setPreferredWidth(40);
		appointmentTable.getColumnModel().getColumn(1).setPreferredWidth(90);
		appointmentTable.getColumnModel().getColumn(2).setPreferredWidth(60);
		appointmentTable.getColumnModel().getColumn(3).setPreferredWidth(100);
		appointmentTable.getColumnModel().getColumn(4).setPreferredWidth(120);
		appointmentTable.getColumnModel().getColumn(5).setPreferredWidth(120);
		appointmentTable.getColumnModel().getColumn(6).setPreferredWidth(120);
		appointmentTable.getColumnModel().getColumn(7).setPreferredWidth(120);
		appointmentTable.getColumnModel().getColumn(8).setPreferredWidth(80);
		appointmentTable.getColumnModel().getColumn(9).setPreferredWidth(100);
	}
	
	private DefaultTableModel loadAppointmentInfo (User customer) {
		String[] column = {"ID","Date","Time","Number Plate","Appointment Type","Technician Name","Counter Staff Name","Appointment Status","Price","Payment Status"};
		java.util.List<Appointment> appointments = FileManager.readAppointments();
		DefaultTableModel model = new DefaultTableModel(column,0){ //prevent editing
			@Override
		    public boolean isCellEditable(int row, int column) {
		        return false;
		    }
		};
		for (Appointment appointment : appointments) {
			if (appointment.GetCustomer().GetId() == customer.GetId()) {//filter
				if (!appointmentFilter1.getSelectedItem().equals("Any") && !appointmentFilter1.getSelectedItem().equals(appointment.GetStatus()) ) {
					continue;
				}
				if (!appointmentFilter2.getSelectedItem().equals("Any") && !appointmentFilter2.getSelectedItem().equals(appointment.GetPayment().GetStatusAsString())) {
					continue;
				}
				model.addRow(new Object[] {
						appointment.GetAppointmentId(),
						appointment.GetDate().getDate(),
						appointment.GetDate().getTime(),
						appointment.GetNumberPlate(),
						appointment.GetAppointmentType(),
						appointment.GetTechnician().GetName(),
						appointment.GetCounterStaff().GetName(),
						appointment.GetStatus(),
						appointment.GetPayment().GetPrice(),
						appointment.GetPayment().GetStatusAsString()
					});	
			}
		}
		return model;
	}
}