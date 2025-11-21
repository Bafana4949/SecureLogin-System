package logindialog;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class LoginDialog {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Login System");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(5, 5, 5, 5);
            gbc.fill = GridBagConstraints.HORIZONTAL;

            // Username
            gbc.gridx = 0; gbc.gridy = 0;
            frame.add(new JLabel("Username:"), gbc);
            gbc.gridx = 1;
            JTextField userField = new JTextField(15);
            frame.add(userField, gbc);

            // Password
            gbc.gridx = 0; gbc.gridy = 1;
            frame.add(new JLabel("Password:"), gbc);
            gbc.gridx = 1;
            JPasswordField passField = new JPasswordField(15);
            frame.add(passField, gbc);

            // Login Button
            gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
            gbc.insets = new Insets(15, 0, 0, 0);
            JButton loginButton = new JButton("Login");
            frame.add(loginButton, gbc);

            // Login functionality
            loginButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String username = userField.getText().trim();
                    String password = new String(passField.getPassword());
                    
                    if (username.isEmpty() || password.isEmpty()) {
                        JOptionPane.showMessageDialog(frame, 
                            "Please enter both username and password!", 
                            "Login Error", 
                            JOptionPane.ERROR_MESSAGE);
                    } else if (username.equals("BafanaDev") && password.equals("dev04*%")) {
                        JOptionPane.showMessageDialog(frame, 
                            "Login successful! Welcome, " + username + "!", 
                            "Success", 
                            JOptionPane.INFORMATION_MESSAGE);
                        // Here you can proceed to main application
                    } else {
                        JOptionPane.showMessageDialog(frame, 
                            "Invalid username or password!", 
                            "Login Failed", 
                            JOptionPane.WARNING_MESSAGE);
                        passField.setText("");
                    }
                }
            });

            // Enter key support
            passField.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    loginButton.doClick();
                }
            });

            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}