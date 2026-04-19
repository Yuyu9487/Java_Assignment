package Forms;
import Classes.*;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;

import java.util.*;

public class CustomerPanel  extends JPanel {
	final int WIDTH = 1000;
	final int HEIGHT = 750;
	final Font DEFAULT_FONT = new Font("Serif", Font.PLAIN, 15);
	final Font TITLE_FONT = new Font("Serif", Font.PLAIN, 30);
	final Font SMALL_FONT = new Font("Serif", Font.BOLD, 11);
	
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
	private JButton appointmentMakeComment;
	private JButton appointmentViewFeedback;
	
	private JTable appointmentTable;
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
		profileTbName.setEnabled(false);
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
		profileTbEmail.setEnabled(false);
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
		profileTbContact.setEnabled(false);
		profileTbContact.setVisible(true);
		profilePanel.add(profileTbContact);
		
		profileEditButton = new JButton("Edit");
		profileEditButton.setSize(120,50);
		profileEditButton.setLocation(640, 350);
		profileEditButton.setFont(DEFAULT_FONT);
		profileEditButton.setVisible(true);
		profileEditButton.addActionListener(e ->{
			profileTbName.setEnabled(true);
			profileTbEmail.setEnabled(true);
			profileTbContact.setEnabled(true);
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
				profileTbName.setEnabled(false);
				profileTbEmail.setEnabled(false);
				profileTbContact.setEnabled(false);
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
			profileTbName.setEnabled(false);
			profileTbEmail.setEnabled(false);
			profileTbContact.setEnabled(false);
			profileSaveButton.setVisible(false);
			profileCancelButton.setVisible(false);
			profileEditButton.setVisible(true);
			profileChangePasswordButton.setVisible(true);
			loadProfileInfo(customer);
		});
		profilePanel.add(profileCancelButton);
		
		profileChangePasswordButton = new JButton("Change Password");
		profileChangePasswordButton.setSize(120, 50);
		profileChangePasswordButton.setLocation(500, 350);
		profileChangePasswordButton.setFont(SMALL_FONT);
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
		
		profileChangePasswordSaveButton = new JButton("Save Password");
		profileChangePasswordSaveButton.setSize(120, 50);
		profileChangePasswordSaveButton.setLocation(500, 350);
		profileChangePasswordSaveButton.setFont(SMALL_FONT);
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
		JTable paymentTable = new JTable(loadPaymentInfo(customer));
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
			if (payment.GetCustomerId() == customer.GetId() && payment.GetStatus()) {
				model.addRow(new Object[] {
					payment.GetId(),
					payment.GetAppointmentId(),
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
		
		appointmentViewFeedback = new JButton("View Feedback");
		appointmentViewFeedback.setSize(120,50);
		appointmentViewFeedback.setLocation(640, 600);
		appointmentViewFeedback.setFont(SMALL_FONT);
		appointmentViewFeedback.setVisible(true);
		appointmentViewFeedback.addActionListener(e ->{

		});
		appointmentPanel.add(appointmentViewFeedback);
		
		appointmentMakeComment = new JButton("Make Comment");
		appointmentMakeComment.setSize(120,50);
		appointmentMakeComment.setLocation(500, 600);
		appointmentMakeComment.setFont(SMALL_FONT);
		appointmentMakeComment.setVisible(true);
		appointmentMakeComment.addActionListener(e ->{

		});
		appointmentPanel.add(appointmentMakeComment);
		
		appointmentMakePayment = new JButton("Make Payment");
		appointmentMakePayment.setSize(120,50);
		appointmentMakePayment.setLocation(360, 600);
		appointmentMakePayment.setFont(SMALL_FONT);
		appointmentMakePayment.setVisible(true);
		appointmentMakePayment.addActionListener(e ->{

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
			if (appointment.GetCustomer().GetId() == customer.GetId()) {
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