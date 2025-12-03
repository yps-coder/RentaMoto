package ui;
import models.User;
import utils.UIHelper;
import javax.swing.*;
import java.awt.*;

public class ProfileFrame extends JFrame {
    private User currentUser;
    
    public ProfileFrame(User user) {
        this.currentUser = user;
        initComponents();
    }
    
    private void initComponents() {
        setTitle("RENTAMOTO - My Profile");
        setSize(580, 750);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Main panel with gradient background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth(), h = getHeight();
                Color color1 = UIHelper.BACKGROUND_COLOR;
                Color color2 = new Color(241, 245, 249);
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        
        // Header with back button
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        
        JButton backButton = new JButton("← Back");
        backButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        backButton.setForeground(UIHelper.PRIMARY_COLOR);
        backButton.setContentAreaFilled(false);
        backButton.setBorderPainted(false);
        backButton.setFocusPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.addActionListener(e -> dispose());
        headerPanel.add(backButton, BorderLayout.WEST);
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Profile card
        JPanel profileCard = UIHelper.createShadowPanel();
        profileCard.setLayout(new BoxLayout(profileCard, BoxLayout.Y_AXIS));
        profileCard.setBackground(Color.WHITE);
        profileCard.setBorder(BorderFactory.createEmptyBorder(35, 45, 35, 45));
        
        // Profile icon with proper spacing
        JPanel iconPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 8));
        iconPanel.setOpaque(false);
        iconPanel.setMaximumSize(new Dimension(500, 85));
        iconPanel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        JLabel profileIcon = new JLabel("👤");
        profileIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 65));
        profileIcon.setBorder(BorderFactory.createEmptyBorder(3, 8, 3, 8));
        iconPanel.add(profileIcon);
        profileCard.add(iconPanel);
        profileCard.add(Box.createRigidArea(new Dimension(0, 12)));
        
        // User name
        JLabel nameLabel = new JLabel(currentUser.getName());
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        nameLabel.setForeground(UIHelper.TEXT_PRIMARY);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        profileCard.add(nameLabel);
        profileCard.add(Box.createRigidArea(new Dimension(0, 8)));
        
        // Role badge
        JPanel roleBadge = createBadge(currentUser.getRole().toUpperCase(), 
            currentUser.isAdmin() ? UIHelper.ACCENT_COLOR : UIHelper.SECONDARY_COLOR);
        roleBadge.setAlignmentX(Component.CENTER_ALIGNMENT);
        profileCard.add(roleBadge);
        profileCard.add(Box.createRigidArea(new Dimension(0, 30)));
        
        // Divider
        JSeparator separator = new JSeparator();
        separator.setMaximumSize(new Dimension(440, 1));
        separator.setForeground(UIHelper.BORDER_COLOR);
        separator.setAlignmentX(Component.CENTER_ALIGNMENT);
        profileCard.add(separator);
        profileCard.add(Box.createRigidArea(new Dimension(0, 25)));
        
        // Profile details container with proper spacing
        JPanel detailsContainer = new JPanel();
        detailsContainer.setLayout(new BoxLayout(detailsContainer, BoxLayout.Y_AXIS));
        detailsContainer.setOpaque(false);
        detailsContainer.setAlignmentX(Component.CENTER_ALIGNMENT);
        detailsContainer.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
        
        detailsContainer.add(createProfileDetail("🆔 User ID", String.valueOf(currentUser.getId())));
        detailsContainer.add(Box.createRigidArea(new Dimension(0, 10)));
        detailsContainer.add(createProfileDetail("👤 Username", currentUser.getUsername()));
        detailsContainer.add(Box.createRigidArea(new Dimension(0, 10)));
        detailsContainer.add(createProfileDetail("📛 Full Name", currentUser.getName()));
        detailsContainer.add(Box.createRigidArea(new Dimension(0, 10)));
        detailsContainer.add(createProfileDetail("🎭 Role", currentUser.getRole().toUpperCase()));
        
        profileCard.add(detailsContainer);
        profileCard.add(Box.createRigidArea(new Dimension(0, 25)));
        
        // Action buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.setOpaque(false);
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JButton editButton = UIHelper.createModernButton("✏️ Edit", UIHelper.PRIMARY_COLOR, UIHelper.PRIMARY_DARK);
        editButton.addActionListener(e -> UIHelper.showModernDialog(this, 
            "Profile editing feature coming soon!", "Edit Profile", JOptionPane.INFORMATION_MESSAGE));
        buttonPanel.add(editButton);
        
        JButton changePasswordButton = UIHelper.createModernButton("🔒 Password", UIHelper.SECONDARY_COLOR, UIHelper.SECONDARY_DARK);
        changePasswordButton.addActionListener(e -> UIHelper.showModernDialog(this, 
            "Password change feature coming soon!", "Change Password", JOptionPane.INFORMATION_MESSAGE));
        buttonPanel.add(changePasswordButton);
        
        profileCard.add(buttonPanel);
        
        mainPanel.add(profileCard, BorderLayout.CENTER);
        add(mainPanel);
    }
    
    private JPanel createProfileDetail(String label, String value) {
        JPanel detailPanel = new JPanel(new BorderLayout(12, 0));
        detailPanel.setOpaque(false);
        detailPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        detailPanel.setMaximumSize(new Dimension(420, 45));
        
        JLabel labelComp = new JLabel(label);
        labelComp.setFont(new Font("Segoe UI", Font.BOLD, 15));
        labelComp.setForeground(UIHelper.TEXT_SECONDARY);
        labelComp.setPreferredSize(new Dimension(135, 25));
        
        JLabel valueComp = new JLabel(value);
        valueComp.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        valueComp.setForeground(UIHelper.TEXT_PRIMARY);
        
        detailPanel.add(labelComp, BorderLayout.WEST);
        detailPanel.add(valueComp, BorderLayout.CENTER);
        
        return detailPanel;
    }
    
    private JPanel createBadge(String text, Color color) {
        JPanel badge = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 30));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2d.dispose();
            }
        };
        badge.setOpaque(false);
        badge.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        
        JLabel badgeLabel = new JLabel(text);
        badgeLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        badgeLabel.setForeground(color);
        badge.add(badgeLabel);
        
        return badge;
    }
}
