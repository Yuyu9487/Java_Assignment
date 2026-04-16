package Forms;
import Classes.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class TechnicianPanel extends JPanel {


//    CardLayout cl = new CardLayout();
//    JPanel container = new JPanel(cl);

    JPanel profilePanel, AppointmentPanel, StatusPanel, FeedbackPanel;

    final int WINDOW_WIDTH = 600;
    final int WINDOW_HEIGHT = 800;

    private JLabel profileTitle;
    
    final Font DEFAULT_FONT = new Font("Serif", Font.PLAIN, 15);
	final Font TITLE_FONT = new Font("Serif", Font.PLAIN, 30);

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
 	private JLabel profileIdLabel;
 	private JLabel profileStatusLabel;
 	
 	private JTextField profileTbName;
 	private JTextField profileTbEmail;
 	private JTextField profileTbContact;
 	private JTextField profileTbPassword1;
 	private JTextField profileTbPassword2;
 	private JTextField profileTbId;
 	private JTextField profileTbStatus;
 	
 	private JButton profileEditButton;
 	private JButton profileSaveButton;
 	private JButton profileChangePasswordButton;
 	private JButton profileChangePasswordSaveButton;
 	private JButton profileChangePasswordCancelButton;

 	private User technician;
 	
    //main panel
    public TechnicianPanel(User technician) {
        setLayout(null);
        setBounds(0, 0, 1000, 750);
        
        //store the technician info from User
        this.technician = technician;
        
        initializeComponents();
        JFrame window = new JFrame();
        window.setTitle("Technician");
        window.setSize(1000, 750);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(null);
        window.add(this);
        window.setVisible(true);
    }

    public void initializeComponents() {
    	profilePanel = new JPanel();
    	
        profileTitle = new JLabel("Profile");
        profileTitle.setBounds(20, 20, 150, 30);
        this.add(profileTitle);

        menuPanel = new JPanel();
        menuPanel.setBounds(20, 190, 150, 500);
        menuPanel.setLayout(null);
        menuPanel.setBackground(Color.lightGray);
        this.add(menuPanel);
        
        

        profileButton = new JButton("Profile");
        profileButton.setBounds(20, 20, 110, 50);
        profileButton.setBackground(Color.cyan);
        menuPanel.add(profileButton);
        

        AppointmentButton = new JButton("Appointment");
        AppointmentButton.setBounds(20, 90, 110, 50);
        AppointmentButton.setBackground(Color.cyan);
        menuPanel.add(AppointmentButton);

        StatusButton = new JButton("Status");
        StatusButton.setBounds(20, 160, 110, 50);
        StatusButton.setBackground(Color.cyan);
        menuPanel.add(StatusButton);

        FeedbackButton = new JButton("Feedback");
        FeedbackButton.setBounds(20, 230, 110, 50);
        FeedbackButton.setBackground(Color.cyan);
        menuPanel.add(FeedbackButton);
        
//        LogoutButton = new JButton("LogOut");
//        LogoutButton.setBounds(20,310,110,50);
//        LogoutButton.setBackground(Color.cyan);
//        menuPanel.add(LogoutButton);
//        
//        LogoutButton.addActionListener(e -> {
//            cl.show(container, "Home");
//        });
        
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
        
     // Profile Panel Components
        profilePanel.setVisible(false);
        profilePanel.setLayout(null);
        profilePanel.setBounds(200,20,760,650);
        
        this.add(profilePanel);
        
        //when profile button click 
        profileButton.addActionListener(e -> {
			profilePanel.setVisible(!profilePanel.isVisible());
		});
		menuPanel.add(profileButton);
        
		//profile panel - label stuff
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
     		
     	profileIdLabel = new JLabel("ID: ");
     	profileIdLabel.setLocation(20, 150);
     	profileIdLabel.setSize(200,50);
     	profileIdLabel.setFont(DEFAULT_FONT);
     	profilePanel.add(profileIdLabel);
     	
     	profileTbId = new JTextField();
     	profileTbId.setSize(740,30);
     	profileTbId.setLocation(20,190);
     	profileTbId.setFont(DEFAULT_FONT);
     	profileTbId.enable(false);
     	profilePanel.add(profileTbId);
     	
     	profileEmailLabel = new JLabel("Email :");
     	profileEmailLabel.setLocation(20, 240);
     	profileEmailLabel.setSize(200, 50);
     	profileEmailLabel.setFont(DEFAULT_FONT);
     	profilePanel.add(profileEmailLabel);
     		
     	profileTbEmail = new JTextField();
     	profileTbEmail.setSize(740, 30);
     	profileTbEmail.setLocation(20, 280);
     	profileTbEmail.setFont(DEFAULT_FONT);
     	profileTbEmail.enable(false);
     	profilePanel.add(profileTbEmail);
     		
     	profileContactLabel = new JLabel("Contact :");
     	profileContactLabel.setLocation(20, 320);
     	profileContactLabel.setSize(200, 50);
     	profileContactLabel.setFont(DEFAULT_FONT);
     	profilePanel.add(profileContactLabel);
     		
     	profileTbContact = new JTextField();
     	profileTbContact.setSize(740, 30);
     	profileTbContact.setLocation(20, 360);
     	profileTbContact.setFont(DEFAULT_FONT);
     	profileTbContact.enable(false);
     	profilePanel.add(profileTbContact);
     	
     	profileStatusLabel = new JLabel("Status: ");
     	profileStatusLabel.setLocation(20,400);
     	profileStatusLabel.setSize(200,50);
     	profileStatusLabel.setFont(DEFAULT_FONT);
     	profilePanel.add(profileStatusLabel);
     	
     	profileTbStatus = new JTextField();
     	profileTbStatus.setSize(740,30);
     	profileTbStatus.setLocation(20,440);
     	profileTbStatus.setFont(DEFAULT_FONT);
     	profileTbStatus.enable(false);
     	profilePanel.add(profileTbStatus);
     		
     	profileEditButton = new JButton("Edit");
     	profileEditButton.setSize(120,50);
     	profileEditButton.setLocation(640, 600);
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
     	profileSaveButton.setLocation(640, 600);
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
     		
     	//change password
     	profileChangePasswordButton = new JButton("Change Password");
     	profileChangePasswordButton.setSize(120, 50);
     	profileChangePasswordButton.setLocation(500, 600);
     	profileChangePasswordButton.setFont(new Font("Serif", Font.PLAIN, 12));
     	profileChangePasswordButton.setVisible(true);
     	profileChangePasswordButton.addActionListener(e ->{
     		profileNameLabel.setVisible(false);
     		profileEmailLabel.setVisible(false);
     		profileContactLabel.setVisible(false);
     		profileIdLabel.setVisible(false);
     		profileStatusLabel.setVisible(false);
     		
     		profileTbName.setVisible(false);
     		profileTbEmail.setVisible(false);
     		profileTbContact.setVisible(false);
     		profileTbId.setVisible(false);
     		profileTbStatus.setVisible(false);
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
 		
 		//save password button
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
 			profileStatusLabel.setVisible(true);
 			profileIdLabel.setVisible(true);
 			
 			profileTbName.setVisible(true);
 			profileTbEmail.setVisible(true);
 			profileTbContact.setVisible(true);
 			profileTbId.setVisible(true);
 			profileTbStatus.setVisible(true);
 			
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
 		GetProfileInfo(this.technician);
 		
 		//appointment panel
 		
 	}
    
    //profile - get
    private void GetProfileInfo(User technician) {
		profileTbName.setText(technician.GetName());
		profileTbEmail.setText(technician.GetEmail());
		profileTbContact.setText(technician.GetContact());
		profileTbId.setText(String.valueOf(technician.GetId()));
	}

    public static void main(String[] args) {
    }
}