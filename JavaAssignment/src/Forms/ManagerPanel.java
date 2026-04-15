package Forms;
import Classes.*;
import javax.swing.*;
import java.awt.*;

public class ManagerPanel extends JPanel {
	final int WIDTH = 1000;
	final int HEIGHT = 750;
	final Font DEFAULT_FONT = new Font("Serif", Font.PLAIN, 24);
	
	public ManagerPanel(User manager) {
		this.setSize(WIDTH, HEIGHT);
		this.setLayout(null);
		initializeComponets();
		JFrame window = new JFrame();
		window.setTitle("Manager");
		window.setSize(1000, 750);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setVisible(true);
		window.setLayout(null);
		window.add(this);
		this.setVisible(true);
	}

	public static void main(String[] args) {
		
	}
	
	public void initializeComponets() {}
}
