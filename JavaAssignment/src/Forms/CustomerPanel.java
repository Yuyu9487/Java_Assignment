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
	
	private JLabel profileTitle;
	// Menu
	private JPanel menuPanel;
	private JButton profileButton;
	private JButton customerButton;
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
	
	// Payment 
	private JPanel paymentPanel;
	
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
			profilePanel.setVisible(!profilePanel.isVisible());
		});
		menuPanel.add(profileButton);
		
		appointmentButton = new JButton("Appointments");
		appointmentButton.setLocation(20, 90);
		appointmentButton.setSize(110, 50);
		menuPanel.add(appointmentButton);
		
		paymentButton = new JButton("Payment");
		paymentButton.setLocation(20, 160);
		paymentButton.setSize(110, 50);
		paymentButton.addActionListener(e -> {
			paymentPanel.setVisible(!paymentPanel.isVisible());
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
		profileTbName.enable(false);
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
		profileTbEmail.enable(false);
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
		profileTbContact.enable(false);
		profileTbContact.setVisible(true);
		profilePanel.add(profileTbContact);
		
		profileEditButton = new JButton("Edit");
		profileEditButton.setSize(120,50);
		profileEditButton.setLocation(640, 350);
		profileEditButton.setFont(DEFAULT_FONT);
		profileEditButton.setVisible(true);
		profileEditButton.addActionListener(e ->{
			profileTbName.enable(true);
			profileTbEmail.enable(true);
			profileTbContact.enable(true);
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
				profileTbName.enable(false);
				profileTbEmail.enable(false);
				profileTbContact.enable(false);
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
			profileTbName.enable(false);
			profileTbEmail.enable(false);
			profileTbContact.enable(false);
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
		profileChangePasswordButton.setFont(new Font("Serif", Font.PLAIN, 12));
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
		profileChangePasswordSaveButton.setFont(new Font("Serif", Font.PLAIN, 12));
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
		String[] column = {"ID","Appointment ID","Price","Payment Method","Payment Date"};
		java.util.List<Payment> payments = FileManager.readPayments();
		DefaultTableModel model = new DefaultTableModel(column,0);
		for (Payment payment : payments) {
			model.addRow(new Object[] {
				payment.GetId(),
				payment.GetAppointmentId(),
				payment.GetPrice(),
				payment.GetPaymentMethod(),
				payment.GetPaymentDate(),
			});
		}
		JTable paymentTable = new JTable(model);
		paymentPanel.add(paymentTable);
	}
}