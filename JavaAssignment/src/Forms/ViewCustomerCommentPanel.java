package Forms;

import java.awt.Color;
import java.awt.Font;

import javax.swing.*;

import Classes.Appointment;
import Classes.Comment;
import Classes.FileManager;
import Classes.User;

public class ViewCustomerCommentPanel extends JPanel {
	// Panel basic setting
	final Color BACKGROUND_COLOR = new Color(240, 248, 255);
	final Color PANEL_COLOR = new Color(210, 228, 245);
	final Color SKY_BLUE = new Color(135, 206, 235);
	final Color BUTTON_COLOR = new Color(220,255,255);
	
	final Font DEFAULT_FONT = new Font("Verdana", Font.PLAIN, 15);
	final Font DEFAULT_BOLD = new Font("Verdana", Font.BOLD, 16);
	final Font TITLE_FONT = new Font("Verdana", Font.BOLD, 30);
	final Font SMALL_FONT = new Font("Verdana", Font.PLAIN, 12);
    final Font STAR_FONT    = new Font("Serif", Font.BOLD, 20);

    private JLabel titleLabel;
    private JLabel appointmentIdLabel;
    private JLabel customerLabel;
    private JLabel technicianLabel;
    private JLabel dateLabel;
    private JLabel statusLabel;

    private JLabel commentTitleLabel;
    private JLabel ratingLabel;
    private JLabel ratingStarsLabel;
    private JLabel commentTextLabel;
    private JTextArea commentTextArea;
    private JScrollPane commentScroll;

    private JButton backButton;

    private CounterStaffPanel parent;

    public ViewCustomerCommentPanel(CounterStaffPanel parent) {
        this.parent = parent;
        initializeComponents();
    }

    private void initializeComponents() {
        this.setLayout(null);
        this.setBackground(PANEL_COLOR);

        titleLabel = new JLabel("View Comment");
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setBounds(20, 0, 400, 50);
        this.add(titleLabel);

        appointmentIdLabel = new JLabel("Appointment ID :");
        appointmentIdLabel.setFont(DEFAULT_FONT);
        appointmentIdLabel.setBounds(20, 60, 400, 30);
        this.add(appointmentIdLabel);

        customerLabel = new JLabel("Customer :");
        customerLabel.setFont(DEFAULT_FONT);
        customerLabel.setBounds(20, 95, 400, 30);
        this.add(customerLabel);

        technicianLabel = new JLabel("Technician :");
        technicianLabel.setFont(DEFAULT_FONT);
        technicianLabel.setBounds(20, 130, 400, 30);
        this.add(technicianLabel);

        dateLabel = new JLabel("Date :");
        dateLabel.setFont(DEFAULT_FONT);
        dateLabel.setBounds(20, 165, 400, 30);
        this.add(dateLabel);

        statusLabel = new JLabel("Appointment Status :");
        statusLabel.setFont(DEFAULT_FONT);
        statusLabel.setBounds(20, 200, 400, 30);
        this.add(statusLabel);

        // ── divider label ────────────────────────────────────────
        commentTitleLabel = new JLabel("Customer Comment :");
        commentTitleLabel.setFont(DEFAULT_BOLD);
        commentTitleLabel.setBounds(20, 250, 500, 30);
        this.add(commentTitleLabel);

        ratingLabel = new JLabel("Rating :");
        ratingLabel.setFont(DEFAULT_FONT);
        ratingLabel.setBounds(20, 290, 80, 30);
        this.add(ratingLabel);

        ratingStarsLabel = new JLabel("-");
        ratingStarsLabel.setFont(STAR_FONT);
        ratingStarsLabel.setForeground(new Color(255, 180, 0));
        ratingStarsLabel.setBounds(110, 285, 200, 40);
        this.add(ratingStarsLabel);

        commentTextLabel = new JLabel("Comment :");
        commentTextLabel.setFont(DEFAULT_FONT);
        commentTextLabel.setBounds(20, 330, 150, 30);
        this.add(commentTextLabel);

        commentTextArea = new JTextArea();
        commentTextArea.setFont(DEFAULT_FONT);
        commentTextArea.setEditable(false);
        commentTextArea.setLineWrap(true); // line will wrap down when it too long
        commentTextArea.setWrapStyleWord(true); // line will wrap with full word not character
        commentTextArea.setBackground(BACKGROUND_COLOR);

        commentScroll = new JScrollPane(commentTextArea);
        commentScroll.setBounds(20, 370, 730, 200);
        commentScroll.getViewport().setBackground(BACKGROUND_COLOR);
        this.add(commentScroll);

        backButton = new JButton("Back");
        backButton.setFont(DEFAULT_FONT);
        backButton.setBounds(650, 590, 100, 40);
        FileManager.addHoverEffect(backButton, BUTTON_COLOR);
        backButton.addActionListener(e -> parent.changePanel(4));
        this.add(backButton);
    }

    public void loadComment(int appointmentId) {
        Appointment appointment = FileManager.readAppointmentById(appointmentId);
        if (appointment == null) {
            parent.changePanel(4);
            JOptionPane.showMessageDialog(null, "Appointment not found.", "Appointment not found", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Comment comment = FileManager.getCommentByAppointmentId(appointmentId, Comment.CounterStaff);
        boolean hasComment = comment != null && comment.getRating() > 0;
        if(!hasComment) {
            parent.changePanel(4);
            JOptionPane.showMessageDialog(null, "This appointment don't have comment.", "No comment", JOptionPane.ERROR_MESSAGE);
            return;
        }

        appointmentIdLabel.setText("Appointment ID : " + appointment.getAppointmentId());
        dateLabel.setText("Date : " + appointment.getDate().getDate()
                + "  " + appointment.getDate().getTime());
        statusLabel.setText("Appointment Status : " + appointment.getStatus());

        User customer = FileManager.readUserById(appointment.getCustomerId());
        customerLabel.setText("Customer : " + (customer == null ? "-" : customer.GetName()));

        User technician = FileManager.readUserById(appointment.getTechnicianId());
        technicianLabel.setText("Technician : " + (technician == null ? "-" : technician.GetName()));
        commentTextLabel.setVisible(hasComment);
        ratingLabel.setVisible(hasComment);
        ratingStarsLabel.setVisible(hasComment);
        commentScroll.setVisible(hasComment);

        if (hasComment) {
            // add stars in rating label
            int rating = comment.getRating();
            StringBuilder stars = new StringBuilder();
            for (int i = 1; i <= 5; i++) {
            	if(i <= rating) stars.append("★");
            	else stars.append("☆");
            }
            ratingStarsLabel.setText(stars.toString() + "  (" + rating + "/5)");

            String text = comment.getCommentText();
            commentTextArea.setText((text == null || text.isBlank()) ? "(No written comment.)" : text);
        }
    }
}