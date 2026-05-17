package Forms;
import Classes.*;
import java.util.Date;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class TechnicianPanel extends JPanel {
    private JPanel profilePanel, profilePasswordPanel, AppointmentPanel, CommentPanel, StatusPanel, OverlayPanel, FeedbackPanel;
    
    final int WIDTH = 1000;
	final int HEIGHT = 750;
	final Color BACKGROUND_COLOR = new Color(240, 248, 255);
	final Color PANEL_COLOR = new Color(210, 228, 245);
	final Color SKY_BLUE = new Color(135, 206, 235);
	final Color BUTTON_COLOR = new Color(220,255,255);
	
    final Font DEFAULT_FONT = new Font("Verdana", Font.PLAIN, 15);
	final Font TITLE_FONT = new Font("Verdana", Font.BOLD, 30);

	private JPanel activePanel = null;
	
	//menu
	private ImageIcon menuImage;
	private JLabel menuImageLabel;
    private JPanel menuPanel;
    private JButton profileButton;
    private JButton AppointmentButton;
    private JButton StatusButton;
    private JButton FeedbackButton;
    private JButton LogoutButton;
    
    // Profile
 	private JLabel profileTitleLabel;
 	private JLabel profileDescriptionLabel;
 	private JLabel profileNameLabel;
 	private JLabel profileEmailLabel;
 	private JLabel profileContactLabel;
 	private JLabel profilePasswordLabel1;
 	private JLabel profilePasswordLabel2;
 	
 	private JLabel profilePasswordTitleLabel;
 	private JLabel profilePasswordDescriptionLabel;
 	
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
 	private Appointment selectedAppointmentInfo; //store selected appointment
	private int selectedAppointmentIndex; //index
 	
 	private JTable appointmentTable;
 	
 	private JLabel appointmentTitleLabel;
 	private JLabel appointmentDateLabel;
 	private JLabel appointmentStatusLabel;
 	
 	private JButton commentGoBackButton;
 	private JButton appointmentDateSelectButton;
 	
 	private JComboBox<String> appointmentFilter1;
 	private JComboBox<String> appointmentFilter2;
 	private JScrollPane appointmentScroll;
 	
 	//Status
 	private JLabel statusTitleLabel;
 	private JLabel statusSubtitleLabel;
 	private JLabel statusIDLabel;
 	private JLabel statusDateLabel;
 	private JLabel statusTimeLabel;
 	private JLabel statusNumberLabel;
 	private JLabel statusTypeLabel;
 	private JLabel statusStatusLabel;
 	private JComboBox<String> statusStatusCb;
 	
 	private JButton statusApplyButton;
 	private JButton statusCancelButton;
 	
 	//feedback
	private JLabel feedbackTitleLabel;
	private JLabel feedbackDescriptionLabel;
	private JLabel feedbackNumberPlate;
	private JLabel feedbackTextLabel;
	private JTextArea feedbackText;
	
	private JButton feedbackCancelButton;
 	private JButton feedbackSubmitButton;
 	
 	private User technician;
 	
    //main panel
    public TechnicianPanel(User technician) {
    	this.technician = technician;
    	JFrame window = new JFrame();
		window.setTitle("Technician");
		window.setSize(WIDTH, HEIGHT);
		window.setResizable(false);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setLayout(null);
		window.setIconImage(new ImageIcon("src/Images/logo.png").getImage()); //set the icon
		
		this.setBackground(BACKGROUND_COLOR);
		this.setSize(WIDTH, HEIGHT);
		this.setLayout(null);
		initializeComponents();
		initializeComponentsProfile();
		initializeComponentsProfilePassword();
		initializeComponentsAppointment();
		initializeComponentsStatus();
		initializeComponentsFeedback();
		FileManager.loadLabelImages("src/Images/logo.png",menuImage,menuImageLabel);
		window.add(this);
		window.setVisible(true);
    }
    
    public void changeActivePanel(JPanel clickedPanel) { 
		if (activePanel == clickedPanel && activePanel.isVisible() == true) { 
			activePanel.setVisible(false);
			activePanel = null;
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

    public void initializeComponents() {
    	profilePanel = new JPanel();
    	
    	menuImage = new ImageIcon();
    	menuImageLabel = new JLabel();
    	menuImageLabel.setBounds(20, 20, 150, 150);
        this.add(menuImageLabel);

        menuPanel = new JPanel();
        menuPanel.setBounds(20, 190, 150, 500);
        menuPanel.setLayout(null);
        menuPanel.setBackground(Color.lightGray);
        this.add(menuPanel);

        profileButton = new JButton("Profile");
        profileButton.setBounds(20, 20, 110, 50);
        FileManager.addHoverEffect(profileButton, BUTTON_COLOR);
		profileButton.addActionListener(e -> {
			changeActivePanel(profilePanel);
			GetProfileInfo();
		});
        menuPanel.add(profileButton);
        

        AppointmentButton = new JButton("Appointment");
        AppointmentButton.setBounds(20, 90, 110, 50);
        FileManager.addHoverEffect(AppointmentButton, BUTTON_COLOR);
        AppointmentButton.addActionListener(e -> {
			changeActivePanel(AppointmentPanel);
		});
        menuPanel.add(AppointmentButton);

        LogoutButton = new JButton("Logout");
        LogoutButton.setLocation(20, 420);
        LogoutButton.setSize(110, 50);
        LogoutButton.setBackground(Color.cyan);
        LogoutButton.addActionListener(e -> {
			if (JOptionPane.showConfirmDialog(null, "Do you want to Logout?","Logout?",2) == 0){
				JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
				frame.dispose();
				new HomePanel();
			}
		});
		menuPanel.add(LogoutButton);
    }

    private void initializeComponentsProfile() {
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
			else if (!FileManager.checkRepeatingEmailOtherThanUser(technician,profileTbEmail.getText())) {return;}
			else {
				technician.SetName(profileTbName.getText());
				technician.SetContact(profileTbContact.getText());
				technician.SetEmail(profileTbEmail.getText());
				FileManager.editUser(technician); //update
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
			GetProfileInfo();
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
					technician.SetPassword(profileTbPassword1.getText());
					FileManager.editUser(technician);//update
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
			GetProfileInfo();
			profileTbPassword1.setText(null);//reset
			profileTbPassword2.setText(null);
		});
		profilePasswordPanel.add(profileChangePasswordCancelButton);
	}
	
	//profile - get
    private void GetProfileInfo() {
		profileTbName.setText(technician.GetName());
		profileTbEmail.setText(technician.GetEmail());
		profileTbContact.setText(technician.GetContact());
	}
	
	private void initializeComponentsAppointment() {
 	// appointment Panel Components
        AppointmentPanel = new JPanel();
        AppointmentPanel.setLocation(190, 20);
        AppointmentPanel.setSize(780, 670);
        AppointmentPanel.setBackground(PANEL_COLOR);
        AppointmentPanel.setLayout(null);
		AppointmentPanel.setVisible(false);
		this.add(AppointmentPanel);
 		
        String[] filter1 = {"Any","Completed","Ongoing","Pending"};
		appointmentFilter1 = new JComboBox<>(filter1);
		appointmentFilter1.setLocation(200, 75);
		appointmentFilter1.setSize(150, 25);
		appointmentFilter1.setFont(DEFAULT_FONT);
		appointmentFilter1.setVisible(true);
		appointmentFilter1.setBackground(BACKGROUND_COLOR);
		appointmentFilter1.addActionListener(e -> {
			appointmentTable.setModel(loadAppointmentInfo());
			setAppointmentColumnWidth();
		});
		AppointmentPanel.add(appointmentFilter1);
        
		String[] filter2 = {"Any","7 days","30 days","Overdue"};
		appointmentFilter2 = new JComboBox<>(filter2);
		appointmentFilter2.setLocation(200, 45);
		appointmentFilter2.setSize(150, 25);
		appointmentFilter2.setFont(DEFAULT_FONT);
		appointmentFilter2.setVisible(true);
		appointmentFilter2.setBackground(BACKGROUND_COLOR);
		appointmentFilter2.addActionListener(e -> {
			appointmentTable.setModel(loadAppointmentInfo());
			setAppointmentColumnWidth();
		});
		AppointmentPanel.add(appointmentFilter2);
		
		appointmentTable = new JTable(loadAppointmentInfo());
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
		AppointmentPanel.add(appointmentScroll);
		
		//appointment - label stuff
		appointmentTitleLabel = new JLabel("Appointment");
		appointmentTitleLabel.setLocation(20,0);
		appointmentTitleLabel.setSize(400,50);
		appointmentTitleLabel.setFont(TITLE_FONT);
		AppointmentPanel.add(appointmentTitleLabel);
		
		appointmentDateLabel = new JLabel("Time Due in :");
		appointmentDateLabel.setLocation(20,30);
		appointmentDateLabel.setSize(200,50);
		appointmentDateLabel.setFont(DEFAULT_FONT);
		AppointmentPanel.add(appointmentDateLabel);
		
		appointmentStatusLabel = new JLabel("Appointment Status :");
		appointmentStatusLabel.setLocation(20, 60);
		appointmentStatusLabel.setSize(400, 50);
		appointmentStatusLabel.setFont(DEFAULT_FONT);
		AppointmentPanel.add(appointmentStatusLabel);
	}
		
	private void setAppointmentColumnWidth() {
		appointmentTable.getColumnModel().getColumn(0).setPreferredWidth(40);
		appointmentTable.getColumnModel().getColumn(1).setPreferredWidth(100);
		appointmentTable.getColumnModel().getColumn(2).setPreferredWidth(80);
		appointmentTable.getColumnModel().getColumn(3).setPreferredWidth(100);
		appointmentTable.getColumnModel().getColumn(4).setPreferredWidth(110);
		appointmentTable.getColumnModel().getColumn(5).setPreferredWidth(120);
		appointmentTable.getColumnModel().getColumn(6).setPreferredWidth(100);
		appointmentTable.getColumnModel().getColumn(6).setCellRenderer(new DefaultTableCellRenderer() { //to display stars
		    @Override
		    public Component getTableCellRendererComponent(JTable table, Object value,
		            boolean isSelected, boolean hasFocus, int row, int column) {

		        super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
		        setFont(new Font("Serif", Font.BOLD, 20));
		        setForeground(new Color(255, 180, 0)); //always yellow
		        return this;
		    }
		});
		appointmentTable.getColumnModel().getColumn(7).setPreferredWidth(100);
		appointmentTable.getColumnModel().getColumn(8).setPreferredWidth(120);
	}
	//load appointment
	private DefaultTableModel loadAppointmentInfo () {
		String[] column = {"ID","Date","Time","Number Plate","Appointment Type","Appointment Status","Customer Rating","Gave Feedback?","Counter Staff Name"};
		List<Appointment> appointments = FileManager.readAppointmentsSortedByDate();
		DefaultTableModel model = new DefaultTableModel(column,0){ //prevent editing, enabled can't be used cause it cause it be cannot select
			@Override
		    public boolean isCellEditable(int row, int column) {
		        return false;
		    }
		};
	    DateTime now = new DateTime();
		for (Appointment appointment : appointments) {
			if (appointment.getTechnicianId() == technician.GetId()) {//filter
				int timeFilterIndex = appointmentFilter2.getSelectedIndex();
				if (timeFilterIndex != 0) {
					int daysApart = now.getDaysApart(appointment.getDate());
	                boolean isOverdue = appointment.getDate().isBefore(now);
	                switch (timeFilterIndex) {
	                    case 1 -> { if (daysApart > 7 || isOverdue) continue; } //skip more than 7 days or is before
	                    case 2 -> { if (daysApart > 30 || isOverdue) continue; } //30
	                    case 3 -> { if (!isOverdue) continue; } //is before, already late
	                }
				}
				appointmentFilter1.setEnabled(true);
				if (timeFilterIndex == 3) {
					appointmentFilter1.setSelectedIndex(0);
					appointmentFilter1.setEnabled(false);
					if (appointment.getStatus().equals("Completed")) {
						continue;
					}
				}
				if (!appointmentFilter1.getSelectedItem().equals("Any") && !appointmentFilter1.getSelectedItem().equals(appointment.getStatus()) ) {
					continue;
				}
				int ratingScore = FileManager.getCommentByAppointmentId(appointment.getAppointmentId(), 1).getRating();
				String ratingStars = "☆☆☆☆☆";
				switch (ratingScore) {
					case 1 -> { ratingStars = "★☆☆☆☆";}
					case 2 -> { ratingStars = "★★☆☆☆";}
					case 3 -> { ratingStars = "★★★☆☆";}
					case 4 -> { ratingStars = "★★★★☆";}
					case 5 -> { ratingStars = "★★★★★";}
				}
				String feedbackStatus = "No";
				if (!FileManager.getFeedbackByAppointmentId(appointment.getAppointmentId()).getFeedback().equals("Technician haven't given a feedback yet.")) {
					feedbackStatus = "Yes";
				}
				model.addRow(new Object[] {
						appointment.getAppointmentId(),
						appointment.getDate().getDate(),
						appointment.getDate().getTime(),
						appointment.getNumberPlate(),
						appointment.getAppointmentType(),
						appointment.getStatus(),
						ratingStars,
						feedbackStatus,
						FileManager.readUserById(appointment.getCounterStaffId()).GetName(),
					});	
			}
		}
		return model;
	}	
	
	private void initializeComponentsComment() {
		//comment Panel Components
		CommentPanel = new JPanel();
		CommentPanel.setLayout(new BorderLayout()); // 可以根据需要调整布局
		CommentPanel.setBounds(200,20,760,650);
		CommentPanel.setVisible(false);
		this.add(CommentPanel);
	}
	
	private void initializeComponentsStatus() {
		OverlayPanel = new JPanel();
	    OverlayPanel.setLayout(null);
	    OverlayPanel.setBounds(0, 0, 760, 650);
	    OverlayPanel.setBackground(new Color(0, 0, 0, 80));
	    OverlayPanel.setOpaque(false);
	    OverlayPanel.setVisible(false);
	    OverlayPanel.addMouseListener(new MouseAdapter() {});
	    AppointmentPanel.add(OverlayPanel);
		
        StatusPanel = new JPanel();
        StatusPanel.setLocation(250, 200);
        StatusPanel.setSize(300, 200);
        StatusPanel.setBackground(PANEL_COLOR);
        StatusPanel.setLayout(null);
        StatusPanel.setVisible(false);
		AppointmentPanel.add(StatusPanel);
		
		//status - label stuff
		statusTitleLabel = new JLabel("Change Status:");
		statusTitleLabel.setLocation(20,0);
		statusTitleLabel.setSize(300,50);
		statusTitleLabel.setFont(TITLE_FONT);
		StatusPanel.add(statusTitleLabel);
		 
		statusStatusLabel = new JLabel("Status :");
		statusStatusLabel.setLocation(20,50);
		statusStatusLabel.setSize(200,50);
		statusStatusLabel.setFont(DEFAULT_FONT);
		StatusPanel.add(statusStatusLabel);
		
		statusApplyButton = new JButton("Apply");
		statusApplyButton.setSize(100,50);
		statusApplyButton.setLocation(20, 130);
		statusApplyButton.setFont(DEFAULT_FONT);
		statusApplyButton.setForeground(Color.white);
		statusApplyButton.setVisible(true);
		FileManager.addHoverEffect(statusApplyButton, SKY_BLUE);
		statusApplyButton.addActionListener(e -> {
			if (JOptionPane.showConfirmDialog(null, "Are you sure you want to update Status?", "Update Status?", 2) ==0) {
				selectedAppointmentInfo.setStatus(statusStatusCb.getSelectedItem().toString());
				FileManager.editAppointment(selectedAppointmentInfo);
                appointmentTable.setModel(loadAppointmentInfo());
    			setAppointmentColumnWidth();
    			OverlayPanel.setVisible(false);
    		    StatusPanel.setVisible(false);
			}
		});
		StatusPanel.add(statusApplyButton);
		
		statusCancelButton = new JButton("Cancel");
		statusCancelButton.setSize(100,50);
		statusCancelButton.setLocation(170, 130);
		statusCancelButton.setFont(DEFAULT_FONT);
		statusCancelButton.setVisible(true);
		FileManager.addHoverEffect(statusCancelButton, BUTTON_COLOR);
		statusCancelButton.addActionListener(e -> {
		    OverlayPanel.setVisible(false);
		    StatusPanel.setVisible(false);
		});
		StatusPanel.add(statusCancelButton);
		
		String[] statusText = {"Completed","Ongoing","Pending"};
		statusStatusCb = new JComboBox<>(statusText);
		statusStatusCb.setLocation(100, 65);
		statusStatusCb.setSize(150, 25);
		statusStatusCb.setFont(DEFAULT_FONT);
		statusStatusCb.setVisible(true);
		statusStatusCb.setBackground(BACKGROUND_COLOR);
		StatusPanel.add(statusStatusCb);
		
		StatusButton = new JButton("<html><center>Change Status</center></html>");
		StatusButton.setSize(120,60);
		StatusButton.setLocation(640, 600);
		StatusButton.setFont(DEFAULT_FONT);
		StatusButton.setForeground(Color.white);
		StatusButton.setVisible(true);
		FileManager.addHoverEffect(StatusButton, SKY_BLUE);
		StatusButton.addActionListener(e ->{
			selectedAppointmentIndex = appointmentTable.getSelectedRow();
			if (selectedAppointmentIndex != -1) {
				selectedAppointmentInfo = FileManager.readAppointmentById((int)appointmentTable.getValueAt(selectedAppointmentIndex, 0));
				StatusPanel.setVisible(true);
				OverlayPanel.setVisible(true);
				AppointmentPanel.setComponentZOrder(OverlayPanel, 1);
				AppointmentPanel.setComponentZOrder(StatusPanel, 0);
		        AppointmentPanel.repaint();
		        statusStatusCb.setSelectedItem(selectedAppointmentInfo.getStatus());
				}
			else {
				JOptionPane.showMessageDialog(null, "Please select an appointment to change status", "Failed!", 2);
			}
		});
		AppointmentPanel.add(StatusButton);
	}
	
	private void initializeComponentsFeedback() {
		//feedback Panel Components
		FeedbackPanel = new JPanel();
		FeedbackPanel.setLocation(200, 150);
		FeedbackPanel.setSize(400, 300);
		FeedbackPanel.setBackground(PANEL_COLOR);
		FeedbackPanel.setLayout(null);
		FeedbackPanel.setVisible(false);
		AppointmentPanel.add(FeedbackPanel);
		
		feedbackTitleLabel = new JLabel("Feedback");
		feedbackTitleLabel.setLocation(20,0);
		feedbackTitleLabel.setSize(200,50);
		feedbackTitleLabel.setFont(TITLE_FONT);
		feedbackTitleLabel.setVisible(true);
		FeedbackPanel.add(feedbackTitleLabel);
		
		feedbackTextLabel = new JLabel("Leave a feedback for customer :");
		feedbackTextLabel.setLocation(20,30);
		feedbackTextLabel.setSize(400,50);
		feedbackTextLabel.setFont(DEFAULT_FONT);
		FeedbackPanel.add(feedbackTextLabel);
		
		feedbackText = new JTextArea();
		feedbackText.setLocation(20, 70);
		feedbackText.setSize(360, 150);
		feedbackText.setFont(DEFAULT_FONT);
		feedbackText.setEditable(true);
		feedbackText.setVisible(true);
		FeedbackPanel.add(feedbackText);
		
		feedbackSubmitButton = new JButton("Apply");
		feedbackSubmitButton.setSize(100,50);
		feedbackSubmitButton.setLocation(160, 230);
		feedbackSubmitButton.setFont(DEFAULT_FONT);
		feedbackSubmitButton.setForeground(Color.white);
		feedbackSubmitButton.setVisible(true);
		FileManager.addHoverEffect(feedbackSubmitButton, SKY_BLUE);
		feedbackSubmitButton.addActionListener(e -> {
			if (JOptionPane.showConfirmDialog(null, "Are you sure you want to give Feedback?", "Give Feedback?", 2) ==0) {
				Feedback newfeed = FileManager.getFeedbackByAppointmentId(selectedAppointmentInfo.getAppointmentId());
				newfeed.setFeedback(feedbackText.getText());
				FileManager.editFeedback(newfeed);
                appointmentTable.setModel(loadAppointmentInfo());
    			setAppointmentColumnWidth();
    			OverlayPanel.setVisible(false);
    			FeedbackPanel.setVisible(false);
			}
		});
		FeedbackPanel.add(feedbackSubmitButton);
		
		feedbackCancelButton = new JButton("Cancel");
		feedbackCancelButton.setSize(100,50);
		feedbackCancelButton.setLocation(280, 230);
		feedbackCancelButton.setFont(DEFAULT_FONT);
		feedbackCancelButton.setVisible(true);
		FileManager.addHoverEffect(feedbackCancelButton, BUTTON_COLOR);
		feedbackCancelButton.addActionListener(e -> {
		    OverlayPanel.setVisible(false);
		    FeedbackPanel.setVisible(false);
		});
		FeedbackPanel.add(feedbackCancelButton);
		
		FeedbackButton = new JButton("<html><center>Give Feedback</center></html>");
		FeedbackButton.setSize(120,60);
		FeedbackButton.setLocation(500, 600);
		FeedbackButton.setFont(DEFAULT_FONT);
		FeedbackButton.setForeground(Color.white);
		FeedbackButton.setVisible(true);
		FileManager.addHoverEffect(FeedbackButton, SKY_BLUE);
		FeedbackButton.addActionListener(e ->{
			selectedAppointmentIndex = appointmentTable.getSelectedRow();
			if (selectedAppointmentIndex != -1) {
				selectedAppointmentInfo = FileManager.readAppointmentById((int)appointmentTable.getValueAt(selectedAppointmentIndex, 0));
				FeedbackPanel.setVisible(true);
				OverlayPanel.setVisible(true);
				AppointmentPanel.setComponentZOrder(OverlayPanel, 1);
				AppointmentPanel.setComponentZOrder(FeedbackPanel, 0);
		        AppointmentPanel.repaint();
		        feedbackText.setText(FileManager.getFeedbackByAppointmentId(selectedAppointmentInfo.getAppointmentId()).getFeedback());
				}
			else {
				JOptionPane.showMessageDialog(null, "Please select an appointment to give feedback", "Failed!", 2);
			}
		});
		AppointmentPanel.add(FeedbackButton);
 	}
}