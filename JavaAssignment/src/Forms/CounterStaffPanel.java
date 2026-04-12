package Forms;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class CounterStaffPanel extends JPanel {
	final int WIDTH = 1000;
	final int HEIGHT = 750;
	final Font DEFAULT_FONT = new Font("Serif", Font.PLAIN, 24);
	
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
	private JPanel profileTitleLabel;
	private JLabel profileNameLabel;
	private JLabel profileEmailLabel;
	private JLabel profileContactLabel;
	// Manage Customer
	private JPanel CustomerPanel;
	
	public CounterStaffPanel() {
		this.setSize(WIDTH, HEIGHT);
		this.setLayout(null);
		initializeComponets();
	}
	
	public static void main(String[] args) {
		JFrame window = new JFrame();
		CounterStaffPanel counterStaffPanel = new CounterStaffPanel();
		window.setTitle("Counter Staff");
		window.setSize(1000, 750);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setVisible(true);
		window.setLayout(null);
		window.add(counterStaffPanel);
		counterStaffPanel.setVisible(true);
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
		
		profileNameLabel = new JLabel("Profile");
		profileNameLabel.setLocation(20, 20);
		profileNameLabel.setSize(740, 100);
		profilePanel.add(profileNameLabel);
		
		profileNameLabel = new JLabel("Name : ???");
		profileNameLabel.setLocation(20, 140);
		profileNameLabel.setSize(200, 50);
		profilePanel.add(profileNameLabel);
		
		profileEmailLabel = new JLabel("Email : ???");
		profileEmailLabel.setLocation(20, 210);
		profileEmailLabel.setSize(200, 50);
		profilePanel.add(profileEmailLabel);
		
		profileContactLabel = new JLabel("Contact : ???");
		profileContactLabel.setLocation(20, 280);
		profileContactLabel.setSize(200, 50);
		profilePanel.add(profileContactLabel);
	}
}
