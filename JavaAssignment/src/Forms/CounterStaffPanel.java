package Forms;
import java.util.*;
import java.util.function.Supplier;

import Classes.*;
import javax.swing.*;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class CounterStaffPanel extends JPanel {
	// Panel basic setting
	final int WIDTH = 1000;
	final int HEIGHT = 750;
	final Color BACKGROUND_COLOR = new Color(240, 248, 255);
	final Color PANEL_COLOR = new Color(210, 228, 245);
	final Color SKY_BLUE = new Color(135, 206, 235);
	final Color BUTTON_COLOR = new Color(220,255,255);
	
	final Font DEFAULT_FONT = new Font("Verdana", Font.PLAIN, 15);
	final Font DEFAULT_BOLD = new Font("Verdana", Font.BOLD, 16);
	final Font TITLE_FONT = new Font("Verdana", Font.BOLD, 30);
	final Font SMALL_FONT = new Font("Verdana", Font.PLAIN, 12);
	
	private CounterStaff user;
	
	// Form Components
	private JLabel profileTitle;
	
	// Menu
	private JPanel menuPanel;
	private JButton profilePanelButton;
	private JButton customerPanelButton;
	private JButton appointmentPanelButton;
	private JButton paymentPanelButton;
	private JButton logoutButton;
	
	// Profile Main Panel
	private JPanel profilePanel;
	private JLabel profileTitleLabel;
	private JLabel profileDescriptionLabel;
	private JLabel profileNameLabel;
	private JLabel profileEmailLabel;
	private JLabel profileContactLabel;
	
	private JTextField profileTbName;
	private JTextField profileTbEmail;
	private JTextField profileTbContact;
	
	private JButton profileEditButton;
	private JButton profileSaveButton;
	private JButton profileCancelButton;
	private JButton profileChangePasswordButton;
	
	// Profile Change Password Panel
	private JPanel profilePasswordPanel;
	private JLabel profilePasswordTitleLabel;
	private JLabel profilePasswordDescriptionLabel;
	private JLabel profilePasswordLabel1;
	private JLabel profilePasswordLabel2;
	
	private JTextField profileTbPassword1;
	private JTextField profileTbPassword2;
	
	private JButton profileChangePasswordSaveButton;
	private JButton profileChangePasswordCancelButton;
	
	// Manage Customer
	private JPanel customerPanel;
	private JLabel customerNameFilterLabel;
	private JTextField customerNameFilterText;
	private JButton filterCustomerNameButton;
	private JTable customerTable;
	
	// Notification
	private JPanel notificationPanel;
	
	// Panel & ID Pair
	static record Pair<K, P>(K key, P value) {};
	
	final List<Pair<Integer, Supplier<JPanel>>> panelsWithID = List.of(
		    new Pair<>(0, () -> profilePanel),
		    new Pair<>(1, () -> profilePasswordPanel),
		    new Pair<>(2, () -> notificationPanel),
		    new Pair<>(3, () -> customerPanel)
		);
	
	
	public CounterStaffPanel(User counterStaff) {
		user = (CounterStaff)counterStaff;
		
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
	
	private void changePanel(int id) {
		for(Pair<Integer, Supplier<JPanel>> pair : panelsWithID) {
			if(pair.key == id) pair.value.get().setVisible(true);
			else pair.value.get().setVisible(false);
		}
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
		menuPanel.setBackground(PANEL_COLOR);
		menuPanel.setLayout(null);
		this.add(menuPanel);
		
		profilePanel = new JPanel();
		profilePanel.setLocation(190, 20);
		profilePanel.setSize(780, 670);
		profilePanel.setBackground(PANEL_COLOR);
		profilePanel.setLayout(null);
		profilePanel.setVisible(false);
		this.add(profilePanel);
		
		profilePasswordPanel = new JPanel();
		profilePasswordPanel.setLocation(190, 20);
		profilePasswordPanel.setSize(780, 670);
		profilePasswordPanel.setBackground(PANEL_COLOR);
		profilePasswordPanel.setLayout(null);
		profilePasswordPanel.setVisible(false);
		this.add(profilePasswordPanel);
		
		customerPanel = new JPanel();
		customerPanel.setLocation(190, 20);
		customerPanel.setSize(780, 670);
		customerPanel.setBackground(PANEL_COLOR);
		customerPanel.setLayout(null);
		customerPanel.setVisible(false);
		this.add(customerPanel);

		// Menu Panel Components
		
		profilePanelButton = new JButton("Profile");
		profilePanelButton.setFont(DEFAULT_FONT);
		profilePanelButton.setLocation(20, 20);
		profilePanelButton.setSize(110, 50);
		profilePanelButton.addActionListener(e -> {
			changePanel(0);
		});
		menuPanel.add(profilePanelButton);
		
		customerPanelButton = new JButton("Notification");
		customerPanelButton.setFont(DEFAULT_FONT);
		customerPanelButton.setLocation(20, 90);
		customerPanelButton.setSize(110, 50);
		customerPanelButton.addActionListener(e -> {
			changePanel(2);
		});
		menuPanel.add(customerPanelButton);
		
		customerPanelButton = new JButton("Customer");
		customerPanelButton.setFont(DEFAULT_FONT);
		customerPanelButton.setLocation(20, 90);
		customerPanelButton.setSize(110, 50);
		customerPanelButton.addActionListener(e -> {
			changePanel(3);
		});
		menuPanel.add(customerPanelButton);
		
		appointmentPanelButton = new JButton("Appointments");
		appointmentPanelButton.setFont(DEFAULT_FONT);
		appointmentPanelButton.setLocation(20, 160);
		appointmentPanelButton.setSize(110, 50);
		customerPanelButton.addActionListener(e -> {
			
		});
		menuPanel.add(appointmentPanelButton);
		
		paymentPanelButton = new JButton("Payment");
		paymentPanelButton.setFont(DEFAULT_FONT);
		paymentPanelButton.setLocation(20, 230);
		paymentPanelButton.setSize(110, 50);
		customerPanelButton.addActionListener(e -> {
			
		});
		menuPanel.add(paymentPanelButton);
		
		logoutButton = new JButton("Logout");
		logoutButton.setFont(DEFAULT_FONT);
		logoutButton.setLocation(20, 420);
		logoutButton.setSize(110, 50);
		menuPanel.add(logoutButton);
		
		// Customer Panel Components
		
		customerNameFilterLabel = new JLabel("Customer : ");
		customerNameFilterLabel.setFont(DEFAULT_FONT);
		customerNameFilterLabel.setLocation(20,20);
		customerNameFilterLabel.setSize(80, 40);
		customerPanel.add(customerNameFilterLabel);
		
		customerNameFilterText = new JTextField();
		customerNameFilterText.setFont(DEFAULT_FONT);
		customerNameFilterText.setLocation(100,20);
		customerNameFilterText.setSize(400, 40);
		customerNameFilterText.addActionListener(e -> {
			
		});
		customerPanel.add(customerNameFilterText);
		
		filterCustomerNameButton = new JButton("Search");
		filterCustomerNameButton.setFont(DEFAULT_FONT);
		filterCustomerNameButton.setLocation(600,20);
		filterCustomerNameButton.setSize(100, 40);
		filterCustomerNameButton.addActionListener(e -> {
			
		});
		customerPanel.add(filterCustomerNameButton);
		
		initializeComponentsProfile(user);
		initializeComponentsProfilePassword(user);
	}

	//switches between editing info and normal view(change password and edit) instead of save and cancel
	private void changeVisibilityForProfile() {
		profileTbName.setEditable(!profileTbName.isEditable());
		profileTbEmail.setEditable(!profileTbEmail.isEditable());
		profileTbContact.setEditable(!profileTbContact.isEditable());
		profileSaveButton.setVisible(!profileSaveButton.isVisible());
		profileCancelButton.setVisible(!profileCancelButton.isVisible());
		profileEditButton.setVisible(!profileEditButton.isVisible());
		profileChangePasswordButton.setVisible(!profileChangePasswordButton.isVisible());
	}
	
	//load customer's profile details
	private void loadProfileInfo(CounterStaff user) {
		profileTbName.setText(user.GetName());
		profileTbEmail.setText(user.GetEmail());
		profileTbContact.setText(user.GetContact());
	}
	
	private void initializeComponentsProfile(CounterStaff user) {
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
		//edit user
		profileEditButton = new JButton("Edit");
		profileEditButton.setSize(120,50);
		profileEditButton.setLocation(640, 350);
		profileEditButton.setFont(DEFAULT_FONT);
		profileEditButton.setVisible(true);
		FileManager.addHoverEffect(profileEditButton, BUTTON_COLOR);
		profileEditButton.addActionListener(e ->{
			changeVisibilityForProfile();
		});
		profilePanel.add(profileEditButton);
		//save
		profileSaveButton = new JButton("Save");
		profileSaveButton.setSize(120, 50);
		profileSaveButton.setLocation(500, 350);
		profileSaveButton.setFont(DEFAULT_FONT);
		FileManager.addHoverEffect(profileSaveButton, BUTTON_COLOR);
		profileSaveButton.setVisible(false);
		profileSaveButton.addActionListener(e ->{//check format
			if (!FileManager.checkValidName(profileTbName.getText())) {return;}
			else if (!FileManager.checkValidEmail(profileTbEmail.getText())) {return;}
			else if (!FileManager.checkValidContact(profileTbContact.getText())) {return;}
			else if (!FileManager.checkRepeatingEmailOtherThanUser(user,profileTbEmail.getText())) {return;}
			else {
				user.SetName(profileTbName.getText());
				user.SetContact(profileTbContact.getText());
				user.SetEmail(profileTbEmail.getText());
				FileManager.editUser(user); //update
				JOptionPane.showMessageDialog(null, "Profile Changed Successfully!", "Success!", 1);
				changeVisibilityForProfile();
			}
		});
		profilePanel.add(profileSaveButton);
		//cancel any changes
		profileCancelButton = new JButton("Cancel");
		profileCancelButton.setSize(120, 50);
		profileCancelButton.setLocation(640, 350);
		profileCancelButton.setFont(DEFAULT_FONT);
		profileCancelButton.setVisible(false);
		FileManager.addHoverEffect(profileCancelButton, BUTTON_COLOR);
		profileCancelButton.addActionListener(e ->{
			changeVisibilityForProfile();
			loadProfileInfo(user);
		});
		profilePanel.add(profileCancelButton);
		//opens change password panel
		profileChangePasswordButton = new JButton("<html><center>Change Password</center></html>");
		profileChangePasswordButton.setSize(120, 50);
		profileChangePasswordButton.setLocation(500, 350);
		profileChangePasswordButton.setFont(DEFAULT_FONT);
		profileChangePasswordButton.setVisible(true);
		FileManager.addHoverEffect(profileChangePasswordButton, BUTTON_COLOR);
		profileChangePasswordButton.addActionListener(e ->{
			changePanel(1);
		});
		profilePanel.add(profileChangePasswordButton);
		loadProfileInfo(user);
	}
	
	//ChangePassword Panel
	private void initializeComponentsProfilePassword(CounterStaff user) {
		profilePasswordTitleLabel = new JLabel("Profile");
		profilePasswordTitleLabel.setLocation(20,0);
		profilePasswordTitleLabel.setSize(200,50);
		profilePasswordTitleLabel.setFont(TITLE_FONT);
		profilePasswordTitleLabel.setVisible(true);
		profilePasswordPanel.add(profilePasswordTitleLabel);
		
		profilePasswordDescriptionLabel = new JLabel("Change New Password");
		profilePasswordDescriptionLabel.setLocation(20, 30);
		profilePasswordDescriptionLabel.setSize(200, 50);
		profilePasswordDescriptionLabel.setFont(DEFAULT_FONT);
		profilePasswordDescriptionLabel.setVisible(true);
		profilePasswordPanel.add(profilePasswordDescriptionLabel);
		
		profilePasswordLabel1 = new JLabel("New Password :");
		profilePasswordLabel1.setLocation(20, 70);
		profilePasswordLabel1.setSize(200, 50);
		profilePasswordLabel1.setFont(DEFAULT_FONT);
		profilePasswordLabel1.setVisible(true);
		profilePasswordPanel.add(profilePasswordLabel1);
		
		profileTbPassword1 = new JTextField();
		profileTbPassword1.setSize(740, 30);
		profileTbPassword1.setLocation(20, 110);
		profileTbPassword1.setFont(DEFAULT_FONT);
		profileTbPassword1.setVisible(true);
		profilePasswordPanel.add(profileTbPassword1);
		
		profilePasswordLabel2 = new JLabel("Confirm New Password:");
		profilePasswordLabel2.setLocation(20, 150);
		profilePasswordLabel2.setSize(200, 50);
		profilePasswordLabel2.setFont(DEFAULT_FONT);
		profilePasswordLabel2.setVisible(true);
		profilePasswordPanel.add(profilePasswordLabel2);
		
		profileTbPassword2 = new JTextField();
		profileTbPassword2.setSize(740, 30);
		profileTbPassword2.setLocation(20, 190);
		profileTbPassword2.setFont(DEFAULT_FONT);
		profileTbPassword2.setVisible(true);
		profilePasswordPanel.add(profileTbPassword2);
		//html is used as a method to wrap text to show longer messages
		profileChangePasswordSaveButton = new JButton("<html><center>Save Password</center></html>");
		profileChangePasswordSaveButton.setSize(120, 50);
		profileChangePasswordSaveButton.setLocation(500, 350);
		profileChangePasswordSaveButton.setFont(DEFAULT_FONT);
		profileChangePasswordSaveButton.setVisible(true);
		FileManager.addHoverEffect(profileChangePasswordSaveButton, BUTTON_COLOR);
		profileChangePasswordSaveButton.addActionListener(e ->{
			if (!FileManager.checkSamePassword(profileTbPassword1.getText(), profileTbPassword2.getText())){return;}
			else {
				if (JOptionPane.showConfirmDialog(null, "Are you sure you want to change password?", "Change Password?", 2) ==0) {
					user.SetPassword(profileTbPassword1.getText());
					FileManager.editUser(user);//update
					JOptionPane.showMessageDialog(null, "Passwords Changed Successfully!", "Success!", 1);
					changePanel(0);;
					profileTbPassword1.setText(null);//resets
					profileTbPassword2.setText(null);
				}
				//nothing happens if clicked no in message box
			}
		});
		profilePasswordPanel.add(profileChangePasswordSaveButton);
		//cancel any changes
		profileChangePasswordCancelButton = new JButton("Cancel");
		profileChangePasswordCancelButton.setSize(120,50);
		profileChangePasswordCancelButton.setLocation(640, 350);
		profileChangePasswordCancelButton.setFont(DEFAULT_FONT);
		profileChangePasswordCancelButton.setVisible(true);
		FileManager.addHoverEffect(profileChangePasswordCancelButton, BUTTON_COLOR);
		profileChangePasswordCancelButton.addActionListener(e ->{
			changePanel(0);
			loadProfileInfo(user);
			profileTbPassword1.setText(null);//reset
			profileTbPassword2.setText(null);
		});
		profilePasswordPanel.add(profileChangePasswordCancelButton);
	}
}
