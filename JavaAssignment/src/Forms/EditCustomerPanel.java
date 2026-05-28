package Forms;

import java.awt.Color;
import java.awt.Font;

import javax.swing.*;

import Classes.CounterStaff;
import Classes.Customer;
import Classes.FileManager;
import Classes.User;

public class EditCustomerPanel extends CreateCustomerPanel {
	private Customer editingCustomer;
	
	public EditCustomerPanel(CounterStaffPanel parent) {
		super(parent);
		initializeComponents();
	}
	
	private void initializeComponents() {
		titleLabel.setText("Edit Customer");
		
		customerConfirmButton.removeActionListener(customerConfirmButton.getActionListeners()[0]);
		customerConfirmButton.addActionListener(e -> editCustomer());

		customerResetButton.removeActionListener(customerResetButton.getActionListeners()[0]);
		customerResetButton.addActionListener(e -> resetText());

		customerCancelButton.removeActionListener(customerCancelButton.getActionListeners()[0]);
		customerCancelButton.addActionListener(e -> {
			parent.changePanel(3);
		});
	}
	
	public void editCustomer() {
		String name = nameText.getText().trim();
		String contact = contactText.getText().trim();
		String email = emailText.getText().trim();
		String password = passwordText.getText().trim();
		if(FileManager.checkValidName(name) && FileManager.checkValidContact(contact) &&
				FileManager.checkValidEmail(email) && FileManager.checkRepeatingEmailOtherThanUser(editingCustomer, email) &&
				FileManager.checkValidPassword(password)) {
			editingCustomer.SetName(name);
			editingCustomer.SetContact(contact);
			editingCustomer.SetEmail(email);
			editingCustomer.SetPassword(password);
			parent.getCounterStaff().editCustomer(editingCustomer);
			parent.changePanel(3);
			parent.loadCustomerTable(null);
		}
	}
	
	public void resetText() {
		nameText.setText(editingCustomer.GetName());
		contactText.setText(editingCustomer.GetContact());
		emailText.setText(editingCustomer.GetEmail());
		passwordText.setText(editingCustomer.GetPassword());
	}
	
	public void loadEditCustomer(int editCustomerId) {
		User customer = FileManager.readUserById(editCustomerId);
		if(customer == null) {
			JOptionPane.showMessageDialog(null, "Customer doesn't exits!", "ERROR!", JOptionPane.ERROR_MESSAGE);
			parent.changePanel(3);
			return;
		}
		this.editingCustomer = (Customer) customer;
		resetText();
	}
}
