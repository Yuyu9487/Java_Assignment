package Forms;

import java.awt.*;
import javax.swing.*;

public class HomePanel extends JPanel{
	final int WIDTH = 1000;
	final int HEIGHT = 750;
	final Font DEFAULT_FONT = new Font("Serif", Font.PLAIN, 24);
	
	public HomePanel() {
		this.setSize(WIDTH, HEIGHT);
		this.setLayout(null);
		initializeComponets();
	}

	public static void main(String[] args) {
		JFrame window = new JFrame();
		HomePanel homePanel = new HomePanel();
		window.setTitle("Home");
		window.setSize(1000, 750);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setVisible(true);
		window.setLayout(null);
		window.add(homePanel);
		homePanel.setVisible(true);
	}
	
	public void initializeComponets() {}
}
