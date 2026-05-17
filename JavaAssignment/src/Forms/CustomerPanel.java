package Forms;
import Classes.*;
import javax.swing.*;
import javax.swing.table.*;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.*;

public class CustomerPanel  extends JPanel {
	final int WIDTH = 1000;
	final int HEIGHT = 750;
	final Color BACKGROUND_COLOR = new Color(240, 248, 255);
	final Color PANEL_COLOR = new Color(210, 228, 245);
	final Color SKY_BLUE = new Color(135, 206, 235);
	final Color BUTTON_COLOR = new Color(220,255,255);
	
	final Font DEFAULT_FONT = new Font("Verdana", Font.PLAIN, 15);
	final Font RATING_FONT = new Font("Serif", Font.PLAIN, 15);
	final Font DEFAULT_BOLD = new Font("Verdana", Font.BOLD, 16);
	final Font TITLE_FONT = new Font("Verdana", Font.BOLD, 30);
	final Font SMALL_FONT = new Font("Verdana", Font.PLAIN, 12);
		
	private JPanel activePanel = null;
	
	// Menu
	private ImageIcon menuImage;
	private JLabel menuImageLabel;
	private JPanel menuPanel;
	private JButton profileButton;
	private JButton notificationButton;
	private JButton appointmentButton;
	private JButton paymentButton;
	private JButton logoutButton;
	
	//notification panel;
	private JPanel notificationPanel;
	private JPanel notificationContainer;
	private JLabel notificationTitleLabel;
	private ImageIcon notificationTypeImage;
	private JLabel notificationTypeLabel;
	private JLabel notificationHeaderLabel;
	private JLabel notificationDetailsLabel;

	private ImageIcon notificationRefreshImage;
	private JButton notificationRefreshButton;
	
	private JScrollPane notificationScroll;
	// Profile Main 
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
	private JScrollPane appointmentScroll;
	
	// View Feedback
	private JPanel feedbackPanel;
	private JLabel feedbackTitleLabel;
	private JLabel feedbackDescriptionLabel;
	private JLabel feedbackNumberPlate;
	private JLabel feedbackTextLabel;
	private JTextArea feedbackText;
	
	private JButton feedbackClose;
	
	private Appointment selectedAppointmentInfo; //store selected appointment
	private int selectedAppointmentIndex; //index
	
	// Make Comment for CounterStaff
	private JPanel commentPanel;
	private JComboBox<String> commentTypeCb;
	
	private JLabel commentTitleLabel;
	private JLabel commentDescriptionLabel;
	private JLabel commentName;
	private JLabel commentEmail;
	private JLabel commentContact;
	private JLabel commentRatingLabel;
	private JLabel[] commentRating = new JLabel[5];
	private int[] selectedRating = {0};
	private JLabel commentTextLabel;
	private JTextArea commentText;
	
	private JButton commentSave;
	private JButton commentClose;
		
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
	private JScrollPane paymentScroll;
	
	// Payment 
	private JPanel paymentPanel;
	private JLabel paymentTitleLabel;
	private JLabel paymentDescriptionLabel;
	
	public CustomerPanel(User customer) {
		JFrame window = new JFrame();
		window.setTitle("Customer");
		window.setSize(WIDTH, HEIGHT);
		window.setResizable(false);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setLayout(null);
		window.setIconImage(new ImageIcon("src/Images/logo.png").getImage()); //set the icon
		
		this.setBackground(BACKGROUND_COLOR);
		this.setSize(WIDTH, HEIGHT);
		this.setLayout(null);
		initializeComponents(customer);
		window.add(this);
		window.setVisible(true);
	}
	//can switch between panels without overlapping, also change the top left icon
	public void changeActivePanel(JPanel clickedPanel) { 
		if (activePanel == clickedPanel && activePanel.isVisible() == true) { //hides panel if the active panel is clicked again
			activePanel.setVisible(false);
			activePanel = null;
		}
		else if (activePanel != null) { //switches to the clicked panel while hiding the old one
			activePanel.setVisible(false);
			activePanel = clickedPanel;
			activePanel.setVisible(true);
		}
		else { //there is nothing showing, so just display clicked panel
			activePanel = clickedPanel;
			activePanel.setVisible(true);
		}
//		//changes icon
//		if (activePanel == paymentPanel || activePanel == makePaymentPanel) {
//			FileManager.loadLabelImages("src/Images/payment.png",menuImage,menuImageLabel);
//		}
//		else if (activePanel == notificationPanel || activePanel == notificationPanel) {
//			FileManager.loadLabelImages("src/Images/notification.png",menuImage,menuImageLabel);
//		}
//		else if (activePanel == appointmentPanel) {
//			FileManager.loadLabelImages("src/Images/appointment.png",menuImage,menuImageLabel);
//		}
//		else if (activePanel == commentPanel || activePanel == feedbackPanel) {
//			FileManager.loadLabelImages("src/Images/comment.png",menuImage,menuImageLabel);
//		}
//		else if (activePanel == profilePanel || activePanel == profilePanel) {
//			FileManager.loadLabelImages("src/Images/customer.png",menuImage,menuImageLabel);
//		}
//		else {
//			FileManager.loadLabelImages("src/Images/logo.png",menuImage,menuImageLabel);
//		}
	}
	//main initializing
	private void initializeComponents(User customer) { 
		// ImageIcon
		menuImage = new ImageIcon();
		menuImageLabel = new JLabel();
		menuImageLabel.setBounds(20, 20,150,150);
		this.add(menuImageLabel);
		
		// Panels
		menuPanel = new JPanel();
		menuPanel.setLocation(20, 190);
		menuPanel.setSize(150, 500);
		menuPanel.setBackground(PANEL_COLOR);
		menuPanel.setLayout(null);
		this.add(menuPanel);
		
		notificationPanel = new JPanel();
		notificationPanel.setLocation(190, 20);
		notificationPanel.setSize(780, 670);
		notificationPanel.setBackground(PANEL_COLOR);
		notificationPanel.setLayout(null);
		notificationPanel.setVisible(true);
		this.add(notificationPanel);
		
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
		
		feedbackPanel = new JPanel();
		feedbackPanel.setLocation(190, 20);
		feedbackPanel.setSize(780, 670);
		feedbackPanel.setBackground(PANEL_COLOR);
		feedbackPanel.setLayout(null);
		feedbackPanel.setVisible(false);
		this.add(feedbackPanel);
		
		commentPanel = new JPanel();
		commentPanel.setLocation(190, 20);
		commentPanel.setSize(780, 670);
		commentPanel.setBackground(PANEL_COLOR);
		commentPanel.setLayout(null);
		commentPanel.setVisible(false);
		this.add(commentPanel);
		
		makePaymentPanel = new JPanel();
		makePaymentPanel.setLocation(190, 20);
		makePaymentPanel.setSize(780, 670);
		makePaymentPanel.setBackground(PANEL_COLOR);
		makePaymentPanel.setLayout(null);
		makePaymentPanel.setVisible(false);
		this.add(makePaymentPanel);
		
		appointmentPanel = new JPanel();
		appointmentPanel.setLocation(190, 20);
		appointmentPanel.setSize(780, 670);
		appointmentPanel.setBackground(PANEL_COLOR);
		appointmentPanel.setLayout(null);
		appointmentPanel.setVisible(false);
		this.add(appointmentPanel);
		
		paymentPanel = new JPanel();
		paymentPanel.setLocation(190, 20);
		paymentPanel.setSize(780, 670);
		paymentPanel.setBackground(PANEL_COLOR);
		paymentPanel.setLayout(null);
		paymentPanel.setVisible(false);
		this.add(paymentPanel);
		
		// Menu Panel Components
		notificationButton = new JButton("Notification");
		notificationButton.setLocation(20, 20);
		notificationButton.setSize(110, 50);
		notificationButton.setFont(SMALL_FONT);
		FileManager.addHoverEffect(notificationButton, BUTTON_COLOR);
		notificationButton.addActionListener(e -> {
			changeActivePanel(notificationPanel);
		});
		menuPanel.add(notificationButton);
		
		profileButton = new JButton("Profile");
		profileButton.setLocation(20, 90);
		profileButton.setSize(110, 50);
		profileButton.setFont(SMALL_FONT);
		FileManager.addHoverEffect(profileButton, BUTTON_COLOR);
		profileButton.addActionListener(e -> {
			changeActivePanel(profilePanel);
		});
		menuPanel.add(profileButton);
		
		appointmentButton = new JButton("Appointments");
		appointmentButton.setLocation(20, 160);
		appointmentButton.setSize(110, 50);
		appointmentButton.setFont(SMALL_FONT);
		FileManager.addHoverEffect(appointmentButton, BUTTON_COLOR);
		appointmentButton.addActionListener(e -> {
			changeActivePanel(appointmentPanel);
		});
		menuPanel.add(appointmentButton);
		
		paymentButton = new JButton("Payment");
		paymentButton.setLocation(20, 230);
		paymentButton.setSize(110, 50);
		paymentButton.setFont(SMALL_FONT);
		FileManager.addHoverEffect(paymentButton, BUTTON_COLOR);
		paymentButton.addActionListener(e -> {
			changeActivePanel(paymentPanel);
		});
		menuPanel.add(paymentButton);
		
		logoutButton = new JButton("Logout");
		logoutButton.setLocation(20, 420);
		logoutButton.setSize(110, 50);
		logoutButton.setFont(SMALL_FONT);
		logoutButton.setForeground(Color.white);
		FileManager.addHoverEffect(logoutButton, SKY_BLUE);
		logoutButton.addActionListener(e -> {
			if (JOptionPane.showConfirmDialog(null, "Do you want to Logout?","Logout?",2) == 0){
				JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
				frame.dispose();
				new HomePanel();
			}
		});
		menuPanel.add(logoutButton);
		//initialize everything
		initializeNotification(customer);
		changeActivePanel(notificationPanel);
		initializeComponentsProfile(customer);
		initializeComponentsProfilePassword(customer);
		loadProfileInfo(customer);
		initializeComponentsPayment(customer);
		initializeComponentsAppointment(customer);
		initializeComponentsFeedback(customer);
		initializeComponentsComment(customer);
		initializeComponentsMakePayment(customer);
		FileManager.loadLabelImages("src/Images/logo.png",menuImage,menuImageLabel);
	}
	//notification, initialize basic components
	private void initializeNotification(User customer) {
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
			loadNotification(customer);
		});
		notificationPanel.add(notificationRefreshButton);
		
		loadNotification(customer);
	}
	//load notification
	private void loadNotification(User customer) {
		List<Appointment> appointments = FileManager.readAppointments();
		List<String> notificationHeader = new ArrayList<String>(); //header
		List<String> notificationDetail = new ArrayList<String>(); //details
		List<String> notificationImagePath = new ArrayList<String>(); //icon for notification type
		List<Appointment> notificationAppointment = new ArrayList<>();
		
		for (Appointment a : appointments) { //generating notification contents
			if (a.getCustomerId() == customer.GetId()) {
				Feedback feedback = FileManager.getFeedbackByAppointmentId(a.getAppointmentId());
				Payment payment = FileManager.getPaymentByAppointmentId(a.getAppointmentId());
				if (a.getStatus().equals("Pending") && a.hasChecked1() == false) {//new appointment
					notificationHeader.add("New Appointment Assigned");
					notificationDetail.add("A new appointment has been assigned for you, check 'Appointments' for more details!");
					notificationImagePath.add("src/Images/notificationInfo.png");
					notificationAppointment.add(a);
					a.setChecked1(true); //only updates when appointment is done
					FileManager.editAppointment(a);
				}
				else if (a.getStatus().equals("Ongoing")) {//always notify if its ongoing
					notificationHeader.add("Appointment Ongoing!");
					notificationDetail.add("Your appointment for vehicle Number Plate: " + a.getNumberPlate() + " is being serviced.");
					notificationImagePath.add("src/Images/ongoing.png");
					notificationAppointment.add(a);
				}
				else if (a.getStatus().equals("Completed")) {//appointment is completed
					if (a.hasChecked2() == false) {
						notificationHeader.add("Appointment Completed!");
						notificationDetail.add("Your appointment for vehicle Number Plate: " + a.getNumberPlate() + " has been serviced.");
						notificationImagePath.add("src/Images/completed.png");
						notificationAppointment.add(a);
						a.setChecked1(true); //in case user never logged in since appointment creation
						a.setChecked2(true); //only updates when appointment is done
						FileManager.editAppointment(a);
					}
					//notify if a new feedback is given
					if(feedback.hasChecked() == false && !feedback.getFeedback().equals(feedback.HAVENT)) {
						notificationHeader.add("Feedback from technician!");
						notificationDetail.add("Your technician who serviced vehicle Number Plate: " + a.getNumberPlate() + " has left a feedback.");
						notificationImagePath.add("src/Images/message.png");
						notificationAppointment.add(a);
						feedback.setChecked(true); 
						FileManager.editFeedback(feedback);
					}
					//always notify asking to pay
					if (!payment.getStatus()) {
						notificationHeader.add("Outstanding payment!");
						notificationDetail.add("Payment of " + FileManager.formatPrice(payment.getPrice()) + " for appointment ID: " + a.getAppointmentId() + " has been due since " + a.getDate().getDate() + ".");
						notificationImagePath.add("src/Images/notificationWarning.png");
						notificationAppointment.add(a);
					}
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
			        	changeActivePanel(appointmentPanel);
			        	for (int row = 0; row < appointmentTable.getRowCount(); row++) {
			                int id = (int) appointmentTable.getValueAt(row, 0); //get row one by one 0 cuz is appointment id
			                if (id == notificationAppointment.get(currentIndex).getAppointmentId()) {
			                	appointmentTable.setRowSelectionInterval(row, row);
			                	switch(notificationHeader.get(currentIndex)) {
			                	case "Feedback from technician!":
			                		appointmentViewFeedback.doClick();
			                		break;
			                	case "Outstanding payment!":
			                		appointmentMakePayment.doClick();
			                		break;
			                	default:
			                		break;
					        	}
			                }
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
			notificationButton.setText("Notifications (" + notificationHeader.size()+ ")");
		}
		else { //no notifications
			notificationDetailsLabel = new JLabel("No new notifications.");
			notificationDetailsLabel.setLocation(300,230);
			notificationDetailsLabel.setSize(500,50);
			notificationDetailsLabel.setFont(DEFAULT_BOLD);
			notificationDetailsLabel.setVisible(true);
			notificationContainer.add(notificationDetailsLabel);
			notificationButton.setText("Notification (0)");
		}
		notificationPanel.add(notificationScroll);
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
			else if (!FileManager.checkRepeatingEmailOtherThanUser(customer,profileTbEmail.getText())) {return;}
			else {
				customer.SetName(profileTbName.getText());
				customer.SetContact(profileTbContact.getText());
				customer.SetEmail(profileTbEmail.getText());
				FileManager.editUser(customer); //update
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
			loadProfileInfo(customer);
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
			changeActivePanel(profilePasswordPanel);
		});
		profilePanel.add(profileChangePasswordButton);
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
	//ChangePassword Panel
	private void initializeComponentsProfilePassword(User customer) {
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
					customer.SetPassword(profileTbPassword1.getText());
					FileManager.editUser(customer);//update
					JOptionPane.showMessageDialog(null, "Passwords Changed Successfully!", "Success!", 1);
					changeActivePanel(profilePanel);;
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
			changeActivePanel(profilePanel);
			loadProfileInfo(customer);
			profileTbPassword1.setText(null);//reset
			profileTbPassword2.setText(null);
		});
		profilePasswordPanel.add(profileChangePasswordCancelButton);
	}
	//load customer's profile details
	private void loadProfileInfo(User customer) {
		profileTbName.setText(customer.GetName());
		profileTbEmail.setText(customer.GetEmail());
		profileTbContact.setText(customer.GetContact());
	}
	//initialize basic components for payment
	private void initializeComponentsPayment(User customer) {
		paymentTable = new JTable(loadPaymentInfo(customer));
		paymentTable.setVisible(true);
		paymentTable.setEnabled(false);//prevent changes
		paymentTable.getTableHeader().setReorderingAllowed(false); //prevent user reorder the column
		paymentTable.getTableHeader().setResizingAllowed(false); //prevent user resizing
		paymentTable.setRowHeight(25);
		paymentTable.setFont(DEFAULT_FONT);
		setPaymentColumnWidth();
		//store the table allowing user to scroll if theres a lot of payment
		paymentScroll = new JScrollPane(paymentTable);
		paymentScroll.setBounds(20, 75, 740, 500);
		paymentScroll.setVisible(true);
		paymentScroll.getViewport().setBackground(BACKGROUND_COLOR);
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
	//loading all payment info
	private DefaultTableModel loadPaymentInfo(User customer) {
		String[] column = {"Appointment ID","Number Plate","Payment Method","Payment Time","Price"};
		List<Payment> payments = FileManager.readPayments();
		DefaultTableModel model = new DefaultTableModel(column,0);
		for (Payment payment : payments) {
			if (payment.getCustomerId() == customer.GetId() && payment.getStatus() == true) {
				model.addRow(new Object[] {
					payment.getAppointmentId(),
					FileManager.readAppointmentById(payment.getAppointmentId()).getNumberPlate(),
					payment.getPaymentMethod(),
					payment.getPaymentDate().getFullTime(),
					FileManager.formatPrice(payment.getPrice())
				});
			}
		}
		return model;
	}
	//as updating payment will reset the column width, calling this will set the column width
	private void setPaymentColumnWidth() {
		paymentTable.getColumnModel().getColumn(0).setPreferredWidth(45);
		paymentTable.getColumnModel().getColumn(1).setPreferredWidth(40);
		paymentTable.getColumnModel().getColumn(2).setPreferredWidth(100);
		paymentTable.getColumnModel().getColumn(3).setPreferredWidth(140);
		paymentTable.getColumnModel().getColumn(4).setPreferredWidth(40);
	}
	//Appointment
	private void initializeComponentsAppointment(User customer) {
		//Filter appointment status
		String[] filter1 = {"Any","Completed","Ongoing","Pending"};
		appointmentFilter1 = new JComboBox<>(filter1);
		appointmentFilter1.setLocation(200, 45);
		appointmentFilter1.setSize(150, 25);
		appointmentFilter1.setFont(DEFAULT_FONT);
		appointmentFilter1.setVisible(true);
		appointmentFilter1.setBackground(BACKGROUND_COLOR);
		appointmentFilter1.addActionListener(e -> {
			appointmentTable.setModel(loadAppointmentInfo(customer));
			setAppointmentColumnWidth();
		});
		appointmentPanel.add(appointmentFilter1);
		//Filter payment status
		String[] filter2 = {"Any","Paid in full","Outstanding"};
		appointmentFilter2 = new JComboBox<>(filter2);
		appointmentFilter2.setLocation(200, 75);
		appointmentFilter2.setSize(150, 25);
		appointmentFilter2.setFont(DEFAULT_FONT);
		appointmentFilter2.setVisible(true);
		appointmentFilter2.setBackground(BACKGROUND_COLOR);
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
		appointmentTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);//prevent column squeezing tightly
		appointmentTable.setRowHeight(25);
		appointmentTable.setFont(DEFAULT_FONT);
		appointmentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);//prevent multiple selection
		setAppointmentColumnWidth(); //set column width
		
		appointmentScroll = new JScrollPane(appointmentTable);
		appointmentScroll.setBounds(20, 105, 740, 475);
		appointmentScroll.setVisible(true);
		appointmentScroll.getViewport().setBackground(BACKGROUND_COLOR);
		appointmentPanel.add(appointmentScroll);
		
		appointmentTitleLabel = new JLabel("Appointment");
		appointmentTitleLabel.setLocation(20,0);
		appointmentTitleLabel.setSize(400,50);
		appointmentTitleLabel.setFont(TITLE_FONT);
		appointmentTitleLabel.setVisible(true);
		appointmentPanel.add(appointmentTitleLabel);
		
		appointmentDescriptionLabel1 = new JLabel("Appointment Status :");
		appointmentDescriptionLabel1.setLocation(20, 30);
		appointmentDescriptionLabel1.setSize(400, 50);
		appointmentDescriptionLabel1.setFont(DEFAULT_FONT);
		appointmentDescriptionLabel1.setVisible(true);
		appointmentPanel.add(appointmentDescriptionLabel1);
		
		appointmentDescriptionLabel2 = new JLabel("Payment Status :");
		appointmentDescriptionLabel2.setLocation(20, 60);
		appointmentDescriptionLabel2.setSize(400, 50);
		appointmentDescriptionLabel2.setFont(DEFAULT_FONT);
		appointmentDescriptionLabel2.setVisible(true);
		appointmentPanel.add(appointmentDescriptionLabel2);
	}
	//same as payment, updating cause column to reset, call this to set width
	private void setAppointmentColumnWidth() {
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
	}
	//load appointment
	private DefaultTableModel loadAppointmentInfo (User customer) {
		String[] column = {"ID","Date","Time","Number Plate","Appointment Type","Appointment Status","Price","Payment Status","Technician Name","Counter Staff Name"};
		List<Appointment> appointments = FileManager.readAppointmentsSortedByDate();
		DefaultTableModel model = new DefaultTableModel(column,0){ //prevent editing, enabled can't be used cause it cause it be cannot select
			@Override
		    public boolean isCellEditable(int row, int column) {
		        return false;
		    }
		};
		for (Appointment appointment : appointments) {
			Payment payment = FileManager.getPaymentByAppointmentId(appointment.getAppointmentId());
			if (appointment.getCustomerId() == customer.GetId()) {//filter
				if (!appointmentFilter1.getSelectedItem().equals("Any") && !appointmentFilter1.getSelectedItem().equals(appointment.getStatus()) ) {
					continue;
				}
				if (!appointmentFilter2.getSelectedItem().equals("Any") && !appointmentFilter2.getSelectedItem().equals(payment.getStatusAsString())) {
					continue;
				}
				model.addRow(new Object[] {
						appointment.getAppointmentId(),
						appointment.getDate().getDate(),
						appointment.getDate().getTime(),
						appointment.getNumberPlate(),
						appointment.getAppointmentType(),
						appointment.getStatus(),
						FileManager.formatPrice(payment.getPrice()),
						payment.getStatusAsString(),
						FileManager.readUserById(appointment.getTechnicianId()).GetName(),
						FileManager.readUserById(appointment.getCounterStaffId()).GetName(),
					});	
			}
		}
		return model;
	}	
	//Feedback
	private void initializeComponentsFeedback(User customer) {
		feedbackTitleLabel = new JLabel("Feedback");
		feedbackTitleLabel.setLocation(20,0);
		feedbackTitleLabel.setSize(200,50);
		feedbackTitleLabel.setFont(TITLE_FONT);
		feedbackTitleLabel.setVisible(true);
		feedbackPanel.add(feedbackTitleLabel);
		
		feedbackDescriptionLabel = new JLabel("Feedback given by technician based on your vehicle.");
		feedbackDescriptionLabel.setLocation(20, 30);
		feedbackDescriptionLabel.setSize(600, 50);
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
		//html for wrapping text
		feedbackClose = new JButton("<html><center>Close</center></html>");
		feedbackClose.setSize(120,50);
		feedbackClose.setLocation(640, 600);
		feedbackClose.setFont(DEFAULT_FONT);
		feedbackClose.setVisible(true);
		FileManager.addHoverEffect(feedbackClose, BUTTON_COLOR);
		feedbackClose.addActionListener(e ->{
			
			changeActivePanel(appointmentPanel);
		});
		feedbackPanel.add(feedbackClose);
		//shows feedback given by technician
		appointmentViewFeedback = new JButton("<html><center>View Feedback</center></html>");
		appointmentViewFeedback.setSize(120,60);
		appointmentViewFeedback.setLocation(360, 600);
		appointmentViewFeedback.setFont(DEFAULT_FONT);
		appointmentViewFeedback.setVisible(true);
		FileManager.addHoverEffect(appointmentViewFeedback, BUTTON_COLOR);
		appointmentViewFeedback.addActionListener(e ->{
			selectedAppointmentIndex = appointmentTable.getSelectedRow();
			if (selectedAppointmentIndex != -1) {//user has selected a row
				selectedAppointmentInfo = FileManager.readAppointmentById((int)appointmentTable.getValueAt(selectedAppointmentIndex, 0));
				if (selectedAppointmentInfo.getStatus().equals("Completed")) {//only able to view when appointment is completed
					int selectedAppointmentId = selectedAppointmentInfo.getAppointmentId();
					changeActivePanel(feedbackPanel);
					feedbackNumberPlate.setText("Number Plate: " + selectedAppointmentInfo.getNumberPlate());
					feedbackText.setText(FileManager.getFeedbackByAppointmentId(selectedAppointmentId).getFeedback());
				}
				else {
					JOptionPane.showMessageDialog(null, "Please wait until appointment is completed to view feedback!", "Failed!", 2);
				}
			}
			else {
				JOptionPane.showMessageDialog(null, "Please select an appointment to show more details.", "Failed!", 2);
			}
		});
		appointmentPanel.add(appointmentViewFeedback);
	}
	//Comment
	private void initializeComponentsComment(User customer) {
		commentTitleLabel = new JLabel("Comment");
		commentTitleLabel.setLocation(20,0);
		commentTitleLabel.setSize(200,50);
		commentTitleLabel.setFont(TITLE_FONT);
		commentTitleLabel.setVisible(true);
		commentPanel.add(commentTitleLabel);
		
		commentDescriptionLabel = new JLabel("Leave a comment for your :");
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
		
		commentRatingLabel = new JLabel("Rating:");
		commentRatingLabel.setLocation(20, 140);
		commentRatingLabel.setSize(75, 50);
		commentRatingLabel.setFont(DEFAULT_FONT);
		commentRatingLabel.setVisible(true);
		commentPanel.add(commentRatingLabel);
		
		commentTextLabel = new JLabel("Leave a comment:");
		commentTextLabel.setLocation(20, 170);
		commentTextLabel.setSize(200, 50);
		commentTextLabel.setFont(DEFAULT_FONT);
		commentTextLabel.setVisible(true);
		commentPanel.add(commentTextLabel);
		
		commentText = new JTextArea();
		commentText.setLocation(20, 210);
		commentText.setSize(740, 360);
		commentText.setFont(DEFAULT_FONT);
		commentText.setVisible(true);
		commentPanel.add(commentText);
		
		String[] choice = {"Counter Staff","Technician"};
		commentTypeCb = new JComboBox<>(choice);
		commentTypeCb.setLocation(240, 45);
		commentTypeCb.setSize(150, 25);
		commentTypeCb.setFont(DEFAULT_FONT);
		commentTypeCb.setVisible(true);
		commentTypeCb.setBackground(BACKGROUND_COLOR);
		commentTypeCb.setSelectedIndex(0);
		commentTypeCb.addActionListener(e -> {
			loadCommentInfo(selectedAppointmentInfo);
		});
		commentPanel.add(commentTypeCb);
		
		//load counter staff information for commenting
		appointmentMakeComment = new JButton("<html><center>Make Comments</center></html>");
		appointmentMakeComment.setSize(120,60);
		appointmentMakeComment.setLocation(500, 600);
		appointmentMakeComment.setFont(DEFAULT_FONT);
		appointmentMakeComment.setVisible(true);
		FileManager.addHoverEffect(appointmentMakeComment, BUTTON_COLOR);
		appointmentMakeComment.addActionListener(e ->{
			selectedAppointmentIndex = appointmentTable.getSelectedRow();
			if (selectedAppointmentIndex != -1) {
				selectedAppointmentInfo = FileManager.readAppointmentById((int)appointmentTable.getValueAt(selectedAppointmentIndex, 0));
				if (selectedAppointmentInfo.getStatus().equals("Completed")) {//if its completed then user can open
					changeActivePanel(commentPanel);
					loadCommentInfo(selectedAppointmentInfo);
				}
				else {
					JOptionPane.showMessageDialog(null, "Please wait until appointment is completed to leave comments!", "Failed!", 2);
				}
			}
			else {
				JOptionPane.showMessageDialog(null, "Please select an appointment to leave comments", "Failed!", 2);
			}
		});
		appointmentPanel.add(appointmentMakeComment);
		
		//cancel any changes
		commentClose = new JButton("Cancel");
		commentClose.setSize(120,50);
		commentClose.setLocation(640, 600);
		commentClose.setFont(DEFAULT_FONT);
		commentClose.setVisible(true);
		FileManager.addHoverEffect(commentClose, BUTTON_COLOR);
		commentClose.addActionListener(e ->{
			changeActivePanel(appointmentPanel);
		});
		commentPanel.add(commentClose);
		
		//save
		commentSave = new JButton("Save");
		commentSave.setSize(120,50);
		commentSave.setLocation(500, 600);
		commentSave.setFont(DEFAULT_FONT);
		commentSave.setVisible(true);
		FileManager.addHoverEffect(commentSave, BUTTON_COLOR);
		commentSave.addActionListener(e ->{
			selectedAppointmentIndex = appointmentTable.getSelectedRow();
			if (selectedRating[0] != 0) { //user must choose a star rating
				if (JOptionPane.showConfirmDialog(null, "Are you sure you want to submit your comment?", "Submit Comment", 2) ==0) {
					selectedAppointmentInfo = FileManager.readAppointmentById((int)appointmentTable.getValueAt(selectedAppointmentIndex, 0));			
					Comment newComment = FileManager.getCommentByAppointmentId(selectedAppointmentInfo.getAppointmentId(), commentTypeCb.getSelectedIndex());
	                newComment.setRating(selectedRating[0]);
					newComment.setCommentText(commentText.getText());
	                FileManager.editComment(newComment);
	                appointmentTable.setModel(loadAppointmentInfo(customer));//update the table
	                setAppointmentColumnWidth();
	                changeActivePanel(appointmentPanel);
				}
			}
			else {
				JOptionPane.showMessageDialog(null, "Please rate between 1 to 5 stars by clicking the stars!", "Failed!", 2);
			}
		});
		commentPanel.add(commentSave);
	}
	//load comment info
	private void loadCommentInfo(Appointment selectedAppointmentInfo) {
		User individual = null;
		if (commentTypeCb.getSelectedIndex() == 0) {
			individual = FileManager.readUserById(selectedAppointmentInfo.getCounterStaffId());
		}
		else if (commentTypeCb.getSelectedIndex() == 1) {
			individual = FileManager.readUserById(selectedAppointmentInfo.getTechnicianId());
		}
		commentName.setText("Name: " + individual.GetName());
		commentEmail.setText("Email: " + individual.GetEmail());
		commentContact.setText("Contact: " + individual.GetContact());
		loadRating(FileManager.getCommentByAppointmentId(selectedAppointmentInfo.getAppointmentId(), commentTypeCb.getSelectedIndex()).getRating());
		commentText.setText(FileManager.getCommentByAppointmentId(selectedAppointmentInfo.getAppointmentId(), commentTypeCb.getSelectedIndex()).getCommentText());
	}
	//changes the star rating
	private void loadRating(int starAmount) {
		selectedRating[0] = starAmount; //read from comment, 0 if no rating before
		 for (int i = 0; i < 5; i++) { //remove the old labels
		        if (commentRating[i] != null) {
		            commentPanel.remove(commentRating[i]);
		        }
		    }
		
		for (int i = 0; i < 5; i++) {
		    final int starIndex = i + 1; //fixed index for each loop
		    if (i < starAmount) { //fill stars from reading
		        commentRating[i] = new JLabel("★");
		    } 
		    else {
		        commentRating[i] = new JLabel("☆"); //star not enough or already filled
		    }
		    
		    commentRating[i].setFont(new Font("Serif", Font.BOLD, 20)); //the verdana font cant work on stars
		    commentRating[i].setForeground(new Color(255, 180, 0)); //gold color
		    commentRating[i].setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
	        commentRating[i].setBounds(100 + i * 30, 150, 30, 30); 
		    commentRating[i].addMouseListener(new MouseAdapter() {
		        @Override
		        public void mouseClicked(MouseEvent e) {
		            selectedRating[0] = starIndex;
		            for (int j = 0; j < 5; j++) {
		                if (j < starIndex) {
		                    commentRating[j].setText("★");
		                } 
		                else {
		                    commentRating[j].setText("☆");
		                }
		            }
		        }
		    });
		    commentPanel.add(commentRating[i]);
		}
		commentPanel.revalidate(); //recalculate and redraw the panel so it updates visually
	    commentPanel.repaint();
	}
	//Make Payment
	private void initializeComponentsMakePayment(User customer) {		
		makePaymentTitleLabel = new JLabel("Make Payment");
		makePaymentTitleLabel.setLocation(20,0);
		makePaymentTitleLabel.setSize(600,50);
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
		//let user select what method to use
		String[] paymentMethod = {"---","Visa","MasterCard","Online Banking","Touch'n Go"};
		makePaymentMethodCb = new JComboBox<>(paymentMethod);
		makePaymentMethodCb.setLocation(160, 235);
		makePaymentMethodCb.setSize(150, 25);
		makePaymentMethodCb.setFont(DEFAULT_FONT);
		makePaymentMethodCb.setVisible(true);
		makePaymentPanel.add(makePaymentMethodCb);
		//cancel
		makePaymentClose = new JButton("Cancel");
		makePaymentClose.setSize(120,50);
		makePaymentClose.setLocation(640, 600);
		makePaymentClose.setFont(DEFAULT_FONT);
		makePaymentClose.setVisible(true);
		FileManager.addHoverEffect(makePaymentClose, BUTTON_COLOR);
		makePaymentClose.addActionListener(e ->{
			changeActivePanel(appointmentPanel);
		});
		makePaymentPanel.add(makePaymentClose);
		//save	
		makePaymentSave = new JButton("Save");
		makePaymentSave.setSize(120,50);
		makePaymentSave.setLocation(500, 600);
		makePaymentSave.setFont(DEFAULT_FONT);
		makePaymentSave.setVisible(true);
		FileManager.addHoverEffect(makePaymentSave, BUTTON_COLOR);
		makePaymentSave.addActionListener(e ->{
			selectedAppointmentIndex = appointmentTable.getSelectedRow();
			if (makePaymentMethodCb.getSelectedIndex() != 0) {
				if (JOptionPane.showConfirmDialog(null, "Are you sure you want to make payment for this appointment.", "Make Payment?", 2) ==0) {
					selectedAppointmentInfo = FileManager.readAppointmentById((int)appointmentTable.getValueAt(selectedAppointmentIndex, 0));
					Payment newPayment = FileManager.getPaymentByAppointmentId(selectedAppointmentInfo.getAppointmentId());
	                newPayment.setStatus(true);//set to true
	                newPayment.setPaymentDate(new DateTime());//records the payment date
	                newPayment.setPaymentMethod((String) makePaymentMethodCb.getSelectedItem());
	                FileManager.editPayment(newPayment);
		        }
				appointmentTable.setModel(loadAppointmentInfo(customer));//updates appointment table
				paymentTable.setModel(loadPaymentInfo(customer));//updates payment table
				setAppointmentColumnWidth();//set the width
				setPaymentColumnWidth();
		        changeActivePanel(appointmentPanel);
			}
			else JOptionPane.showMessageDialog(null, "Please choose a payment method!", "Failed!", 2);
		});
		makePaymentPanel.add(makePaymentSave);
		
		appointmentMakePayment = new JButton("<html><center>Make Payment</center></html>");
		appointmentMakePayment.setSize(120,60);
		appointmentMakePayment.setLocation(640, 600);
		appointmentMakePayment.setFont(DEFAULT_FONT);
		appointmentMakePayment.setForeground(Color.white);
		appointmentMakePayment.setVisible(true);
		FileManager.addHoverEffect(appointmentMakePayment, SKY_BLUE);
		appointmentMakePayment.addActionListener(e ->{
			selectedAppointmentIndex = appointmentTable.getSelectedRow();
			if (selectedAppointmentIndex != -1) {
				selectedAppointmentInfo = FileManager.readAppointmentById((int)appointmentTable.getValueAt(selectedAppointmentIndex, 0));
				Payment payment = FileManager.getPaymentByAppointmentId(selectedAppointmentInfo.getAppointmentId());
				if (payment.getStatus()) { //check Payment has been made or not
					JOptionPane.showMessageDialog(null, "Payment are already made for this appointment.", "Failed!", 2);
				}
				else { //proceed if payment is outstanding
					changeActivePanel(makePaymentPanel);
					makePaymentAppointmentId.setText("Appointment ID: " + selectedAppointmentInfo.getAppointmentId());
					makePaymentDate.setText("Date: " + selectedAppointmentInfo.getDate().getDate());
					makePaymentTime.setText("Time: " + selectedAppointmentInfo.getDate().getTime());
					makePaymentNumberPlate.setText("Number Plate: "+selectedAppointmentInfo.getNumberPlate());
					makePaymentPrice.setText("Price: " + FileManager.formatPrice(payment.getPrice()));
				}
			}
			else {
				JOptionPane.showMessageDialog(null, "Please select an appointment to make payments", "Failed!", 2);
			}
		});
		appointmentPanel.add(appointmentMakePayment);
	}
}