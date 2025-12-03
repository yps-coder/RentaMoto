package ui;
import models.User;
import services.UserService;
import utils.UIHelper;
import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JTextField nameField;
    private JButton registerButton;
    private UserService userService;
    private LoginFrame loginFrame;
    
    public RegisterFrame(LoginFrame loginFrame) {
        this.loginFrame = loginFrame;
        userService = new UserService();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("RENTAMOTO - Register");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 0, 0));
        
        // Left side - Branding panel
        JPanel brandingPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth(), h = getHeight();
                
                Color color1 = new Color(16, 185, 129);
                Color color2 = new Color(5, 150, 105);
                Color color3 = new Color(4, 120, 87);
                
                GradientPaint gp1 = new GradientPaint(0, 0, color1, w/2, h/2, color2);
                g2d.setPaint(gp1);
                g2d.fillRect(0, 0, w/2, h);
                
                GradientPaint gp2 = new GradientPaint(w/2, h/2, color2, w, h, color3);
                g2d.setPaint(gp2);
                g2d.fillRect(w/2, 0, w/2, h);
                
                // Decorative circles
                g2d.setColor(new Color(255, 255, 255, 20));
                g2d.fillOval(-50, -50, 250, 250);
                g2d.fillOval(w - 200, h - 200, 300, 300);
                
                g2d.setColor(new Color(255, 255, 255, 10));
                g2d.fillOval(w/2 - 120, h/2 - 120, 240, 240);
            }
        };
        brandingPanel.setLayout(new GridBagLayout());
        
        JPanel brandContent = new JPanel();
        brandContent.setLayout(new BoxLayout(brandContent, BoxLayout.Y_AXIS));
        brandContent.setOpaque(false);
        
        JLabel largeBikeIcon = new JLabel("🚴‍♀️");
        largeBikeIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 120));
        largeBikeIcon.setAlignmentX(Component.CENTER_ALIGNMENT);
        brandContent.add(largeBikeIcon);
        brandContent.add(Box.createRigidArea(new Dimension(0, 30)));
        
        JLabel brandName = new JLabel("Join RENTAMOTO");
        brandName.setFont(new Font("Segoe UI", Font.BOLD, 44));
        brandName.setForeground(Color.WHITE);
        brandName.setAlignmentX(Component.CENTER_ALIGNMENT);
        brandContent.add(brandName);
        brandContent.add(Box.createRigidArea(new Dimension(0, 15)));
        
        JLabel tagline = new JLabel("Start Your Journey Today");
        tagline.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        tagline.setForeground(new Color(255, 255, 255, 200));
        tagline.setAlignmentX(Component.CENTER_ALIGNMENT);
        brandContent.add(tagline);
        brandContent.add(Box.createRigidArea(new Dimension(0, 40)));
        
        String[] features = {"✨ Easy Registration", "🎯 Quick Setup", "🚀 Start Riding"};
        for (String feature : features) {
            JLabel featureLabel = new JLabel(feature);
            featureLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            featureLabel.setForeground(Color.WHITE);
            featureLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            brandContent.add(featureLabel);
            brandContent.add(Box.createRigidArea(new Dimension(0, 12)));
        }
        
        brandingPanel.add(brandContent);
        
        // Right side - Registration form
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        
        JPanel registerCard = new JPanel();
        registerCard.setLayout(new BoxLayout(registerCard, BoxLayout.Y_AXIS));
        registerCard.setBackground(Color.WHITE);
        registerCard.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));
        
        JLabel welcomeLabel = new JLabel("Create Account");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        welcomeLabel.setForeground(UIHelper.TEXT_PRIMARY);
        welcomeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        registerCard.add(welcomeLabel);
        registerCard.add(Box.createRigidArea(new Dimension(0, 8)));
        
        JLabel subtitleLabel = new JLabel("Join us and start renting bikes");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subtitleLabel.setForeground(UIHelper.TEXT_SECONDARY);
        subtitleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        registerCard.add(subtitleLabel);
        registerCard.add(Box.createRigidArea(new Dimension(0, 35)));
        
        // Full Name with icon
        JLabel nameLabel = new JLabel("📛 Full Name");
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        nameLabel.setForeground(UIHelper.TEXT_PRIMARY);
        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        registerCard.add(nameLabel);
        registerCard.add(Box.createRigidArea(new Dimension(0, 10)));
        
        nameField = UIHelper.createModernTextField(20);
        nameField.setMaximumSize(new Dimension(350, 50));
        nameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        registerCard.add(nameField);
        registerCard.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Username with icon
        JLabel usernameLabel = new JLabel("👤 Username");
        usernameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        usernameLabel.setForeground(UIHelper.TEXT_PRIMARY);
        usernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        registerCard.add(usernameLabel);
        registerCard.add(Box.createRigidArea(new Dimension(0, 10)));
        
        usernameField = UIHelper.createModernTextField(20);
        usernameField.setMaximumSize(new Dimension(350, 50));
        usernameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        registerCard.add(usernameField);
        registerCard.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Password with icon
        JLabel passwordLabel = new JLabel("🔒 Password");
        passwordLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        passwordLabel.setForeground(UIHelper.TEXT_PRIMARY);
        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        registerCard.add(passwordLabel);
        registerCard.add(Box.createRigidArea(new Dimension(0, 10)));
        
        passwordField = UIHelper.createModernPasswordField(20);
        passwordField.setMaximumSize(new Dimension(350, 50));
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        registerCard.add(passwordField);
        registerCard.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Confirm Password with icon
        JLabel confirmPasswordLabel = new JLabel("🔐 Confirm Password");
        confirmPasswordLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        confirmPasswordLabel.setForeground(UIHelper.TEXT_PRIMARY);
        confirmPasswordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        registerCard.add(confirmPasswordLabel);
        registerCard.add(Box.createRigidArea(new Dimension(0, 10)));
        
        confirmPasswordField = UIHelper.createModernPasswordField(20);
        confirmPasswordField.setMaximumSize(new Dimension(350, 50));
        confirmPasswordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        registerCard.add(confirmPasswordField);
        registerCard.add(Box.createRigidArea(new Dimension(0, 30)));
        
        // Register button
        registerButton = UIHelper.createModernButton("Create Account →", UIHelper.SECONDARY_COLOR, UIHelper.SECONDARY_DARK);
        registerButton.setMaximumSize(new Dimension(350, 52));
        registerButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        registerButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        registerButton.addActionListener(e -> handleRegister());
        registerCard.add(registerButton);
        registerCard.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Back button
        JButton backBtn = new JButton("← Back to Login");
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        backBtn.setForeground(UIHelper.PRIMARY_COLOR);
        backBtn.setContentAreaFilled(false);
        backBtn.setBorderPainted(false);
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        backBtn.addActionListener(e -> backToLogin());
        registerCard.add(backBtn);
        
        formPanel.add(registerCard);
        
        mainPanel.add(brandingPanel);
        mainPanel.add(formPanel);
        
        add(mainPanel);
    }
    private void handleRegister() {
        String name = nameField.getText().trim();
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        
        if (name.isEmpty() || username.isEmpty() || password.isEmpty()) {
            UIHelper.showModernDialog(this,
                    "Please fill in all fields to continue.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (username.length() < 3) {
            UIHelper.showModernDialog(this,
                    "Username must be at least 3 characters long.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (password.length() < 4) {
            UIHelper.showModernDialog(this,
                    "Password must be at least 4 characters long.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!password.equals(confirmPassword)) {
            UIHelper.showModernDialog(this,
                    "Passwords do not match. Please try again.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (userService.usernameExists(username)) {
            UIHelper.showModernDialog(this,
                    "Username already exists. Please choose another username.",
                    "Registration Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        User newUser = new User(username, password, name, "user");
        boolean success = userService.registerUser(newUser);
        if (success) {
            UIHelper.showModernDialog(this,
                    "Registration successful! Welcome to RENTAMOTO! 🎉",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            backToLogin();
        } else {
            UIHelper.showModernDialog(this,
                    "Registration failed. Please try again later.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    private void backToLogin() {
        loginFrame.setVisible(true);
        dispose();
    }
}