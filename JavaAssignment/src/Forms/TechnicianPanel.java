package Forms;

import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class TechnicianPanel extends JPanel {

	
    public static List<String> readAppointments() {
        List<String> list = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader("Appointment.dat"));
            String line;

            while ((line = br.readLine()) != null) {
                list.add(line);
            }
            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    CardLayout cl = new CardLayout();
    JPanel container = new JPanel(cl);

    JPanel emptyPanel;
    JPanel profilePanel, AppointmentPanel, StatusPanel, FeedbackPanel;

    final int WINDOW_WIDTH = 600;
    final int WINDOW_HEIGHT = 800;

    private JLabel profileTitle;

    private JPanel menuPanel;
    private JButton profileButton;
    private JButton AppointmentButton;
    private JButton StatusButton;
    private JButton FeedbackButton;
    private JButton LogoutButton;

    //main panel
    public TechnicianPanel() {
        setLayout(null);
        setBounds(0, 0, 1000, 750);
        initializeComponents();
    }

    public void initializeComponents() {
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

        emptyPanel = new JPanel();
        container.add(emptyPanel, "Empty");

        //profile panel
        profilePanel = new JPanel();
        profilePanel.setLayout(null);
        profilePanel.setBackground(Color.white);

        JLabel title_label = new JLabel("Profile Panel");
        title_label.setBounds(150, 10, 100, 30);
        profilePanel.add(title_label);

        JLabel name_label = new JLabel("Name: ");
        name_label.setBounds(20, 50, 100, 30);
        profilePanel.add(name_label);

        JLabel id_label = new JLabel("ID: ");
        id_label.setBounds(20, 80, 100, 30);
        profilePanel.add(id_label);

        JLabel email_label = new JLabel("Email: ");
        email_label.setBounds(20, 110, 100, 30);
        profilePanel.add(email_label);

        JLabel phoneNumber_label = new JLabel("Phone Number: ");
        phoneNumber_label.setBounds(20, 140, 120, 30);
        profilePanel.add(phoneNumber_label);

        JLabel status_label = new JLabel("Status: ");
        status_label.setBounds(20, 170, 100, 30);
        profilePanel.add(status_label);

        container.add(profilePanel, "Profile");
        container.setBounds(200, 30, 600, 650);
        this.add(container);
        
        //

        //show empty panel first
        cl.show(container, "Empty");

        //when profile button clicked
        profileButton.addActionListener(e -> cl.show(container, "Profile"));
    }

    public static void main(String[] args) {
        JFrame window = new JFrame();
        window.setTitle("Technician");
        window.setSize(1000, 750);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(null);

        TechnicianPanel panel = new TechnicianPanel();
        window.add(panel);

        window.setVisible(true);
    }
}