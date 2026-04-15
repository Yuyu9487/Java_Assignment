package Forms;
import java.awt.*;
import java.util.List;

import javax.swing.*;

import Classes.*;

public class HomePanel extends JPanel{
	final int WIDTH = 1250;
	final int HEIGHT = 800;
	final Font DEFAULT_FONT = new Font("Serif", Font.PLAIN, 15);
	
	private JPanel userPanel;
	
	private JPanel LoginPanel;
	private JPanel RegisterPanel;
	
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
	
	private JTextField LoginTbEmail;
	private JTextField LoginTbPassword;
	
	private JTextField RegisterTbName;
	private JTextField RegisterTbEmail;
	private JTextField RegisterTbPassword1;
	private JTextField RegisterTbPassword2;
	private JTextField RegisterTbContact;
	
	private JButton GoToRegisterButton;
	private JButton GoToLoginButton;
	private JButton LoginButton;
	private JButton RegisterButton;
	
	public HomePanel() {
		this.setSize(WIDTH, HEIGHT);
		this.setLayout(null);
		
		LoginLabel1 = new JLabel("Login to Four Eyes Auto Stop");
		LoginLabel1.setSize(500, 30);
		LoginLabel1.setLocation(30,30);
		LoginLabel1.setFont(new Font("Serif", Font.PLAIN, 24));
		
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
		
		LoginTbPassword = new JTextField();
		LoginTbPassword.setSize(430, 30);
		LoginTbPassword.setLocation(35, 200);
		LoginTbPassword.setFont(DEFAULT_FONT);
		
		LoginButton = new JButton("Login");
		LoginButton.setSize(430, 50);
		LoginButton.setLocation(35, 280);
		LoginButton.setFont(DEFAULT_FONT);
		LoginButton.addActionListener(e ->{
			if (LoginTbEmail.getText().isBlank() || !LoginTbEmail.getText().contains("@") || !LoginTbEmail.getText().contains(".")){
				JOptionPane.showMessageDialog(null, "Please enter a valid email format containing @ and .", "Login Failed!", 2);
			}
			else if (LoginTbPassword.getText().isBlank()){
				JOptionPane.showMessageDialog(null, "Please enter password!", "Login Failed!", 2);
			}
			else {//read user
				User userLogin = FileManager.login(LoginTbEmail.getText(), LoginTbPassword.getText());
				if (userLogin != null) {
					JOptionPane.showMessageDialog(null, "Welcome!", "Login Success!", 1);
					switch (userLogin.GetRoleIndex()){
					case 0:
						userPanel = new ManagerPanel();
						userPanel.setVisible(true);
						this.add(userPanel);
						break;
					case 1:
						userPanel = new CounterStaffPanel();
						userPanel.setVisible(true);
						this.add(userPanel);
						break;
					case 2:
						userPanel = new TechnicianPanel();
						userPanel.setVisible(true);
						this.add(userPanel);
						break;
					case 3:
						userPanel = new CustomerPanel();
						userPanel.setVisible(true);
						this.add(userPanel);
						break;
					}
					this.setVisible(false);
				}
			}
			
		});
		
		LoginLabel5 = new JLabel("Need a customer account?");
		LoginLabel5.setSize(500, 30);
		LoginLabel5.setLocation(35, 400);
		LoginLabel5.setFont(DEFAULT_FONT);
		
		GoToRegisterButton = new JButton("Register Here");
		GoToRegisterButton.setSize(200, 30);
		GoToRegisterButton.setLocation(35, 430);
		GoToRegisterButton.setFont(DEFAULT_FONT);
		GoToRegisterButton.addActionListener(e ->{
			LoginPanel.setVisible(false);
			RegisterPanel.setVisible(true);
		});
		
		LoginPanel = new JPanel();
		LoginPanel.setLocation(689, 103);
		LoginPanel.setSize(500, 500);
		LoginPanel.setBackground(Color.lightGray);
		LoginPanel.setLayout(null);		
		
		LoginPanel.add(LoginLabel1);
		LoginPanel.add(LoginLabel2);
		LoginPanel.add(LoginLabel3);
		LoginPanel.add(LoginLabel4);
		LoginPanel.add(LoginLabel5);
		
		LoginPanel.add(LoginTbEmail);
		LoginPanel.add(LoginTbPassword);
		
		LoginPanel.add(LoginButton);
		LoginPanel.add(GoToRegisterButton);
		
		//Register
		RegisterPanel = new JPanel();
		RegisterPanel.setLocation(689, 50);
		RegisterPanel.setSize(500, 650);
		RegisterPanel.setBackground(Color.lightGray);
		RegisterPanel.setLayout(null);
		
		RegisterLabel1 = new JLabel("Welcome to Four Eyes Auto Stop");
		RegisterLabel1.setSize(500, 30);
		RegisterLabel1.setLocation(30,30);
		RegisterLabel1.setFont(new Font("Serif", Font.PLAIN, 24));
		
		RegisterLabel2 = new JLabel("Register a customer account to schedule appointments.");
		RegisterLabel2.setSize(500, 30);
		RegisterLabel2.setLocation(35, 60);
		RegisterLabel2.setFont(DEFAULT_FONT);
		
		RegisterLabel3 = new JLabel("Name* :");
		RegisterLabel3.setSize(500, 30);
		RegisterLabel3.setLocation(35, 100);
		RegisterLabel3.setFont(DEFAULT_FONT);
		
		RegisterTbName = new JTextField();
		RegisterTbName.setSize(430, 30);
		RegisterTbName.setLocation(35, 130);
		RegisterTbName.setFont(DEFAULT_FONT);
		
		RegisterLabel4 = new JLabel("Email* :");
		RegisterLabel4.setSize(500, 30);
		RegisterLabel4.setLocation(35, 170);
		RegisterLabel4.setFont(DEFAULT_FONT);
		
		RegisterTbEmail = new JTextField();
		RegisterTbEmail.setSize(430, 30);
		RegisterTbEmail.setLocation(35, 200);
		RegisterTbEmail.setFont(DEFAULT_FONT);
		
		RegisterLabel5 = new JLabel("Password* :");
		RegisterLabel5.setSize(500, 30);
		RegisterLabel5.setLocation(35, 240);
		RegisterLabel5.setFont(DEFAULT_FONT);
		
		RegisterTbPassword1 = new JTextField();
		RegisterTbPassword1.setSize(430, 30);
		RegisterTbPassword1.setLocation(35, 270);
		RegisterTbPassword1.setFont(DEFAULT_FONT);
		
		RegisterLabel6 = new JLabel("Confirm Password* :");
		RegisterLabel6.setSize(500, 30);
		RegisterLabel6.setLocation(35, 310);
		RegisterLabel6.setFont(DEFAULT_FONT);
		
		RegisterTbPassword2 = new JTextField();
		RegisterTbPassword2.setSize(430, 30);
		RegisterTbPassword2.setLocation(35, 340);
		RegisterTbPassword2.setFont(DEFAULT_FONT);
		
		RegisterLabel7 = new JLabel("Contact Number* :");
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
		RegisterButton.setFont(DEFAULT_FONT);
		RegisterButton.addActionListener(e ->{
			if (RegisterTbName.getText().isBlank()) {
				JOptionPane.showMessageDialog(null, "Please enter name!", "Register Failed!", 2);
			}
			else if (RegisterTbEmail.getText().isBlank()|| !RegisterTbEmail.getText().contains("@") || !RegisterTbEmail.getText().contains(".")){
				JOptionPane.showMessageDialog(null, "Please enter a valid email format containing @ and .", "Register Failed!", 2);
			}
			else if (FileManager.checkRepeatingEmail(RegisterTbEmail.getText())) {
				JOptionPane.showMessageDialog(null, "Email already exist, please login or enter another email!", "Register Failed!", 2);
			}
			else if (RegisterTbPassword1.getText().isBlank()|| RegisterTbPassword2.getText().isBlank()){
				JOptionPane.showMessageDialog(null, "Please enter password!", "Register Failed!", 2);
			}
			else if (!RegisterTbPassword1.getText().equals(RegisterTbPassword2.getText()) ){
				JOptionPane.showMessageDialog(null, "Passwords must be the same!", "Register Failed!", 2);
			}
			else if (RegisterTbContact.getText().isBlank() || !RegisterTbContact.getText().matches("\\d+")) {
				JOptionPane.showMessageDialog(null, "Please enter a valid contact number!", "Register Failed!", 2);
			}
		
			else {
				Customer newcustomer = new Customer(FileManager.getUserNextID(),RegisterTbName.getText(),RegisterTbContact.getText(), User.Customer, RegisterTbEmail.getText(),RegisterTbPassword1.getText());
				FileManager.writeUser(newcustomer);
				JOptionPane.showMessageDialog(null, "You have Registered successfully!", "Register Success!", 1);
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
		
		RegisterPanel.add(RegisterButton);
		RegisterPanel.add(GoToLoginButton);
		
		LoginPanel.setVisible(true);
		RegisterPanel.setVisible(false);
		this.add(LoginPanel);
		this.add(RegisterPanel);
		this.setLayout(null);
		this.setVisible(true);
		initializeComponets();
	}

	public static void main(String[] args) {
		JFrame window = new JFrame();
		HomePanel homePanel = new HomePanel();
		window.setTitle("Home");
		window.setSize(1250, 800);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setVisible(true);
		window.setLayout(null);
		window.add(homePanel);
		homePanel.setVisible(true);
	}
	
	public void initializeComponets() {}
}
