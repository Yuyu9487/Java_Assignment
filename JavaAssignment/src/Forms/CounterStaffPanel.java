package Forms;
import java.util.*;
import java.util.function.Supplier;

import Classes.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Event;
import java.awt.Font;
import java.awt.event.ActionEvent;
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
	
	// Main Panel Components
	private ImageIcon menuImage;
	private JLabel menuImageLabel;
	
	// Menu
	private JPanel menuPanel;
	private JButton profilePanelButton;
	private JButton notificationPanelButton;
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
	
	// Notification
	private JPanel notificationPanel;
	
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
	private JButton customerNameFilterButton;
	private JTable customerTable;
	private JScrollPane customerTableScroll;
	private JButton customerAppointmentsButton;
	private JButton customerPaymentsButton;
	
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
			if(pair.value.get() == null) {
				System.out.println(pair.key());
				return;
			}
			if(pair.key == id) pair.value.get().setVisible(true);
			else pair.value.get().setVisible(false);
		}
	}
	
	private void setBasicPanel(JPanel panel) {
		panel.setLocation(190, 20);
		panel.setSize(780, 670);
		panel.setBackground(PANEL_COLOR);
		panel.setLayout(null);
		panel.setVisible(false);
		this.add(panel);
	}
	
	private void initializeComponets() {
		// Main panel components
		menuImage = new ImageIcon();
		menuImageLabel = new JLabel();
		menuImageLabel.setBounds(20, 20,150,150);
		FileManager.loadLabelImages("src/Images/logo.png",menuImage,menuImageLabel);
		this.add(menuImageLabel);
		
		// Panels
		
		menuPanel = new JPanel();
		menuPanel.setLocation(20, 190);
		menuPanel.setSize(150, 500);
		menuPanel.setBackground(PANEL_COLOR);
		menuPanel.setLayout(null);
		this.add(menuPanel);
		
		profilePanel = new JPanel();
		setBasicPanel(profilePanel);
		
		profilePasswordPanel = new JPanel();
		setBasicPanel(profilePasswordPanel);
		
		notificationPanel = new JPanel();
		setBasicPanel(notificationPanel);
		
		customerPanel = new JPanel();
		setBasicPanel(customerPanel);
		
		// other initialize panel fuction
		initializeMenuComponents();
		initializeComponentsProfile();
		initializeComponentsProfilePassword();
		initializeComponentsCustomer();
	}
	
	private void initializeMenuComponents() {
		profilePanelButton = new JButton("Profile");
		profilePanelButton.setFont(DEFAULT_FONT);
		profilePanelButton.setLocation(20, 20);
		profilePanelButton.setSize(110, 50);
		FileManager.addHoverEffect(profilePanelButton, BUTTON_COLOR);
		profilePanelButton.addActionListener(e -> {
			changePanel(0);
		});
		menuPanel.add(profilePanelButton);
		
		notificationPanelButton = new JButton("Notification");
		notificationPanelButton.setFont(DEFAULT_FONT);
		notificationPanelButton.setLocation(20, 90);
		notificationPanelButton.setSize(110, 50);
		FileManager.addHoverEffect(notificationPanelButton, BUTTON_COLOR);
		notificationPanelButton.addActionListener(e -> {
			changePanel(2);
		});
		menuPanel.add(notificationPanelButton);
		
		customerPanelButton = new JButton("Customer");
		customerPanelButton.setFont(DEFAULT_FONT);
		customerPanelButton.setLocation(20, 160);
		customerPanelButton.setSize(110, 50);
		FileManager.addHoverEffect(customerPanelButton, BUTTON_COLOR);
		customerPanelButton.addActionListener(e -> {
			changePanel(3);
			loadCustomerTable(e);
		});
		menuPanel.add(customerPanelButton);
		
		appointmentPanelButton = new JButton("Appointments");
		appointmentPanelButton.setFont(DEFAULT_FONT);
		appointmentPanelButton.setLocation(20, 230);
		appointmentPanelButton.setSize(110, 50);
		FileManager.addHoverEffect(appointmentPanelButton, BUTTON_COLOR);
		customerPanelButton.addActionListener(e -> {
			
		});
		menuPanel.add(appointmentPanelButton);
		
		paymentPanelButton = new JButton("Payment");
		paymentPanelButton.setFont(DEFAULT_FONT);
		paymentPanelButton.setLocation(20, 300);
		paymentPanelButton.setSize(110, 50);
		FileManager.addHoverEffect(paymentPanelButton, BUTTON_COLOR);
		customerPanelButton.addActionListener(e -> {
			
		});
		menuPanel.add(paymentPanelButton);
		
		logoutButton = new JButton("Logout");
		logoutButton.setFont(DEFAULT_FONT);
		logoutButton.setLocation(20, 420);
		logoutButton.setSize(110, 50);
		FileManager.addHoverEffect(logoutButton, BUTTON_COLOR);
		logoutButton.addActionListener(e -> {
			
		});
		menuPanel.add(logoutButton);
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
	private void loadProfileInfo() {
		profileTbName.setText(user.GetName());
		profileTbEmail.setText(user.GetEmail());
		profileTbContact.setText(user.GetContact());
	}
	
	private void initializeComponentsProfile() {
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
			loadProfileInfo();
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
		loadProfileInfo();
	}
	
	//ChangePassword Panel
	private void initializeComponentsProfilePassword() {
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
			loadProfileInfo();
			profileTbPassword1.setText(null);//reset
			profileTbPassword2.setText(null);
		});
		profilePasswordPanel.add(profileChangePasswordCancelButton);
	}
	
	private void loadCustomerTable(ActionEvent e) { 
        String filterName = customerNameFilterText.getText();
        DefaultTableModel table = null;
        
        if(filterName == null || filterName.isBlank()) table = user.getCustomrTable();
        else table = user.getCustomrTable(filterName);
        
        if(table != null) {
        	customerTable.setModel(table);
        	customerTable.getColumnModel().getColumn(0).setPreferredWidth(45);
        	customerTable.getColumnModel().getColumn(1).setPreferredWidth(200);
        	customerTable.getColumnModel().getColumn(2).setPreferredWidth(300);
        	customerTable.getColumnModel().getColumn(3).setPreferredWidth(300);
        }
	}
	
	private void initializeComponentsCustomer() {
		customerNameFilterLabel = new JLabel("Customer : ");
		customerNameFilterLabel.setFont(DEFAULT_FONT);
		customerNameFilterLabel.setLocation(20,20);
		customerNameFilterLabel.setSize(100, 40);
		customerPanel.add(customerNameFilterLabel);
		
		customerNameFilterText = new JTextField();
		customerNameFilterText.setFont(DEFAULT_FONT);
		customerNameFilterText.setLocation(120,20);
		customerNameFilterText.setSize(520, 40);
		customerNameFilterText.addActionListener(e -> loadCustomerTable(e));
		customerPanel.add(customerNameFilterText);
		
		customerNameFilterButton = new JButton("Search");
		customerNameFilterButton.setFont(DEFAULT_FONT);
		customerNameFilterButton.setLocation(660,20);
		customerNameFilterButton.setSize(100, 40);
		FileManager.addHoverEffect(customerNameFilterButton, BUTTON_COLOR);
		customerNameFilterButton.addActionListener(e -> loadCustomerTable(e));
		customerPanel.add(customerNameFilterButton);
		
		customerTable = new JTable();
		customerTable.setVisible(true);
		customerTable.setRowSelectionAllowed(true);
		customerTable.getTableHeader().setReorderingAllowed(false);
		customerTable.getTableHeader().setResizingAllowed(false);	
		customerTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);//prevent column squeezing tightly
		customerTable.setRowHeight(25);
		customerTable.setFont(DEFAULT_FONT);
		customerTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);//prevent multiple selection
		
		customerTableScroll = new JScrollPane(customerTable);
		customerTableScroll.setBounds(20, 105, 740, 475);
		customerTableScroll.setVisible(true);
		customerTableScroll.getViewport().setBackground(BACKGROUND_COLOR);
		customerPanel.add(customerTableScroll);
		
		customerAppointmentsButton = new JButton("Appointment");
		customerAppointmentsButton.setFont(DEFAULT_FONT);
		customerAppointmentsButton.setLocation(520,590);
		customerAppointmentsButton.setSize(120, 40);
		FileManager.addHoverEffect(customerAppointmentsButton, BUTTON_COLOR);
		customerAppointmentsButton.addActionListener(e -> {});
		customerPanel.add(customerAppointmentsButton);
		
		customerPaymentsButton = new JButton("Payment");
		customerPaymentsButton.setFont(DEFAULT_FONT);
		customerPaymentsButton.setLocation(660,590);
		customerPaymentsButton.setSize(100, 40);
		FileManager.addHoverEffect(customerPaymentsButton, BUTTON_COLOR);
		customerPaymentsButton.addActionListener(e -> {});
		customerPanel.add(customerPaymentsButton);
	}
	
	private void initializeComponentsAppointment() {
		
	}
}
