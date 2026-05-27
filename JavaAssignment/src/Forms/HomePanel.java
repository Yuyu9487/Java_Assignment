package Forms;
import java.awt.*;
import java.util.List;

import javax.swing.*;

import Classes.*;

public class HomePanel extends JPanel{
	final Color BACKGROUND_COLOR = new Color(240, 248, 255); //Light blue for background
	final Color PANEL_COLOR = new Color(210, 228, 245); //darker for panel
	final Color SKY_BLUE = new Color(135, 206, 235); //special button
	final Color BUTTON_COLOR = new Color(220,255,255); //general button

	final int WIDTH = 1250;
	final int HEIGHT = 800;
	final Font DEFAULT_FONT = new Font("Verdana", Font.PLAIN, 15);
	final Font DEFAULT_BOLD = new Font("Verdana", Font.BOLD, 15);
	final Font TITLE_FONT = new Font("Verdana", Font.BOLD, 24);
	//Panel
	private JPanel LoginPanel;
	private JPanel RegisterPanel;
	
	//for logo
	private ImageIcon logoImage;
	private JLabel logoLabel;
	
	//labels
	private JLabel LoginLabel1;
	private JLabel LoginLabel2;
	private JLabel LoginLabel3;
	private JLabel LoginLabel4;
	private JLabel LoginLabel5;
	
	private JLabel RegisterLabel1;
	private JLabel RegisterLabel2;
	private JLabel RegisterLabel3;
	private JLabel RegisterLabel4;
	private JLabel RegisterLabel5;
	private JLabel RegisterLabel6;
	private JLabel RegisterLabel7;
	private JLabel RegisterLabel8;
	
	//Textboxes
	private JTextField LoginTbEmail;
	private JPasswordField LoginTbPassword;
	
	private JTextField RegisterTbName;
	private JTextField RegisterTbEmail;
	private JPasswordField RegisterTbPassword1;
	private JPasswordField RegisterTbPassword2;
	private JTextField RegisterTbContact;
	
	//buttons
	private JButton ForgetButton;
	private JButton GoToRegisterButton;
	private JButton GoToLoginButton;
	private JButton LoginButton;
	private JButton LoginPasswordButton;
	private JButton RegisterButton;
	private JButton RegisterPasswordButton1;
	private JButton RegisterPasswordButton2;
	
	public HomePanel() { //setup the components
		JFrame window = new JFrame();
		window.setTitle("Home");
		window.setSize(1250, 800);
		window.setResizable(false);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setLayout(null);

		this.setSize(WIDTH, HEIGHT);
		this.setLayout(null);
		this.setBackground(BACKGROUND_COLOR);
		
		initializeComponets();
		window.setIconImage(new ImageIcon("src/Images/logo.png").getImage());

		window.add(this);
		window.setVisible(true);
	}

	public static void main(String[] args) { //run constructor
		new HomePanel();
	}
	
	public void initializeComponets() {
		logoImage = new ImageIcon();
		logoLabel = new JLabel();
		logoLabel.setBounds(100, 100,500,500);
		FileManager.loadLabelImages("src/Images/logo.png", logoImage, logoLabel);
		this.add(logoLabel);
		
		LoginLabel1 = new JLabel("Four Eyes Auto Shop");
		LoginLabel1.setSize(500, 30);
		LoginLabel1.setLocation(30,30);
		LoginLabel1.setFont(TITLE_FONT);
		
		LoginLabel2 = new JLabel("You need to login before continuing.");
		LoginLabel2.setSize(500, 30);
		LoginLabel2.setLocation(35, 60);
		LoginLabel2.setFont(DEFAULT_FONT);
		
		LoginLabel3 = new JLabel("Email* :");
		LoginLabel3.setSize(500, 30);
		LoginLabel3.setLocation(35, 100);
		LoginLabel3.setFont(DEFAULT_FONT);
		
		LoginTbEmail = new JTextField();
		LoginTbEmail.setSize(430, 30);
		LoginTbEmail.setLocation(35, 130);
		LoginTbEmail.setFont(DEFAULT_FONT);
		
		LoginLabel4 = new JLabel("Password* :");
		LoginLabel4.setSize(500, 30);
		LoginLabel4.setLocation(35, 170);
		LoginLabel4.setFont(DEFAULT_FONT);
		
		LoginTbPassword = new JPasswordField();
		LoginTbPassword.setSize(390, 30);
		LoginTbPassword.setLocation(35, 200);
		LoginTbPassword.setFont(DEFAULT_FONT);
		
		LoginPasswordButton = new JButton();
		LoginPasswordButton.setSize(30, 30);
		LoginPasswordButton.setLocation(435, 200);
		FileManager.addPasswordToggle(LoginTbPassword, LoginPasswordButton, BUTTON_COLOR);
		
		LoginButton = new JButton("Login");
		LoginButton.setSize(430, 50);
		LoginButton.setLocation(35, 280);
		LoginButton.setFont(DEFAULT_BOLD);
		LoginButton.setForeground(Color.white);
		FileManager.addHoverEffect(LoginButton, SKY_BLUE);
		LoginButton.addActionListener(e ->{
			if (!FileManager.checkValidEmail(LoginTbEmail.getText())){return;}
			else if (!FileManager.checkValidPassword(new String(LoginTbPassword.getPassword()))){return;}
			else {//read user
				User userLogin = FileManager.login(LoginTbEmail.getText(), new String(LoginTbPassword.getPassword()));
				if (userLogin != null) {//if user exist and password is correct, login to their respective form
					JOptionPane.showMessageDialog(null, "Welcome!", "Login Success!", 1);
					switch (userLogin.GetRoleIndex()){ 
					case User.Manager:
						new ManagerPanel(userLogin);//to be continued
						break;
					case User.CounterStaff:
						new CounterStaffPanel(userLogin);
						break;
					case User.Technician:
						new TechnicianPanel((Technician)userLogin);
						break;
					case User.Customer:
						new CustomerPanel((Customer)userLogin);
					}
					JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this); //to close the home window
					frame.dispose();
				}
			}
		});
		
		LoginLabel5 = new JLabel("Need a customer account?");
		LoginLabel5.setSize(500, 30);
		LoginLabel5.setLocation(35, 400);
		LoginLabel5.setFont(DEFAULT_FONT);
		
		ForgetButton = new JButton("Forget Password?"); //switch to register
		ForgetButton.setSize(200, 30);
		ForgetButton.setLocation(35, 340);
		ForgetButton.setFont(DEFAULT_FONT);
		FileManager.addHoverEffect(ForgetButton, BUTTON_COLOR);
		ForgetButton.addActionListener(e ->{
			JOptionPane.showMessageDialog(null, "Please contact any counter staff to reset password.","Forget Password?", 1);
		});
		
		GoToRegisterButton = new JButton("Register Here"); //switch to register
		GoToRegisterButton.setSize(200, 30);
		GoToRegisterButton.setLocation(35, 430);
		GoToRegisterButton.setFont(DEFAULT_FONT);
		FileManager.addHoverEffect(GoToRegisterButton, BUTTON_COLOR);
		GoToRegisterButton.addActionListener(e ->{
			LoginPanel.setVisible(false);
			RegisterPanel.setVisible(true);
		});
		
		LoginPanel = new JPanel();
		LoginPanel.setLocation(689, 103);
		LoginPanel.setSize(500, 500);
		LoginPanel.setBackground(PANEL_COLOR);
		LoginPanel.setLayout(null);		
		
		LoginPanel.add(LoginLabel1);
		LoginPanel.add(LoginLabel2);
		LoginPanel.add(LoginLabel3);
		LoginPanel.add(LoginLabel4);
		LoginPanel.add(LoginLabel5);
		
		LoginPanel.add(LoginTbEmail);
		LoginPanel.add(LoginTbPassword);
		
		LoginPanel.add(ForgetButton);
		LoginPanel.add(LoginButton);
		LoginPanel.add(LoginPasswordButton);
		LoginPanel.add(GoToRegisterButton);
		
		//Register
		RegisterPanel = new JPanel();
		RegisterPanel.setLocation(689, 50);
		RegisterPanel.setSize(500, 650);
		RegisterPanel.setBackground(PANEL_COLOR);
		RegisterPanel.setLayout(null);
		
		RegisterLabel1 = new JLabel("Welcome to Four Eyes Auto Shop");
		RegisterLabel1.setSize(500, 30);
		RegisterLabel1.setLocation(30,30);
		RegisterLabel1.setFont(TITLE_FONT);
		
		RegisterLabel2 = new JLabel("Register a customer account to schedule appointments.");
		RegisterLabel2.setSize(500, 30);
		RegisterLabel2.setLocation(35, 60);
		RegisterLabel2.setFont(DEFAULT_FONT);
		
		RegisterLabel3 = new JLabel("Your name* :");
		RegisterLabel3.setSize(500, 30);
		RegisterLabel3.setLocation(35, 100);
		RegisterLabel3.setFont(DEFAULT_FONT);
		
		RegisterTbName = new JTextField();
		RegisterTbName.setSize(430, 30);
		RegisterTbName.setLocation(35, 130);
		RegisterTbName.setFont(DEFAULT_FONT);
		
		RegisterLabel4 = new JLabel("Your email* :");
		RegisterLabel4.setSize(500, 30);
		RegisterLabel4.setLocation(35, 170);
		RegisterLabel4.setFont(DEFAULT_FONT);
		
		RegisterTbEmail = new JTextField();
		RegisterTbEmail.setSize(430, 30);
		RegisterTbEmail.setLocation(35, 200);
		RegisterTbEmail.setFont(DEFAULT_FONT);
		
		RegisterLabel5 = new JLabel("New password* :");
		RegisterLabel5.setSize(500, 30);
		RegisterLabel5.setLocation(35, 240);
		RegisterLabel5.setFont(DEFAULT_FONT);
		
		RegisterTbPassword1 = new JPasswordField();
		RegisterTbPassword1.setSize(390, 30);
		RegisterTbPassword1.setLocation(35, 270);
		RegisterTbPassword1.setFont(DEFAULT_FONT);
		
		RegisterPasswordButton1 = new JButton();
		RegisterPasswordButton1.setSize(30, 30);
		RegisterPasswordButton1.setLocation(435, 270);
		FileManager.addPasswordToggle(RegisterTbPassword1, RegisterPasswordButton1, BUTTON_COLOR);
		
		RegisterLabel6 = new JLabel("Confirm password* :");
		RegisterLabel6.setSize(500, 30);
		RegisterLabel6.setLocation(35, 310);
		RegisterLabel6.setFont(DEFAULT_FONT);
		
		RegisterTbPassword2 = new JPasswordField();
		RegisterTbPassword2.setSize(390, 30);
		RegisterTbPassword2.setLocation(35, 340);
		RegisterTbPassword2.setFont(DEFAULT_FONT);
		
		RegisterPasswordButton2 = new JButton();
		RegisterPasswordButton2.setSize(30, 30);
		RegisterPasswordButton2.setLocation(435, 340);
		FileManager.addPasswordToggle(RegisterTbPassword2, RegisterPasswordButton2, BUTTON_COLOR);
		
		RegisterLabel7 = new JLabel("Mobile number* :");
		RegisterLabel7.setSize(500, 30);
		RegisterLabel7.setLocation(35, 380);
		RegisterLabel7.setFont(DEFAULT_FONT);
		
		RegisterTbContact = new JTextField();
		RegisterTbContact.setSize(430, 30);
		RegisterTbContact.setLocation(35, 410);
		RegisterTbContact.setFont(DEFAULT_FONT);
		
		RegisterButton = new JButton("Register");
		RegisterButton.setSize(430, 50);
		RegisterButton.setLocation(35, 490);
		RegisterButton.setFont(DEFAULT_BOLD);
		RegisterButton.setForeground(Color.white);
		FileManager.addHoverEffect(RegisterButton, SKY_BLUE);
		RegisterButton.addActionListener(e ->{ //check first whether the inputs is valid
			if (!FileManager.checkValidName(RegisterTbName.getText())) {return;}
			else if (!FileManager.checkValidEmail(RegisterTbEmail.getText())){return;}
			else if (!FileManager.checkRepeatingEmail(RegisterTbEmail.getText())) {return;}
			else if (!FileManager.checkSamePassword(new String(RegisterTbPassword1.getPassword()), new String(RegisterTbPassword1.getPassword()))){return;}
			else if (!FileManager.checkValidContact(RegisterTbContact.getText())) {return;}
			else { //passes all checks, go back to login
				Customer newcustomer = new Customer(FileManager.getUserNextID(),RegisterTbName.getText(),RegisterTbContact.getText(), RegisterTbEmail.getText(),new String(RegisterTbPassword1.getPassword()));
				FileManager.writeUser(newcustomer);
				JOptionPane.showMessageDialog(null, "You have Registered successfully!", "Register Success!", 1);
				RegisterTbName.setText(null);
				RegisterTbEmail.setText(null);
				RegisterTbPassword1.setText(null);
				RegisterTbPassword2.setText(null);
				RegisterTbContact.setText(null);
				GoToLoginButton.doClick();
			}
		});
		
		RegisterLabel8 = new JLabel("Already have an account?");
		RegisterLabel8.setSize(500, 30);
		RegisterLabel8.setLocation(35, 550);
		RegisterLabel8.setFont(DEFAULT_FONT);
		
		GoToLoginButton = new JButton("Login here");
		GoToLoginButton.setSize(200, 30);
		GoToLoginButton.setLocation(35, 580);
		GoToLoginButton.setFont(DEFAULT_FONT);
		GoToLoginButton.setBackground(BUTTON_COLOR);
		GoToLoginButton.addActionListener(e ->{
			LoginPanel.setVisible(true);
			RegisterPanel.setVisible(false);
		});
		
		RegisterPanel.add(RegisterLabel1);
		RegisterPanel.add(RegisterLabel2);
		RegisterPanel.add(RegisterLabel3);
		RegisterPanel.add(RegisterLabel4);
		RegisterPanel.add(RegisterLabel5);
		RegisterPanel.add(RegisterLabel6);
		RegisterPanel.add(RegisterLabel7);
		RegisterPanel.add(RegisterLabel8);
		
		RegisterPanel.add(RegisterTbName);
		RegisterPanel.add(RegisterTbEmail);
		RegisterPanel.add(RegisterTbPassword1);
		RegisterPanel.add(RegisterTbPassword2);
		RegisterPanel.add(RegisterTbContact);
		
		RegisterPanel.add(RegisterPasswordButton1);
		RegisterPanel.add(RegisterPasswordButton2);
		RegisterPanel.add(RegisterButton);
		RegisterPanel.add(GoToLoginButton);
		
		LoginPanel.setVisible(true);
		RegisterPanel.setVisible(false);
		this.add(LoginPanel);
		this.add(RegisterPanel);
		this.setLayout(null);
		this.setVisible(true);
	}
}
