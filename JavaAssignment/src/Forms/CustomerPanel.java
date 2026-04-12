package Forms;

import java.awt.*;
import javax.swing.*;

public class CustomerPanel  extends JPanel {
	final int WIDTH = 1000;
	final int HEIGHT = 750;
	final Font DEFAULT_FONT = new Font("Serif", Font.PLAIN, 24);
	
	public CustomerPanel() {
		this.setSize(WIDTH, HEIGHT);
		this.setLayout(null);
		initializeComponets();
	}

	public static void main(String[] args) {
		JFrame window = new JFrame();
		CustomerPanel customerPanel = new CustomerPanel();
		window.setTitle("Customer");
		window.setSize(1000, 750);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setVisible(true);
		window.setLayout(null);
		window.add(customerPanel);
		customerPanel.setVisible(true);
	}
	
	public void initializeComponets() {}
}