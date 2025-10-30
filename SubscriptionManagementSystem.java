import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class SubscriptionManagementSystem extends JFrame {
    private JTextField nameField, emailField;
    private JComboBox<String> planBox;
    private JTextArea displayArea;

    private ArrayList<String> subscriptions = new ArrayList<>();
    private static final String FILE_NAME = "subscriptions.txt";

    public SubscriptionManagementSystem() {
        // Frame properties
        setTitle("🌈 Subscription Management System");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(240, 248, 255));

        // Title label
        JLabel titleLabel = new JLabel("Subscription Management System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(new Color(0, 102, 204));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        add(titleLabel, BorderLayout.NORTH);

        // Form panel
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBackground(new Color(255, 255, 255));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel nameLabel = new JLabel("Full Name:");
        nameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        nameField = new JTextField();

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        emailField = new JTextField();

        JLabel planLabel = new JLabel("Subscription Plan:");
        planLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        String[] plans = {"Basic - $5/month", "Standard - $10/month", "Premium - $20/month"};
        planBox = new JComboBox<>(plans);
        planBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        planBox.setBackground(new Color(230, 245, 255));

        JButton addButton = new JButton("➕ Add Subscription");
        addButton.setBackground(new Color(0, 153, 76));
        addButton.setForeground(Color.WHITE);
        addButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        addButton.setFocusPainted(false);

        JButton viewButton = new JButton("📋 View Subscriptions");
        viewButton.setBackground(new Color(0, 102, 204));
        viewButton.setForeground(Color.WHITE);
        viewButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        viewButton.setFocusPainted(false);

        // Add components to form panel
        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(emailLabel);
        formPanel.add(emailField);
        formPanel.add(planLabel);
        formPanel.add(planBox);
        formPanel.add(addButton);
        formPanel.add(viewButton);
        add(formPanel, BorderLayout.CENTER);

        // Display area
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        displayArea.setBackground(new Color(245, 248, 255));
        displayArea.setBorder(BorderFactory.createTitledBorder("Stored Subscriptions"));
        add(new JScrollPane(displayArea), BorderLayout.SOUTH);

        // Load saved data
        loadSubscriptions();

        // Button Actions
        addButton.addActionListener(e -> addSubscription());
        viewButton.addActionListener(e -> displaySubscriptions());
    }

    private void addSubscription() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String plan = planBox.getSelectedItem().toString();

        if (name.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String record = String.format("Name: %s | Email: %s | Plan: %s", name, email, plan);
        subscriptions.add(record);

        // Save to file
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(record + "\n");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving data!", "File Error", JOptionPane.ERROR_MESSAGE);
        }

        JOptionPane.showMessageDialog(this, "Subscription added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        nameField.setText("");
        emailField.setText("");
        planBox.setSelectedIndex(0);
    }

    private void loadSubscriptions() {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    subscriptions.add(line);
                }
            } catch (IOException e) {
                System.err.println("Error loading subscriptions: " + e.getMessage());
            }
        }
    }

    private void displaySubscriptions() {
        if (subscriptions.isEmpty()) {
            displayArea.setText("No subscriptions found.\n");
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("----- Subscription Records -----\n");
        for (String s : subscriptions) {
            sb.append(s).append("\n");
        }
        displayArea.setText(sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SubscriptionManagementSystem().setVisible(true);
        });
    }
}
