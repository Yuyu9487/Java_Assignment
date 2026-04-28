package Forms;
import java.util.*;
import Classes.*;
import javax.swing.*;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;

public class CounterStaffPanel extends JPanel {
	final int WIDTH = 1000;
	final int HEIGHT = 750;
	final Font DEFAULT_FONT = new Font("Serif", Font.PLAIN, 15);
	
	private JLabel profileTitle;
	// Menu
	private JPanel menuPanel;
	private JButton profilePanelButton;
	private JButton customerPanelButton;
	private JButton appointmentPanelButton;
	private JButton paymentPanelButton;
	private JButton logoutButton;
	// Profile
	private JPanel profilePanel;
	private JLabel lblProfileTitle;
	private JLabel lblProfileName;
	private JLabel lblProfileEmail;
	private JLabel lblProfileContact;
	// Manage Customer
	private JPanel customerPanel;
	private JLabel lblCustomerNameFilter;
	private JTextField txtCustomerNameFilter;
	private JButton btnFilterCustomerName;
	private JTable tblCustomer;
	// Notification
	private JPanel notificationPanel;
	
	public CounterStaffPanel(User counterStaff) {
		this.setSize(WIDTH, HEIGHT);
		this.setLayout(null);
		initializeComponets();
		JFrame window = new JFrame();
		window.setTitle("Counter Staff");
		window.setSize(1000, 750);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setVisible(true);
		window.setLayout(null);
		window.add(this);
		this.setVisible(true);
	}
	
	public static void main(String[] args) {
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
		
		customerPanel = new JPanel();
		customerPanel.setLocation(190, 20);
		customerPanel.setSize(780, 670);
		customerPanel.setBackground(Color.lightGray);
		customerPanel.setLayout(null);
		customerPanel.setVisible(false);
		this.add(customerPanel);

		// Menu Panel Components
		
		profilePanelButton = new JButton("Profile");
		profilePanelButton.setFont(DEFAULT_FONT);
		profilePanelButton.setLocation(20, 20);
		profilePanelButton.setSize(110, 50);
		profilePanelButton.addActionListener(e -> {
			profilePanel.setVisible(!profilePanel.isVisible());
		});
		menuPanel.add(profilePanelButton);
		
		customerPanelButton = new JButton("Customer");
		customerPanelButton.setFont(DEFAULT_FONT);
		customerPanelButton.setLocation(20, 90);
		customerPanelButton.setSize(110, 50);
		customerPanelButton.addActionListener(e -> {
			customerPanel.setVisible(!customerPanel.isVisible());
		});
		menuPanel.add(customerPanelButton);
		
		appointmentPanelButton = new JButton("Appointments");
		appointmentPanelButton.setFont(DEFAULT_FONT);
		appointmentPanelButton.setLocation(20, 160);
		appointmentPanelButton.setSize(110, 50);
		menuPanel.add(appointmentPanelButton);
		
		paymentPanelButton = new JButton("Payment");
		paymentPanelButton.setFont(DEFAULT_FONT);
		paymentPanelButton.setLocation(20, 230);
		paymentPanelButton.setSize(110, 50);
		menuPanel.add(paymentPanelButton);
		
		logoutButton = new JButton("Logout");
		logoutButton.setFont(DEFAULT_FONT);
		logoutButton.setLocation(20, 420);
		logoutButton.setSize(110, 50);
		menuPanel.add(logoutButton);

		// Profile Panel Components
		
		lblProfileTitle = new JLabel("Profile");
		lblProfileTitle.setLocation(20,20);
		lblProfileTitle.setSize(740, 100);
		profilePanel.add(lblProfileTitle);
		
		lblProfileName = new JLabel("Name : ???");
		lblProfileName.setLocation(20, 140);
		lblProfileName.setSize(200, 50);
		profilePanel.add(lblProfileName);
		
		lblProfileEmail = new JLabel("Email : ???");
		lblProfileEmail.setLocation(20, 210);
		lblProfileEmail.setSize(200, 50);
		profilePanel.add(lblProfileEmail);
		
		lblProfileContact = new JLabel("Contact : ???");
		lblProfileContact.setLocation(20, 280);
		lblProfileContact.setSize(200, 50);
		profilePanel.add(lblProfileContact);
		
		// Customer Panel Components
		
		lblCustomerNameFilter = new JLabel("Customer : ");
		lblCustomerNameFilter.setFont(DEFAULT_FONT);
		lblCustomerNameFilter.setLocation(20,20);
		lblCustomerNameFilter.setSize(80, 40);
		customerPanel.add(lblCustomerNameFilter);
		
		txtCustomerNameFilter = new JTextField();
		txtCustomerNameFilter.setFont(DEFAULT_FONT);
		txtCustomerNameFilter.setLocation(100,20);
		txtCustomerNameFilter.setSize(400, 40);
		txtCustomerNameFilter.addActionListener(e -> {
			
		});
		customerPanel.add(txtCustomerNameFilter);
		
		btnFilterCustomerName = new JButton("Search");
		btnFilterCustomerName.setFont(DEFAULT_FONT);
		btnFilterCustomerName.setLocation(600,20);
		btnFilterCustomerName.setSize(100, 40);
		btnFilterCustomerName.addActionListener(e -> {
			
		});
		customerPanel.add(btnFilterCustomerName);
		
		// Notification
		getNotification();
	}
	
	private void getNotification() {
		List<Payment> payments = FileManager.readPayments();
		List<Payment> notifications = new ArrayList<Payment>();
		
		// if the paymet
		for(Payment p : payments) {
			DateTime dateTime = new DateTime();
			if(p.getStatus() && !p.hasChecked()) {
				notifications.add(p);
				p.setChecked(true);
			}
		}
		
		// Create a panel for each notification
		for(Payment p : notifications) {
			JPanel notifPanel = new JPanel();
			notificationPanel.add(notifPanel);
		}
	}
}
