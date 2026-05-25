package Forms;

import java.awt.Color;
import java.awt.Font;

import javax.swing.*;

import Classes.Customer;
import Classes.DateTime;
import Classes.FileManager;

public class CreateAppointmentPanel extends JPanel {
	// Panel basic setting
	final Color BACKGROUND_COLOR = new Color(240, 248, 255);
	final Color PANEL_COLOR = new Color(210, 228, 245);
	final Color SKY_BLUE = new Color(135, 206, 235);
	final Color BUTTON_COLOR = new Color(220,255,255);
	
	final Font DEFAULT_FONT = new Font("Verdana", Font.PLAIN, 15);
	final Font DEFAULT_BOLD = new Font("Verdana", Font.BOLD, 16);
	final Font TITLE_FONT = new Font("Verdana", Font.BOLD, 30);
	final Font SMALL_FONT = new Font("Verdana", Font.PLAIN, 12);
	
	// Components
	protected JLabel titleLabel;
	protected JLabel customerLabel;
	protected JComboBox<String> cmbCustomer;
	protected JLabel technicianLabel;
	protected JComboBox<String> cmbTechnician;
	protected JLabel carNumberLabel;
	protected JTextField carNumberText;
	protected JLabel AppointmentTypeLabel;
	protected JComboBox<String> cmbAppointmentType;
	protected JTextField contactText;
	protected JLabel dateLabel;
	protected JTextField dateText;
	
	protected JButton confirmButton;
	protected JButton ReresetButton;
	protected JButton cancelButton;
	
	protected CounterStaffPanel parent;
	
	public CreateAppointmentPanel(CounterStaffPanel parent) {
		this.parent = parent;
		initializeComponents();
	}
	
	private void initializeComponents() {
		titleLabel = new JLabel("Create Customer");
		titleLabel.setLocation(20,0);
		titleLabel.setSize(400,50);
		titleLabel.setFont(TITLE_FONT);
		this.add(titleLabel);
		
		nameLabel = new JLabel("Name :");
		nameLabel.setFont(DEFAULT_FONT);
		nameLabel.setLocation(20,60);
		nameLabel.setSize(100, 30);
		this.add(nameLabel);
		
		nameText = new JTextField();
		nameText.setFont(DEFAULT_FONT);
		nameText.setLocation(120,60);
		nameText.setSize(400, 30);
		this.add(nameText);
		
		contactLabel = new JLabel("Contact :");
		contactLabel.setFont(DEFAULT_FONT);
		contactLabel.setLocation(20,100);
		contactLabel.setSize(100, 30);
		this.add(contactLabel);
		
		contactText = new JTextField();
		contactText.setFont(DEFAULT_FONT);
		contactText.setLocation(120,100);
		contactText.setSize(400, 30);
		this.add(contactText);
		
		emailLabel = new JLabel("Email :");
		emailLabel.setFont(DEFAULT_FONT);
		emailLabel.setLocation(20,140);
		emailLabel.setSize(100, 30);
		this.add(emailLabel);
		
		emailText = new JTextField();
		emailText.setFont(DEFAULT_FONT);
		emailText.setLocation(120,140);
		emailText.setSize(400, 30);
		this.add(emailText);
		
		passwordLabel = new JLabel("Password :");
		passwordLabel.setFont(DEFAULT_FONT);
		passwordLabel.setLocation(20,180);
		passwordLabel.setSize(100, 30);
		this.add(passwordLabel);
		
		passwordText = new JTextField();
		passwordText.setFont(DEFAULT_FONT);
		passwordText.setLocation(120,180);
		passwordText.setSize(400, 30);
		this.add(passwordText);
		
		customerConfirmButton = new JButton("Confirm");
		customerConfirmButton.setFont(DEFAULT_FONT);
		customerConfirmButton.setLocation(20, 590);
		customerConfirmButton.setSize(110, 50);
		FileManager.addHoverEffect(customerConfirmButton, BUTTON_COLOR);
		customerConfirmButton.addActionListener(e -> createCustomer());
		this.add(customerConfirmButton);
		
		customerResetButton = new JButton("Reset");
		customerResetButton.setFont(DEFAULT_FONT);
		customerResetButton.setLocation(140, 590);
		customerResetButton.setSize(110, 50);
		FileManager.addHoverEffect(customerResetButton, BUTTON_COLOR);
		customerResetButton.addActionListener(e -> resetText());
		this.add(customerResetButton);
		
		customerCancelButton = new JButton("Cancel");
		customerCancelButton.setFont(DEFAULT_FONT);
		customerCancelButton.setLocation(520, 590);
		customerCancelButton.setSize(110, 50);
		FileManager.addHoverEffect(customerCancelButton, BUTTON_COLOR);
		customerCancelButton.addActionListener(e -> parent.changePanel(3));
		this.add(customerCancelButton);
	}
	
	public void createCustomer() {
		String name = nameText.getText().trim();
		String contact = contactText.getText().trim();
		String email = emailText.getText().trim();
		String password = passwordText.getText().trim();
		if(FileManager.checkValidName(name) && FileManager.checkValidContact(contact) &&
				FileManager.checkValidEmail(email) && FileManager.checkRepeatingEmail(email) &&
				FileManager.checkValidPassword(password)) {
			Customer newCustomer = new Customer(0, name, contact, email, password);
			parent.getCounterStaff().createCustomer(newCustomer);
			resetText();
			parent.changePanel(3);
		}
	}
	
	public void resetText() {
		nameText.setText("");
		contactText.setText("");
		emailText.setText("");
		passwordText.setText("");
	}
}
