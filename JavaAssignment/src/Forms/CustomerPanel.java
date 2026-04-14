package Forms;

import java.awt.*;
import javax.swing.*;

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
	private JButton profileChangePasswordButton;
	private JButton profileChangePasswordSaveButton;
	private JButton profileChangePasswordCancelButton;
	
	// Manage Customer
	private JPanel CustomerPanel;
	
	public CustomerPanel() {
		this.setSize(WIDTH, HEIGHT);
		this.setLayout(null);
		initializeComponets();
	}
	
	public static void main(String[] args) {
		JFrame window = new JFrame();
		CustomerPanel customerPanel = new CustomerPanel();
		window.setTitle("Customer");
		window.setSize(1000, 750);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setVisible(true);
		window.setLayout(null);
		window.add(customerPanel);
		customerPanel.setVisible(true);
	}
	
	private void initializeComponets() {
		profileTitle = new JLabel("You are idiot, hahahaha!");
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
		

		// Menu Panel Components
		
		profileButton = new JButton("Profile");
		profileButton.setLocation(20, 20);
		profileButton.setSize(110, 50);
		profileButton.addActionListener(e -> {
			profilePanel.setVisible(!profilePanel.isVisible());
		});
		menuPanel.add(profileButton);
		
		customerButton = new JButton("Manage Customer");
		customerButton.setLocation(20, 90);
		customerButton.setSize(110, 50);
		menuPanel.add(customerButton);
		
		appointmentButton = new JButton("Appointments");
		appointmentButton.setLocation(20, 160);
		appointmentButton.setSize(110, 50);
		menuPanel.add(appointmentButton);
		
		paymentButton = new JButton("Payment");
		paymentButton.setLocation(20, 230);
		paymentButton.setSize(110, 50);
		menuPanel.add(paymentButton);
		
		logoutButton = new JButton("Logout");
		logoutButton.setLocation(20, 420);
		logoutButton.setSize(110, 50);
		menuPanel.add(logoutButton);

		// Profile Panel Components
		
		profileTitleLabel = new JLabel("Profile");
		profileTitleLabel.setLocation(20,0);
		profileTitleLabel.setSize(200,50);
		profileTitleLabel.setFont(TITLE_FONT);
		profilePanel.add(profileTitleLabel);
		
		profileDescriptionLabel = new JLabel("Edit Profile");
		profileDescriptionLabel.setLocation(20, 30);
		profileDescriptionLabel.setSize(200, 50);
		profileDescriptionLabel.setFont(DEFAULT_FONT);
		profilePanel.add(profileDescriptionLabel);
		
		profileNameLabel = new JLabel("Name :");
		profileNameLabel.setLocation(20, 70);
		profileNameLabel.setSize(200, 50);
		profileNameLabel.setFont(DEFAULT_FONT);
		profilePanel.add(profileNameLabel);
		
		profileTbName = new JTextField();
		profileTbName.setSize(740, 30);
		profileTbName.setLocation(20, 110);
		profileTbName.setFont(DEFAULT_FONT);
		profileTbName.enable(false);
		profilePanel.add(profileTbName);
		
		profileEmailLabel = new JLabel("Email :");
		profileEmailLabel.setLocation(20, 150);
		profileEmailLabel.setSize(200, 50);
		profileEmailLabel.setFont(DEFAULT_FONT);
		profilePanel.add(profileEmailLabel);
		
		profileTbEmail = new JTextField();
		profileTbEmail.setSize(740, 30);
		profileTbEmail.setLocation(20, 190);
		profileTbEmail.setFont(DEFAULT_FONT);
		profileTbEmail.enable(false);
		profilePanel.add(profileTbEmail);
		
		profileContactLabel = new JLabel("Contact :");
		profileContactLabel.setLocation(20, 230);
		profileContactLabel.setSize(200, 50);
		profileContactLabel.setFont(DEFAULT_FONT);
		profilePanel.add(profileContactLabel);
		
		profileTbContact = new JTextField();
		profileTbContact.setSize(740, 30);
		profileTbContact.setLocation(20, 270);
		profileTbContact.setFont(DEFAULT_FONT);
		profileTbContact.enable(false);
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
			profileEditButton.setVisible(false);
			profileChangePasswordButton.setVisible(false);
		});
		profilePanel.add(profileEditButton);
		
		profileSaveButton = new JButton("Save");
		profileSaveButton.setSize(120, 50);
		profileSaveButton.setLocation(640, 350);
		profileSaveButton.setFont(DEFAULT_FONT);
		profileSaveButton.setVisible(false);
		profileSaveButton.addActionListener(e ->{
			profileTbName.enable(false);
			profileTbEmail.enable(false);
			profileTbContact.enable(false);
			profileSaveButton.setVisible(false);
			profileEditButton.setVisible(true);
			profileChangePasswordButton.setVisible(true);
		});
		profilePanel.add(profileSaveButton);
		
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
			if (profileTbPassword1.getText().isBlank()|| profileTbPassword2.getText().isBlank()){
				JOptionPane.showMessageDialog(null, "Please enter password!", "Change Password Failed!", 2);
			}
			else if (!profileTbPassword1.getText().equals(profileTbPassword2.getText())){
				JOptionPane.showMessageDialog(null, "Passwords must be the same!", "Change Password Failed!", 2);
			}
			else {
				if (JOptionPane.showConfirmDialog(null, "Are you sure you want to change password?", "Change Password?", 2) ==0) {
					JOptionPane.showMessageDialog(null, "Passwords Changed Successfully!", "Success!", 1);
				}
				profileNameLabel.setVisible(true);
				profileEmailLabel.setVisible(true);
				profileContactLabel.setVisible(true);
				profileTbName.setVisible(true);
				profileTbEmail.setVisible(true);
				profileTbContact.setVisible(true);
				profileSaveButton.setVisible(false);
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
	}
}