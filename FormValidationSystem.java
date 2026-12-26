import javax.swing.*;
import java.awt.*;
import java.util.regex.Pattern;

public class FormValidationSystem extends JFrame {

    private JTextField nameField;
    private JTextField emailField;
    private JTextField phoneField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JLabel messageLabel;

    public FormValidationSystem() {
        setTitle("Form Validation System");
        setSize(480, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(245, 248, 252));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(7, 0, 7, 0);

        JLabel heading = new JLabel("Registration Form", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(new Color(24, 50, 95));
        gbc.gridy = 0;
        mainPanel.add(heading, gbc);

        nameField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();
        passwordField = new JPasswordField();
        confirmPasswordField = new JPasswordField();

        addField(mainPanel, gbc, "Full Name", nameField, 1);
        addField(mainPanel, gbc, "Email Address", emailField, 3);
        addField(mainPanel, gbc, "Phone Number", phoneField, 5);
        addField(mainPanel, gbc, "Password", passwordField, 7);
        addField(mainPanel, gbc, "Confirm Password", confirmPasswordField, 9);

        JButton submitButton = new JButton("Submit");
        submitButton.setFont(new Font("Arial", Font.BOLD, 15));
        submitButton.setBackground(new Color(0, 153, 204));
        submitButton.setForeground(Color.WHITE);
        submitButton.setFocusPainted(false);
        submitButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        submitButton.addActionListener(e -> validateForm());

        gbc.gridy = 11;
        gbc.insets = new Insets(18, 0, 8, 0);
        mainPanel.add(submitButton, gbc);

        messageLabel = new JLabel("Please fill in all the details.", SwingConstants.CENTER);
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        messageLabel.setForeground(new Color(80, 80, 80));
        gbc.gridy = 12;
        gbc.insets = new Insets(8, 0, 5, 0);
        mainPanel.add(messageLabel, gbc);

        add(mainPanel);
    }

    private void addField(JPanel panel, GridBagConstraints gbc,
                          String labelText, JTextField field, int row) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setForeground(new Color(45, 55, 72));

        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(300, 34));

        gbc.gridy = row;
        gbc.insets = new Insets(9, 0, 2, 0);
        panel.add(label, gbc);

        gbc.gridy = row + 1;
        gbc.insets = new Insets(2, 0, 5, 0);
        panel.add(field, gbc);
    }

    private void validateForm() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        if (name.isEmpty()) {
            showError("Please enter your full name.", nameField);
            return;
        }

        if (!name.matches("[a-zA-Z ]+")) {
            showError("Name should contain only letters and spaces.", nameField);
            return;
        }

        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        if (!Pattern.matches(emailRegex, email)) {
            showError("Please enter a valid email address.", emailField);
            return;
        }

        if (!phone.matches("[0-9]{10}")) {
            showError("Phone number must contain exactly 10 digits.", phoneField);
            return;
        }

        String passwordRegex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%&*!]).{8,}$";
        if (!Pattern.matches(passwordRegex, password)) {
            showError("Password needs 8 characters, uppercase, lowercase, number and special character.", passwordField);
            return;
        }

        if (!password.equals(confirmPassword)) {
            showError("Passwords do not match.", confirmPasswordField);
            return;
        }

        messageLabel.setForeground(new Color(0, 130, 70));
        messageLabel.setText("Registration successful! All details are valid.");
        JOptionPane.showMessageDialog(this,
                "Your form has been submitted successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void showError(String message, JComponent field) {
        messageLabel.setForeground(new Color(190, 35, 45));
        messageLabel.setText(message);
        field.setToolTipText(message);
        field.requestFocusInWindow();
        JOptionPane.showMessageDialog(this, message, "Validation Error",
                JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FormValidationSystem form = new FormValidationSystem();
            form.setVisible(true);
        });
    }
}
