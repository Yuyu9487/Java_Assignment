package Forms;
import java.awt.Color;

import javax.swing.*;

public class HomeForm extends JFrame{
	private JPanel homeLoginPanel;
	private JPanel homeRegisterPanel;
	
	private JLabel homeLoginLabel1;
	private JLabel homeLoginLabel2;
	private JLabel homeLoginLabel3;
	private JLabel homeLoginLabel4;
	private JLabel homeLoginLabel5;
	
	private JButton homeGoToRegisterButton;
	private JButton homeGoToLoginButton;
	private JButton homeLoginButton;
	private JButton homeRegisterButton;
	
	public HomeForm() {
		final int WINDOW_WIDTH = 1200;
		final int WINDOW_HEIGHT = 800;
		//Set Window
		this.setTitle("Welcome to Four Eyes Auto Stop");
		this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		
		homeLoginLabel1 = new JLabel("Welcome to Four Eyes Auto Stop");
		homeLoginLabel1.setSize(200,20);
		homeLoginLabel1.setLocation(20, 20);
		
		
		homeLoginPanel = new JPanel();
		homeLoginPanel.setLocation(700, 200);
		homeLoginPanel.setSize(200,400);
		homeLoginPanel.setBackground(Color.cyan);
		
		homeLoginPanel.add(homeLoginLabel1);
		
		this.add(homeLoginPanel);
		this.setLayout(null);
		this.setVisible(true);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HomeForm obj = new HomeForm();
	}
}


