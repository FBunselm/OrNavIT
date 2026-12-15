package com.ornavit.ui.component;

import com.ornavit.domain.connection.ConnectionProfile;
import java.awt.Component;
import java.awt.GridLayout;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public final class ConnectionDialog {
    private ConnectionDialog() {
    }

    public static ConnectionProfile showDialog(Component parent) {
        JTextField nameField = new JTextField("Local database");
        JTextField jdbcUrlField = new JTextField();
        JTextField userField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JTextField driverField = new JTextField();

        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
        panel.add(new JLabel("Name"));
        panel.add(nameField);
        panel.add(new JLabel("JDBC URL"));
        panel.add(jdbcUrlField);
        panel.add(new JLabel("User"));
        panel.add(userField);
        panel.add(new JLabel("Password"));
        panel.add(passwordField);
        panel.add(new JLabel("Driver class"));
        panel.add(driverField);

        int result = JOptionPane.showConfirmDialog(
                parent,
                panel,
                "Database connection",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION) {
            return null;
        }

        return new ConnectionProfile(
                nameField.getText(),
                jdbcUrlField.getText(),
                userField.getText(),
                new String(passwordField.getPassword()),
                driverField.getText());
    }
}
