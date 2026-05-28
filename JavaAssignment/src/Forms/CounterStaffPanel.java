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
	
	private CounterStaff user;
	
	private int selectedCustomerID = -1;
	private int selectedAppointmentID = -1;
	private int selectedPaymentID = -1;
	
	// Main Panel Components
	private ImageIcon menuImage;
	private JLabel menuImageLabel;
	
	// Menu
	private JPanel menuPanel;
	private JButton profilePanelButton;
	private JButton notificationPanelButton;
	private JButton customerPanelButton;
	private JButton appointmentPanelButton;
	private JButton logoutButton;
	
	// All Panel
	private JPanel profilePanel;
	private JPanel profilePasswordPanel;
	private JPanel notificationPanel;
	private JPanel customerPanel;
	private CreateCustomerPanel createCustomerPanel;
	private EditCustomerPanel editCustomerPanel;
	private JPanel appointmentPanel;
	private JPanel paymentPanel;
	private CreateAppointmentPanel createAppointmentPanel;
	private EditAppointmentPanel editAppointmentPanel;
	private ViewCustomerCommentPanel viewCustomerCommentPanel;
	private ReceiptPanel receiptPanel;
	
	// Profile Main Panel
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
	private JLabel profilePasswordTitleLabel;
	private JLabel profilePasswordDescriptionLabel;
	private JLabel profilePasswordLabel1;
	private JLabel profilePasswordLabel2;
	
	private JPasswordField profileTbPassword1;
	private JPasswordField profileTbPassword2;

	private JButton profileShowPasswordButton1;
	private JButton profileShowPasswordButton2;
	private JButton profileChangePasswordSaveButton;
	private JButton profileChangePasswordCancelButton;
	
	// Notification
	private JPanel notificationContainer;
	private JLabel notificationTitleLabel;
	private ImageIcon notificationTypeImage;
	private JLabel notificationTypeLabel;
	private JLabel notificationHeaderLabel;
	private JLabel notificationDetailsLabel;

	private ImageIcon notificationRefreshImage;
	private JButton notificationRefreshButton;
	
	private JScrollPane notificationScroll;
	
	// Customer Panel
	private JLabel customerTitleLabel;
	private JLabel customerNameFilterLabel;
	private JTextField customerNameFilterText;
	
	private JButton customerSearchButton;
	private JButton customerCreateButton;
	private JButton customerEditButton;
	private JButton customerDeleteButton;
	private JButton customerAppointmentsButton;
	private JButton customerPaymentsButton;
	
	private JTable customerTable;
	private JScrollPane customerTableScroll;
	
	// Appointment
	private JLabel appointmentTitleLabel;
	private JLabel filterAppointmentStatusLabel;
	private JLabel filterPaymentStatusLabel;
	private JLabel appointmnetCustomerNameFilterLabel;
	
	private JTextField appointmnetCustomerNameFilterText;
	
	private JComboBox<String> cmbFilterAppointmentStatus;
	private JComboBox<String> cmbFilterPaymentStatus;

	private JButton appointmentSearchButton;
	private JButton appointmentCreateButton;
	private JButton appointmentEditButton;
	private JButton appointmentDeleteButton;
	private JButton viewCommentButton;
	
	private JTable appointmentTable;
	private JScrollPane appointmentScroll;
	
	// Payment
	private JLabel paymentTitleLabel;
	private JLabel paymentCustomerLabel;
	private JLabel paymentFilterStatusLabel;
	private JComboBox<String> cmbPaymentFilterStatus;
	private JButton generateReceiptButton;

	private JTable paymentTable;	
	private JScrollPane paymentScroll;
	
	// Panel & ID Pair
	static record Pair<K, P>(K key, P value) {};
	final List<Pair<Integer, Supplier<JPanel>>> panelsWithID = List.of(
		    new Pair<>(0, () -> profilePanel),
		    new Pair<>(1, () -> profilePasswordPanel),
		    new Pair<>(2, () -> notificationPanel),
		    new Pair<>(3, () -> customerPanel),
		    new Pair<>(4, () -> appointmentPanel),
		    new Pair<>(5, () -> paymentPanel),
		    new Pair<>(6, () -> createCustomerPanel),
		    new Pair<>(7, () -> editCustomerPanel),
		    new Pair<>(8, () -> createAppointmentPanel),
		    new Pair<>(9, () -> editAppointmentPanel),
		    new Pair<>(10, () -> viewCustomerCommentPanel),
		    new Pair<>(11, () -> receiptPanel)
		);
	
	public void changePanel(int id) {
		for(Pair<Integer, Supplier<JPanel>> pair : panelsWithID) {
			if(pair.key == id) pair.value.get().setVisible(true);
			else pair.value.get().setVisible(false);
		}
	}
	
	public CounterStaffPanel(User counterStaff) {
		user = (CounterStaff)counterStaff;
		
		this.setSize(WIDTH, HEIGHT);
		this.setLayout(null);
		initializeComponets();
		JFrame window = new JFrame();
		window.setTitle("Counter Staff");
		window.setSize(1000, 750);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBackground(BACKGROUND_COLOR);
		window.setVisible(true);
		window.setLayout(null);
		window.add(this);
		this.setVisible(true);
	}
	
	public static void main(String[] args) {
	}
	
	public CounterStaff getCounterStaff() {
		return user;
	}
	
	private void setfunctionPanel(JPanel panel) {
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
		setfunctionPanel(profilePanel);
		
		profilePasswordPanel = new JPanel();
		setfunctionPanel(profilePasswordPanel);
		
		notificationPanel = new JPanel();
		setfunctionPanel(notificationPanel);
		
		customerPanel = new JPanel();
		setfunctionPanel(customerPanel);
		
		createCustomerPanel = new CreateCustomerPanel(this);
		setfunctionPanel(createCustomerPanel);
		
		appointmentPanel = new JPanel();
		setfunctionPanel(appointmentPanel);
		
		paymentPanel = new JPanel();
		setfunctionPanel(paymentPanel);
		
		editCustomerPanel = new EditCustomerPanel(this);
		setfunctionPanel(editCustomerPanel);
		
		createAppointmentPanel = new CreateAppointmentPanel(this);
		setfunctionPanel(createAppointmentPanel);
		
		editAppointmentPanel = new EditAppointmentPanel(this);
		setfunctionPanel(editAppointmentPanel);
		
		viewCustomerCommentPanel = new ViewCustomerCommentPanel(this);
		setfunctionPanel(viewCustomerCommentPanel);
		
		receiptPanel = new ReceiptPanel(this);
		setfunctionPanel(receiptPanel);
		
		// other initialize panel fuction
		initializeMenuComponents();
		initializeComponentsProfile();
		initializeComponentsProfilePassword();
		initializeNotification();
		initializeComponentsCustomer();
		initializeComponentsAppointment();
		initializeComponentsPayment();
	}
	
	private void initializeMenuComponents() {
		profilePanelButton = new JButton("Profile");
		profilePanelButton.setFont(DEFAULT_FONT);
		profilePanelButton.setLocation(10, 20);
		profilePanelButton.setSize(130, 50);
		FileManager.addHoverEffect(profilePanelButton, BUTTON_COLOR);
		profilePanelButton.addActionListener(e -> {
			changePanel(0);
		});
		menuPanel.add(profilePanelButton);
		
		notificationPanelButton = new JButton("Notification");
		notificationPanelButton.setFont(DEFAULT_FONT);
		notificationPanelButton.setLocation(10, 90);
		notificationPanelButton.setSize(130, 50);
		FileManager.addHoverEffect(notificationPanelButton, BUTTON_COLOR);
		notificationPanelButton.addActionListener(e -> {
			changePanel(2);
		});
		menuPanel.add(notificationPanelButton);
		
		customerPanelButton = new JButton("Customer");
		customerPanelButton.setFont(DEFAULT_FONT);
		customerPanelButton.setLocation(10, 160);
		customerPanelButton.setSize(130, 50);
		FileManager.addHoverEffect(customerPanelButton, BUTTON_COLOR);
		customerPanelButton.addActionListener(e -> {
			changePanel(3);
			loadCustomerTable(e);
		});
		menuPanel.add(customerPanelButton);
		
		appointmentPanelButton = new JButton("Appointments");
		appointmentPanelButton.setFont(DEFAULT_FONT);
		appointmentPanelButton.setLocation(10, 230);
		appointmentPanelButton.setSize(130, 50);
		FileManager.addHoverEffect(appointmentPanelButton, BUTTON_COLOR);
		appointmentPanelButton.addActionListener(e -> {
			changePanel(4);
			loadAppointmentTable(e);
		});
		menuPanel.add(appointmentPanelButton);
		
		logoutButton = new JButton("Logout");
		logoutButton.setFont(DEFAULT_FONT);
		logoutButton.setLocation(10, 420);
		logoutButton.setSize(130, 50);
		FileManager.addHoverEffect(logoutButton, BUTTON_COLOR);
		logoutButton.addActionListener(e -> {
			if (JOptionPane.showConfirmDialog(null, "Do you want to Logout?", "Logout Confirm", JOptionPane.YES_NO_OPTION) == 0){
				JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
				frame.dispose();
				new HomePanel();
			}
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
				JOptionPane.showMessageDialog(null, "Profile Changed Successfully!", "Success!", JOptionPane.INFORMATION_MESSAGE);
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
		
		profileTbPassword1 = new JPasswordField();
		profileTbPassword1.setSize(700, 30);
		profileTbPassword1.setLocation(20, 110);
		profileTbPassword1.setFont(DEFAULT_FONT);
		profileTbPassword1.setVisible(true);
		profilePasswordPanel.add(profileTbPassword1);
		
		profileShowPasswordButton1 = new JButton();
		profileShowPasswordButton1.setSize(30, 30);
		profileShowPasswordButton1.setLocation(730, 110);
		FileManager.addPasswordToggle(profileTbPassword1, profileShowPasswordButton1, BUTTON_COLOR);
		profilePasswordPanel.add(profileShowPasswordButton1);
		
		profilePasswordLabel2 = new JLabel("Confirm New Password:");
		profilePasswordLabel2.setLocation(20, 150);
		profilePasswordLabel2.setSize(200, 50);
		profilePasswordLabel2.setFont(DEFAULT_FONT);
		profilePasswordLabel2.setVisible(true);
		profilePasswordPanel.add(profilePasswordLabel2);
		
		profileTbPassword2 = new JPasswordField();
		profileTbPassword2.setSize(700, 30);
		profileTbPassword2.setLocation(20, 190);
		profileTbPassword2.setFont(DEFAULT_FONT);
		profileTbPassword2.setVisible(true);
		profilePasswordPanel.add(profileTbPassword2);
		
		profileShowPasswordButton2 = new JButton();
		profileShowPasswordButton2.setSize(30, 30);
		profileShowPasswordButton2.setLocation(730, 190);
		FileManager.addPasswordToggle(profileTbPassword2, profileShowPasswordButton2, BUTTON_COLOR);
		profilePasswordPanel.add(profileShowPasswordButton2);
		
		//html is used as a method to wrap text to show longer messages
		profileChangePasswordSaveButton = new JButton("<html><center>Save Password</center></html>");
		profileChangePasswordSaveButton.setSize(120, 50);
		profileChangePasswordSaveButton.setLocation(500, 350);
		profileChangePasswordSaveButton.setFont(DEFAULT_FONT);
		profileChangePasswordSaveButton.setVisible(true);
		FileManager.addHoverEffect(profileChangePasswordSaveButton, BUTTON_COLOR);
		profileChangePasswordSaveButton.addActionListener(e ->{
			if (!FileManager.checkSamePassword(new String(profileTbPassword1.getPassword()), new String(profileTbPassword2.getPassword()))){return;}
			else {
				user.editPassword(new String(profileTbPassword1.getPassword()), new String(profileTbPassword2.getPassword()));
				changePanel(0);
				profileTbPassword1.setText(null);
				profileTbPassword2.setText(null);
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
	
	private void loadNotification() {
		List<Appointment> appointments = FileManager.readAppointments();
		List<String> notificationHeader = new ArrayList<String>(); //header
		List<String> notificationDetail = new ArrayList<String>(); //details
		List<String> notificationImagePath = new ArrayList<String>(); //icon for notification type
		List<Appointment> notificationAppointments = new ArrayList<>();
		
		for (Appointment a : appointments) { //generating notification contents
			if (a.getCounterStaffId() == user.GetId()) {
				Comment comment = FileManager.readCommentByAppointmentId(a.getAppointmentId());
				Payment payment = FileManager.getPaymentByAppointmentId(a.getAppointmentId());
				if (comment.getRating() > 0 && comment.hasChecked() == false) {
					notificationHeader.add("New Comment Created");
					notificationDetail.add("A new comment has been created for you!");
					notificationImagePath.add("src/Images/comment.png");
					notificationAppointments.add(a);
					comment.setChecked(true);
					FileManager.editComment(comment);
				}
				if (payment.getStatus() == true && payment.hasChecked() == false) {
					notificationHeader.add("Payment Paid");
					notificationDetail.add("A payment has been paid!");
					notificationImagePath.add("src/Images/payment.png");
					notificationAppointments.add(a);
					payment.setChecked(true);
					FileManager.editPayment(payment);
				}
			}
		}
		
		//for storing each notification panel
		notificationContainer = new JPanel();
		notificationContainer.setLayout(null);
		notificationContainer.setBackground(BACKGROUND_COLOR);
		
		//display the container
		notificationScroll = new JScrollPane(notificationContainer);
		notificationScroll.setBounds(20, 50, 740, 520);
		notificationScroll.setVisible(true);
		notificationScroll.getViewport().setBackground(BACKGROUND_COLOR);
		
		if (!notificationHeader.isEmpty()) {
			int y = 20;
			// Create a panel for each notification
			for (int i = 0; i < notificationHeader.size(); i++) {
				final int currentIndex = i;  //because i is constantly changing, this can store it
				JPanel notifyPanel = new JPanel();
				notifyPanel.setLayout(null);
				notifyPanel.setBounds(20, y, 700, 75);
				FileManager.addPanelEffect(notifyPanel, PANEL_COLOR);
				
				notificationHeaderLabel = new JLabel(notificationHeader.get(i));
				notificationHeaderLabel.setBounds(60, 5, 620, 25);
				notificationHeaderLabel.setFont(DEFAULT_BOLD);
				notificationHeaderLabel.setVisible(true);
				notifyPanel.add(notificationHeaderLabel);
				
				notificationDetailsLabel = new JLabel(notificationDetail.get(i));
				notificationDetailsLabel.setBounds(60, 25, 620, 25);
				notificationDetailsLabel.setFont(DEFAULT_FONT);
				notificationDetailsLabel.setVisible(true);
				notifyPanel.add(notificationDetailsLabel);
				
				notificationTypeImage = new ImageIcon();
				notificationTypeLabel = new JLabel();
				notificationTypeLabel.setBounds(10, 17, 40, 40);
				notifyPanel.addMouseListener(new MouseAdapter() {
			        @Override
			        public void mouseClicked(MouseEvent e) {
			        	if(notificationHeader.get(currentIndex).equals("New Comment Created")) {
			        		changePanel(10);
			        		viewCustomerCommentPanel.loadComment(notificationAppointments.get(currentIndex).getAppointmentId());
			        	} else {
							changePanel(5);
							selectedCustomerID = notificationAppointments.get(currentIndex).getCustomerId();
							loadPaymentPanel();
			        	}
			        }
				});
				notifyPanel.add(notificationTypeLabel);
				FileManager.loadLabelImages(notificationImagePath.get(i), notificationTypeImage, notificationTypeLabel);            
	            y +=85;
	            notificationContainer.add(notifyPanel);	
	        }
			//added so container is able to scroll
			notificationContainer.setPreferredSize(new Dimension(720, y + 20));
			notificationPanelButton.setText("Notifications (" + notificationHeader.size()+ ")");
		}
		else { //no notifications
			notificationDetailsLabel = new JLabel("No new notifications.");
			notificationDetailsLabel.setLocation(300,230);
			notificationDetailsLabel.setSize(500,50);
			notificationDetailsLabel.setFont(DEFAULT_BOLD);
			notificationDetailsLabel.setVisible(true);
			notificationContainer.add(notificationDetailsLabel);
			notificationPanelButton.setText("Notification (0)");
		}
		notificationPanel.add(notificationScroll);
	}
	
	private void initializeNotification() {
		notificationTitleLabel = new JLabel("Notification");
		notificationTitleLabel.setLocation(20,0);
		notificationTitleLabel.setSize(200,50);
		notificationTitleLabel.setFont(TITLE_FONT);
		notificationTitleLabel.setVisible(true);
		notificationPanel.add(notificationTitleLabel);
		
		notificationRefreshImage = new ImageIcon();
		notificationRefreshButton = new JButton();
		notificationRefreshButton.setLocation(725, 10);
		notificationRefreshButton.setSize(30, 30);
		FileManager.addHoverEffect(notificationRefreshButton, BACKGROUND_COLOR);
		FileManager.loadButtonImages("src/Images/refresh.png", notificationRefreshImage, notificationRefreshButton);
		notificationRefreshButton.addActionListener(e -> {
	        notificationPanel.remove(notificationScroll);
			loadNotification();
			notificationPanel.revalidate();
	        notificationPanel.repaint();
		});
		notificationPanel.add(notificationRefreshButton);
		
		loadNotification();
	}
	
	public void loadCustomerTable(ActionEvent e) { 
        String filterName = customerNameFilterText.getText();
        DefaultTableModel table = null;
        
        if(filterName == null || filterName.isBlank()) table = user.getUserTable(User.Customer);
        else table = user.getUserTable(User.Customer, filterName);
        
        if(table != null) {
        	customerTable.setModel(table);
        	customerTable.getColumnModel().getColumn(0).setPreferredWidth(45);
        	customerTable.getColumnModel().getColumn(1).setPreferredWidth(200);
        	customerTable.getColumnModel().getColumn(2).setPreferredWidth(300);
        	customerTable.getColumnModel().getColumn(3).setPreferredWidth(300);
        } else {
        	System.out.println("Customer Table read action ERROR !!!");
        }
	}
	
	private void initializeComponentsCustomer() {
		customerTitleLabel = new JLabel("Customers");
		customerTitleLabel.setLocation(20,0);
		customerTitleLabel.setSize(400,50);
		customerTitleLabel.setFont(TITLE_FONT);
		customerPanel.add(customerTitleLabel);
		
		customerNameFilterLabel = new JLabel("Customer : ");
		customerNameFilterLabel.setFont(DEFAULT_FONT);
		customerNameFilterLabel.setLocation(20,60);
		customerNameFilterLabel.setSize(100, 30);
		customerPanel.add(customerNameFilterLabel);
		
		customerNameFilterText = new JTextField();
		customerNameFilterText.setFont(DEFAULT_FONT);
		customerNameFilterText.setLocation(120,60);
		customerNameFilterText.setSize(520, 30);
		customerNameFilterText.addActionListener(e -> loadCustomerTable(e));
		customerPanel.add(customerNameFilterText);
		
		customerSearchButton = new JButton("Search");
		customerSearchButton.setFont(DEFAULT_FONT);
		customerSearchButton.setLocation(660,55);
		customerSearchButton.setSize(100, 40);
		FileManager.addHoverEffect(customerSearchButton, BUTTON_COLOR);
		customerSearchButton.addActionListener(e -> loadCustomerTable(e));
		customerPanel.add(customerSearchButton);
		
		customerTable = new JTable();
		customerTable.setRowSelectionAllowed(true);
		customerTable.getTableHeader().setReorderingAllowed(false);
		customerTable.getTableHeader().setResizingAllowed(false);	
		customerTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);//prevent column squeezing tightly
		customerTable.setRowHeight(25);
		customerTable.setFont(DEFAULT_FONT);
		customerTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);//prevent multiple selection
		
		customerTableScroll = new JScrollPane(customerTable);
		customerTableScroll.setBounds(20, 105, 740, 475);
		customerTableScroll.getViewport().setBackground(BACKGROUND_COLOR);
		customerPanel.add(customerTableScroll);
		
		customerCreateButton = new JButton("Create");
		customerCreateButton.setFont(DEFAULT_FONT);
		customerCreateButton.setLocation(20,590);
		customerCreateButton.setSize(120, 40);
		FileManager.addHoverEffect(customerCreateButton, BUTTON_COLOR);
		customerCreateButton.addActionListener(e -> {
			changePanel(6);
		});
		customerPanel.add(customerCreateButton);
		
		customerEditButton = new JButton("Edit");
		customerEditButton.setFont(DEFAULT_FONT);
		customerEditButton.setLocation(150,590);
		customerEditButton.setSize(120, 40);
		FileManager.addHoverEffect(customerEditButton, BUTTON_COLOR);
		customerEditButton.addActionListener(e -> {
			int rowIndex = customerTable.getSelectedRow();
			if(rowIndex != -1) {
				selectedCustomerID = -1;
				selectedCustomerID = Integer.parseInt(customerTable.getValueAt(rowIndex, 0).toString());
				if(selectedCustomerID != -1) {
					editCustomerPanel.loadEditCustomer(selectedCustomerID);
					changePanel(7);
				}
			} else {
				JOptionPane.showMessageDialog(null, "Please select a customer");
			}
		});
		customerPanel.add(customerEditButton);
		
		customerDeleteButton = new JButton("Delete");
		customerDeleteButton.setFont(DEFAULT_FONT);
		customerDeleteButton.setLocation(280,590);
		customerDeleteButton.setSize(120, 40);
		FileManager.addHoverEffect(customerDeleteButton, BUTTON_COLOR);
		customerDeleteButton.addActionListener(e -> {
			int rowIndex = customerTable.getSelectedRow();
			if(rowIndex != -1) {
				selectedCustomerID = -1;
				selectedCustomerID = Integer.parseInt(customerTable.getValueAt(rowIndex, 0).toString());
				if(selectedCustomerID != -1) {
					int confirm = JOptionPane.showConfirmDialog(null, "Do you want to delete \'" + customerTable.getValueAt(rowIndex, 1).toString() + "\'", "Delete Customer", JOptionPane.YES_NO_OPTION);
					if(confirm == JOptionPane.YES_OPTION) user.deleteCustomer(selectedCustomerID);
				}
			} else {
				JOptionPane.showMessageDialog(null, "Please select a customer");
			}
			customerSearchButton.doClick();
		});
		customerPanel.add(customerDeleteButton);
		
		customerAppointmentsButton = new JButton("Appointment");
		customerAppointmentsButton.setFont(DEFAULT_FONT);
		customerAppointmentsButton.setLocation(520,590);
		customerAppointmentsButton.setSize(120, 40);
		FileManager.addHoverEffect(customerAppointmentsButton, BUTTON_COLOR);
		customerAppointmentsButton.addActionListener(e -> {
			int rowIndex = customerTable.getSelectedRow();
			if(rowIndex != -1) {
				changePanel(4);
				String customerName = customerTable.getValueAt(rowIndex, 1).toString();
				appointmnetCustomerNameFilterText.setText(customerName);
		        cmbFilterAppointmentStatus.setSelectedIndex(0);
		        cmbFilterPaymentStatus.setSelectedIndex(0);
				loadAppointmentTable(e);
			} else {
				JOptionPane.showMessageDialog(null, "Please select a customer");
			}
		});
		customerPanel.add(customerAppointmentsButton);
		
		customerPaymentsButton = new JButton("Payment");
		customerPaymentsButton.setFont(DEFAULT_FONT);
		customerPaymentsButton.setLocation(660,590);
		customerPaymentsButton.setSize(100, 40);
		FileManager.addHoverEffect(customerPaymentsButton, BUTTON_COLOR);
		customerPaymentsButton.addActionListener(e -> {
			int rowIndex = customerTable.getSelectedRow();
			if(rowIndex != -1) {
				selectedCustomerID = -1;
				selectedCustomerID = Integer.parseInt(customerTable.getValueAt(rowIndex, 0).toString());
				if(selectedCustomerID != -1) {
					changePanel(5);
					loadPaymentPanel();
				}
			} else {
				JOptionPane.showMessageDialog(null, "Please select a customer");
			}
		});
		customerPanel.add(customerPaymentsButton);
	}
	
	public void loadAppointmentTable(ActionEvent e) {
		String filterName = appointmnetCustomerNameFilterText.getText();
        String appointmentStatus = cmbFilterAppointmentStatus.getSelectedItem().toString();
        String paymentStatus = cmbFilterPaymentStatus.getSelectedItem().toString();
        DefaultTableModel table = null;
        
        table = user.getAppointmentTable(filterName, appointmentStatus, paymentStatus);
        
        if(table != null) {
        	appointmentTable.setModel(table);
        	appointmentTable.getColumnModel().getColumn(0).setPreferredWidth(40);
    		appointmentTable.getColumnModel().getColumn(1).setPreferredWidth(100);
    		appointmentTable.getColumnModel().getColumn(2).setPreferredWidth(80);
    		appointmentTable.getColumnModel().getColumn(3).setPreferredWidth(100);
    		appointmentTable.getColumnModel().getColumn(4).setPreferredWidth(110);
    		appointmentTable.getColumnModel().getColumn(5).setPreferredWidth(120);
    		appointmentTable.getColumnModel().getColumn(6).setPreferredWidth(100);
    		appointmentTable.getColumnModel().getColumn(7).setPreferredWidth(100);
    		appointmentTable.getColumnModel().getColumn(8).setPreferredWidth(120);
    		appointmentTable.getColumnModel().getColumn(9).setPreferredWidth(120);
    		appointmentTable.getColumnModel().getColumn(10).setPreferredWidth(120);
        } else {
        	System.out.println("Appointment Table read action ERROR !!!");
        }
	}
	
	private void initializeComponentsAppointment() {
		appointmentTitleLabel = new JLabel("Appointments");
		appointmentTitleLabel.setLocation(20,0);
		appointmentTitleLabel.setSize(400,50);
		appointmentTitleLabel.setFont(TITLE_FONT);
		appointmentPanel.add(appointmentTitleLabel);

		appointmnetCustomerNameFilterLabel = new JLabel("Customer :");
		appointmnetCustomerNameFilterLabel.setFont(DEFAULT_FONT);
		appointmnetCustomerNameFilterLabel.setLocation(20,60);
		appointmnetCustomerNameFilterLabel.setSize(100, 30);
		appointmentPanel.add(appointmnetCustomerNameFilterLabel);
		
		appointmnetCustomerNameFilterText = new JTextField();
		appointmnetCustomerNameFilterText.setFont(DEFAULT_FONT);
		appointmnetCustomerNameFilterText.setLocation(120,60);
		appointmnetCustomerNameFilterText.setSize(520, 30);
		appointmnetCustomerNameFilterText.addActionListener(e -> loadAppointmentTable(e));
		appointmentPanel.add(appointmnetCustomerNameFilterText);

		// appointment status filter
		filterAppointmentStatusLabel = new JLabel("Appointment Status :");
		filterAppointmentStatusLabel.setLocation(20, 100);
		filterAppointmentStatusLabel.setSize(400, 30);
		filterAppointmentStatusLabel.setFont(DEFAULT_FONT);
		appointmentPanel.add(filterAppointmentStatusLabel);
		
		String[] appointmentStatusFilter = {"Any","Completed","Ongoing","Pending"};
		cmbFilterAppointmentStatus = new JComboBox<>(appointmentStatusFilter);
		cmbFilterAppointmentStatus.setLocation(200, 100);
		cmbFilterAppointmentStatus.setSize(150, 30);
		cmbFilterAppointmentStatus.setFont(DEFAULT_FONT);
		cmbFilterAppointmentStatus.setBackground(BACKGROUND_COLOR);
		cmbFilterAppointmentStatus.addActionListener(e -> loadAppointmentTable(e));
		appointmentPanel.add(cmbFilterAppointmentStatus);

		// payment status filter
		filterPaymentStatusLabel = new JLabel("Payment Status :");
		filterPaymentStatusLabel.setLocation(20, 140);
		filterPaymentStatusLabel.setSize(400, 30);
		filterPaymentStatusLabel.setFont(DEFAULT_FONT);
		appointmentPanel.add(filterPaymentStatusLabel);
		
		String[] paymentStatusFilter = {"Any","Paid in full","Outstanding"};
		cmbFilterPaymentStatus = new JComboBox<>(paymentStatusFilter);
		cmbFilterPaymentStatus.setLocation(200, 140);
		cmbFilterPaymentStatus.setSize(150, 30);
		cmbFilterPaymentStatus.setFont(DEFAULT_FONT);
		cmbFilterPaymentStatus.setBackground(BACKGROUND_COLOR);
		cmbFilterPaymentStatus.addActionListener(e -> loadAppointmentTable(e));
		appointmentPanel.add(cmbFilterPaymentStatus);
		
		appointmentSearchButton = new JButton("Search");
		appointmentSearchButton.setFont(DEFAULT_FONT);
		appointmentSearchButton.setLocation(660,135);
		appointmentSearchButton.setSize(100, 40);
		FileManager.addHoverEffect(appointmentSearchButton, BUTTON_COLOR);
		appointmentSearchButton.addActionListener(e -> loadAppointmentTable(e));
		appointmentPanel.add(appointmentSearchButton);
		
		appointmentTable = new JTable();
		appointmentTable.setRowSelectionAllowed(true);
		appointmentTable.getTableHeader().setReorderingAllowed(false);
		appointmentTable.getTableHeader().setResizingAllowed(false);	
		appointmentTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);//prevent column squeezing tightly
		appointmentTable.setRowHeight(25);
		appointmentTable.setFont(DEFAULT_FONT);
		appointmentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);//prevent multiple selection
		
		appointmentScroll = new JScrollPane(appointmentTable);
		appointmentScroll.setBounds(20, 180, 740, 425);
		appointmentScroll.getViewport().setBackground(BACKGROUND_COLOR);
		appointmentPanel.add(appointmentScroll);
		
		appointmentCreateButton = new JButton("Create");
		appointmentCreateButton.setFont(DEFAULT_FONT);
		appointmentCreateButton.setLocation(20,615);
		appointmentCreateButton.setSize(120, 40);
		FileManager.addHoverEffect(appointmentCreateButton, BUTTON_COLOR);
		appointmentCreateButton.addActionListener(e -> {
			changePanel(8);
			createAppointmentPanel.loadNameText();
			createAppointmentPanel.loadPrice();
		});
		appointmentPanel.add(appointmentCreateButton);
		
		appointmentEditButton = new JButton("Edit");
		appointmentEditButton.setFont(DEFAULT_FONT);
		appointmentEditButton.setLocation(150,615);
		appointmentEditButton.setSize(120, 40);
		FileManager.addHoverEffect(appointmentEditButton, BUTTON_COLOR);
		appointmentEditButton.addActionListener(e -> {
			int rowIndex = appointmentTable.getSelectedRow();
			if(rowIndex != -1) {
				selectedAppointmentID = -1;
				selectedAppointmentID = Integer.parseInt(appointmentTable.getValueAt(rowIndex, 0).toString());
				if(selectedAppointmentID != -1) {
					changePanel(9);
					editAppointmentPanel.loadAppointment(selectedAppointmentID);
				}
			} else {
				JOptionPane.showMessageDialog(null, "Please select a appointment");
			}
		});
		appointmentPanel.add(appointmentEditButton);
		
		appointmentDeleteButton = new JButton("Delete");
		appointmentDeleteButton.setFont(DEFAULT_FONT);
		appointmentDeleteButton.setLocation(280,615);
		appointmentDeleteButton.setSize(120, 40);
		FileManager.addHoverEffect(appointmentDeleteButton, BUTTON_COLOR);
		appointmentDeleteButton.addActionListener(e -> {
			int rowIndex = appointmentTable.getSelectedRow();
			if(rowIndex != -1) {
				selectedAppointmentID = -1;
				selectedAppointmentID = Integer.parseInt(appointmentTable.getValueAt(rowIndex, 0).toString());
				if(selectedAppointmentID != -1) {
					int confirm = JOptionPane.showConfirmDialog(null, "Do you want to delete appointment:" +
							"\nDate: " + appointmentTable.getValueAt(rowIndex, 1).toString() +
							"\nTime" + appointmentTable.getValueAt(rowIndex, 2).toString() +
							"\nCustomer: " + appointmentTable.getValueAt(rowIndex, 8).toString() +
							"\nTechnician" + appointmentTable.getValueAt(rowIndex, 9).toString(), "Delete Customer", JOptionPane.YES_NO_OPTION);
					if(confirm == JOptionPane.YES_OPTION) user.deleteAppointmnet(selectedAppointmentID);
				}
			} else {
				JOptionPane.showMessageDialog(null, "Please select a appointment");
			}
			appointmentSearchButton.doClick();
		});
		appointmentPanel.add(appointmentDeleteButton);
		
		viewCommentButton = new JButton("Comment");
		viewCommentButton.setFont(DEFAULT_FONT);
		viewCommentButton.setLocation(640,615);
		viewCommentButton.setSize(120, 40);
		FileManager.addHoverEffect(viewCommentButton, BUTTON_COLOR);
		viewCommentButton.addActionListener(e -> {
			int rowIndex = appointmentTable.getSelectedRow();
			if(rowIndex != -1) {
				selectedAppointmentID = -1;
				selectedAppointmentID = Integer.parseInt(appointmentTable.getValueAt(rowIndex, 0).toString());
				if(selectedAppointmentID != -1) {
					changePanel(10);
					viewCustomerCommentPanel.loadComment(selectedAppointmentID);
				}
			} else {
				JOptionPane.showMessageDialog(null, "Please select a appointment");
			}
		});
		appointmentPanel.add(viewCommentButton);
	}
	
	private void loadPaymentTable() {
        String paymentStatus = cmbPaymentFilterStatus.getSelectedItem().toString();
        DefaultTableModel table = null;
        
        table = user.getPaymentTable(selectedCustomerID, paymentStatus);
        
        if(table != null) {
        	paymentTable.setModel(table);
        	paymentTable.getColumnModel().getColumn(0).setPreferredWidth(100);
        	paymentTable.getColumnModel().getColumn(1).setPreferredWidth(100);
        	paymentTable.getColumnModel().getColumn(2).setPreferredWidth(100);
        	paymentTable.getColumnModel().getColumn(3).setPreferredWidth(100);
        	paymentTable.getColumnModel().getColumn(4).setPreferredWidth(100);
        	paymentTable.getColumnModel().getColumn(5).setPreferredWidth(200);
        } else {
        	System.out.println("Payment Table read action ERROR !!!");
        }
	}
	
	private void loadPaymentPanel() {
		String customerName = FileManager.readUserById(selectedCustomerID).GetName();
		paymentCustomerLabel.setText("Customer: " + customerName);
		loadPaymentTable();
	}
	
	private void initializeComponentsPayment() {
		paymentTitleLabel = new JLabel("Payments");
		paymentTitleLabel.setLocation(20,0);
		paymentTitleLabel.setSize(400,30);
		paymentTitleLabel.setFont(TITLE_FONT);
		paymentPanel.add(paymentTitleLabel);

		paymentCustomerLabel = new JLabel("Customer : None");
		paymentCustomerLabel.setFont(DEFAULT_FONT);
		paymentCustomerLabel.setLocation(20,40);
		paymentCustomerLabel.setSize(400, 30);
		paymentPanel.add(paymentCustomerLabel);

		// appointment status filter
		paymentFilterStatusLabel = new JLabel("Payment Status :");
		paymentFilterStatusLabel.setLocation(20, 80);
		paymentFilterStatusLabel.setSize(140, 30);
		paymentFilterStatusLabel.setFont(DEFAULT_FONT);
		paymentPanel.add(paymentFilterStatusLabel);
		
		String[] paymentStatusFilter = {"Any","Paid in full","Outstanding"};
		cmbPaymentFilterStatus = new JComboBox<>(paymentStatusFilter);
		cmbPaymentFilterStatus.setLocation(160, 80);
		cmbPaymentFilterStatus.setSize(150, 30);
		cmbPaymentFilterStatus.setFont(DEFAULT_FONT);
		cmbPaymentFilterStatus.setBackground(BACKGROUND_COLOR);
		cmbPaymentFilterStatus.addActionListener(e -> loadPaymentTable());
		paymentPanel.add(cmbPaymentFilterStatus);
		
		paymentTable = new JTable();
		paymentTable.setRowSelectionAllowed(true);
		paymentTable.getTableHeader().setReorderingAllowed(false);
		paymentTable.getTableHeader().setResizingAllowed(false);	
		paymentTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); //prevent column squeezing tightly
		paymentTable.setRowHeight(25);
		paymentTable.setFont(DEFAULT_FONT);
		paymentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); //prevent multiple selection
		
		paymentScroll = new JScrollPane(paymentTable);
		paymentScroll.setBounds(20, 120, 740, 450);
		paymentScroll.getViewport().setBackground(BACKGROUND_COLOR);
		paymentPanel.add(paymentScroll);
		
		generateReceiptButton = new JButton("Generate Receipt");
		generateReceiptButton.setFont(DEFAULT_FONT);
		generateReceiptButton.setLocation(580,580);
		generateReceiptButton.setSize(180, 40);
		FileManager.addHoverEffect(generateReceiptButton, BUTTON_COLOR);
		generateReceiptButton.addActionListener(e -> {
			int rowIndex = paymentTable.getSelectedRow();
			if(rowIndex != -1) {
				selectedPaymentID = -1;
				selectedPaymentID = Integer.parseInt(paymentTable.getValueAt(rowIndex, 0).toString());
				if(selectedPaymentID != -1) {
					changePanel(11);
					receiptPanel.loadReceipt(selectedPaymentID);
				}
			} else {
				JOptionPane.showMessageDialog(null, "Please select a payment");
			}
		});
		paymentPanel.add(generateReceiptButton);
	}
}
