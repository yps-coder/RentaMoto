package ui;
import models.User;
import services.UserService;
import utils.UIHelper;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton registerButton;
    private UserService userService;
    
    public LoginFrame() {
        userService = new UserService();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("RENTAMOTO - Login");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Main container with split layout
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 0, 0));
        
        // Left side - Branding panel with animated gradient
        JPanel brandingPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth(), h = getHeight();
                
                // Multi-color gradient
                Color color1 = new Color(79, 70, 229);  // Indigo
                Color color2 = new Color(99, 102, 241); // Light Indigo
                Color color3 = new Color(139, 92, 246); // Purple
                
                GradientPaint gp1 = new GradientPaint(0, 0, color1, w/2, h/2, color2);
                g2d.setPaint(gp1);
                g2d.fillRect(0, 0, w/2, h);
                
                GradientPaint gp2 = new GradientPaint(w/2, h/2, color2, w, h, color3);
                g2d.setPaint(gp2);
                g2d.fillRect(w/2, 0, w/2, h);
                
                // Add decorative circles
                g2d.setColor(new Color(255, 255, 255, 20));
                g2d.fillOval(-50, -50, 200, 200);
                g2d.fillOval(w - 180, h - 180, 250, 250);
                
                g2d.setColor(new Color(255, 255, 255, 10));
                g2d.fillOval(w/2 - 100, h/2 - 100, 200, 200);
            }
        };
        brandingPanel.setLayout(new GridBagLayout());
        
        JPanel brandContent = new JPanel();
        brandContent.setLayout(new BoxLayout(brandContent, BoxLayout.Y_AXIS));
        brandContent.setOpaque(false);
        
        // Large bike icon
        JLabel largeBikeIcon = new JLabel("🚴‍♂️");
        largeBikeIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 120));
        largeBikeIcon.setAlignmentX(Component.CENTER_ALIGNMENT);
        brandContent.add(largeBikeIcon);
        brandContent.add(Box.createRigidArea(new Dimension(0, 30)));
        
        // Brand name
        JLabel brandName = new JLabel("RENTAMOTO");
        brandName.setFont(new Font("Segoe UI", Font.BOLD, 48));
        brandName.setForeground(Color.WHITE);
        brandName.setAlignmentX(Component.CENTER_ALIGNMENT);
        brandContent.add(brandName);
        brandContent.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Tagline
        JLabel tagline = new JLabel("Your Premium Bike Rental Solution");
        tagline.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        tagline.setForeground(new Color(255, 255, 255, 200));
        tagline.setAlignmentX(Component.CENTER_ALIGNMENT);
        brandContent.add(tagline);
        brandContent.add(Box.createRigidArea(new Dimension(0, 40)));
        
        // Feature badges
        String[] features = {"🌟 Premium Bikes", "⚡ Instant Booking", "🔒 Secure & Safe"};
        for (String feature : features) {
            JLabel featureLabel = new JLabel(feature);
            featureLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            featureLabel.setForeground(Color.WHITE);
            featureLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            brandContent.add(featureLabel);
            brandContent.add(Box.createRigidArea(new Dimension(0, 12)));
        }
        
        brandingPanel.add(brandContent);
        
        // Right side - Login form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        
        JPanel loginCard = new JPanel();
        loginCard.setLayout(new BoxLayout(loginCard, BoxLayout.Y_AXIS));
        loginCard.setBackground(Color.WHITE);
        loginCard.setBorder(BorderFactory.createEmptyBorder(50, 60, 50, 60));
        loginCard.setMaximumSize(new Dimension(400, 600));
        
        // Welcome text
        JLabel welcomeLabel = new JLabel("Welcome Back!");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        welcomeLabel.setForeground(UIHelper.TEXT_PRIMARY);
        welcomeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginCard.add(welcomeLabel);
        loginCard.add(Box.createRigidArea(new Dimension(0, 8)));
        
        JLabel subtitleLabel = new JLabel("Login to continue your journey");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subtitleLabel.setForeground(UIHelper.TEXT_SECONDARY);
        subtitleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginCard.add(subtitleLabel);
        loginCard.add(Box.createRigidArea(new Dimension(0, 45)));
        
        // Username field with icon
        JPanel usernamePanel = new JPanel();
        usernamePanel.setLayout(new BoxLayout(usernamePanel, BoxLayout.Y_AXIS));
        usernamePanel.setOpaque(false);
        usernamePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel usernameLabel = new JLabel("👤 Username");
        usernameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        usernameLabel.setForeground(UIHelper.TEXT_PRIMARY);
        usernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        usernamePanel.add(usernameLabel);
        usernamePanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        usernameField = UIHelper.createModernTextField(20);
        usernameField.setMaximumSize(new Dimension(350, 50));
        usernameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        usernamePanel.add(usernameField);
        
        loginCard.add(usernamePanel);
        loginCard.add(Box.createRigidArea(new Dimension(0, 25)));
        
        // Password field with icon
        JPanel passwordPanel = new JPanel();
        passwordPanel.setLayout(new BoxLayout(passwordPanel, BoxLayout.Y_AXIS));
        passwordPanel.setOpaque(false);
        passwordPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel passwordLabel = new JLabel("🔒 Password");
        passwordLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        passwordLabel.setForeground(UIHelper.TEXT_PRIMARY);
        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordPanel.add(passwordLabel);
        passwordPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        passwordField = UIHelper.createModernPasswordField(20);
        passwordField.setMaximumSize(new Dimension(350, 50));
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        passwordPanel.add(passwordField);
        
        loginCard.add(passwordPanel);
        loginCard.add(Box.createRigidArea(new Dimension(0, 35)));
        
        // Login button with enhanced styling
        loginButton = UIHelper.createModernButton("Sign In →", UIHelper.PRIMARY_COLOR, UIHelper.PRIMARY_DARK);
        loginButton.setMaximumSize(new Dimension(350, 52));
        loginButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        loginButton.addActionListener(e -> handleLogin());
        loginCard.add(loginButton);
        loginCard.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Divider with text
        JPanel dividerPanel = new JPanel(new BorderLayout());
        dividerPanel.setMaximumSize(new Dimension(350, 20));
        dividerPanel.setOpaque(false);
        dividerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JSeparator leftSep = new JSeparator();
        JSeparator rightSep = new JSeparator();
        JLabel orLabel = new JLabel(" or ");
        orLabel.setForeground(UIHelper.TEXT_SECONDARY);
        orLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        dividerPanel.add(leftSep, BorderLayout.WEST);
        dividerPanel.add(orLabel, BorderLayout.CENTER);
        dividerPanel.add(rightSep, BorderLayout.EAST);
        loginCard.add(dividerPanel);
        loginCard.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Register button - outlined style
        registerButton = createOutlinedButton("Create New Account", UIHelper.SECONDARY_COLOR);
        registerButton.setMaximumSize(new Dimension(350, 52));
        registerButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        registerButton.addActionListener(e -> openRegisterFrame());
        loginCard.add(registerButton);
        
        formPanel.add(loginCard);
        
        // Add both panels to main
        mainPanel.add(brandingPanel);
        mainPanel.add(formPanel);
        
        add(mainPanel);
        
        passwordField.addActionListener(e -> handleLogin());
    }
    
    private JButton createOutlinedButton(String text, Color borderColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isPressed()) {
                    g2d.setColor(new Color(borderColor.getRed(), borderColor.getGreen(), borderColor.getBlue(), 30));
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                } else if (getModel().isRollover()) {
                    g2d.setColor(new Color(borderColor.getRed(), borderColor.getGreen(), borderColor.getBlue(), 20));
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                } else {
                    g2d.setColor(Color.WHITE);
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                }
                
                g2d.setColor(borderColor);
                g2d.setStroke(new BasicStroke(2));
                g2d.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 12, 12);
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setForeground(borderColor);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(12, 24, 12, 24));
        return button;
    }
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            UIHelper.showModernDialog(this, "Please enter both username and password.", 
                "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        User user = userService.login(username, password);
        if (user != null) {
            UIHelper.showModernDialog(this, "Welcome back, " + user.getName() + "! 🎉", 
                "Login Successful", JOptionPane.INFORMATION_MESSAGE);
            Dashboard dashboard = new Dashboard(user);
            dashboard.setVisible(true);
            dispose();
        } else {
            UIHelper.showModernDialog(this, "Invalid username or password. Please try again.", 
                "Login Failed", JOptionPane.ERROR_MESSAGE);
            passwordField.setText("");
        }
    }
    
    private void openRegisterFrame() {
        RegisterFrame registerFrame = new RegisterFrame(this);
        registerFrame.setVisible(true);
        setVisible(false);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new LoginFrame().setVisible(true);
        });
    }
}