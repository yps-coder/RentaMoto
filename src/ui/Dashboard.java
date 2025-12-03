package ui;
import models.User;
import utils.UIHelper;
import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {
    private User currentUser;
    private JPanel contentPanel;
    private CardLayout cardLayout;
    private JButton activeButton = null;
    
    public Dashboard(User user) {
        this.currentUser = user;
        initComponents();
    }
    
    private void initComponents() {
        setTitle("RENTAMOTO - Dashboard");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(UIHelper.BACKGROUND_COLOR);
        
        JPanel topBar = createTopBar();
        mainContainer.add(topBar, BorderLayout.NORTH);
        
        JPanel sidebar = createSidebar();
        mainContainer.add(sidebar, BorderLayout.WEST);
        
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(UIHelper.BACKGROUND_COLOR);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        contentPanel.add(createHomePanel(), "HOME");
        contentPanel.add(new BikeListPanel(currentUser), "BIKES");
        contentPanel.add(new RentBikePanel(currentUser), "RENT");
        contentPanel.add(new ReturnBikePanel(currentUser), "RETURN");
        
        if (currentUser.isAdmin()) {
            contentPanel.add(new BikeManagementPanel(), "MANAGE");
            contentPanel.add(new ReportsPanel(), "REPORTS");
        }
        
        mainContainer.add(contentPanel, BorderLayout.CENTER);
        add(mainContainer);
        
        cardLayout.show(contentPanel, "HOME");
    }
    
    private JPanel createTopBar() {
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(Color.WHITE);
        topBar.setPreferredSize(new Dimension(0, 70));
        topBar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, UIHelper.BORDER_COLOR),
            BorderFactory.createEmptyBorder(15, 30, 15, 30)
        ));
        
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        leftPanel.setOpaque(false);
        leftPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        
        // Logo in dedicated panel for proper alignment
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        logoPanel.setOpaque(false);
        logoPanel.setPreferredSize(new Dimension(40, 40));
        JLabel iconLabel = new JLabel("🚴");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        logoPanel.add(iconLabel);
        leftPanel.add(logoPanel);
        
        JLabel titleLabel = new JLabel("RENTAMOTO");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(UIHelper.PRIMARY_COLOR);
        leftPanel.add(titleLabel);
        
        topBar.add(leftPanel, BorderLayout.WEST);
        
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        userPanel.setOpaque(false);
        
        JPanel userInfoPanel = new JPanel();
        userInfoPanel.setLayout(new BoxLayout(userInfoPanel, BoxLayout.Y_AXIS));
        userInfoPanel.setOpaque(false);
        
        JLabel userLabel = new JLabel(currentUser.getName());
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        userLabel.setForeground(UIHelper.TEXT_PRIMARY);
        userLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);
        userInfoPanel.add(userLabel);
        
        JLabel roleLabel = new JLabel(currentUser.getRole().toUpperCase());
        roleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        roleLabel.setForeground(UIHelper.TEXT_SECONDARY);
        roleLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);
        userInfoPanel.add(roleLabel);
        
        userPanel.add(userInfoPanel);
        
        JButton logoutButton = UIHelper.createModernButton("Logout", UIHelper.ACCENT_COLOR, new Color(225, 29, 72));
        logoutButton.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        logoutButton.addActionListener(e -> logout());
        userPanel.add(logoutButton);
        
        topBar.add(userPanel, BorderLayout.EAST);
        return topBar;
    }
    
    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(30, 41, 59));
        sidebar.setPreferredSize(new Dimension(260, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(25, 15, 25, 15));
        
        addMenuButton(sidebar, "🏠 Home", "HOME", true);
        addMenuButton(sidebar, "🚲 View Bikes", "BIKES", false);
        addMenuButton(sidebar, "🎫 Rent a Bike", "RENT", false);
        addMenuButton(sidebar, "↩️ Return Bike", "RETURN", false);
        
        if (currentUser.isAdmin()) {
            sidebar.add(Box.createRigidArea(new Dimension(0, 25)));
            
            JLabel adminLabel = new JLabel("ADMIN SECTION");
            adminLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
            adminLabel.setForeground(new Color(148, 163, 184));
            adminLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            adminLabel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 0));
            sidebar.add(adminLabel);
            
            sidebar.add(Box.createRigidArea(new Dimension(0, 15)));
            addMenuButton(sidebar, "⚙️ Manage Bikes", "MANAGE", false);
            addMenuButton(sidebar, "📊 Reports", "REPORTS", false);
        }
        
        sidebar.add(Box.createVerticalGlue());
        return sidebar;
    }
    
    private void addMenuButton(JPanel sidebar, String text, String panelName, boolean isActive) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (this == activeButton) {
                    g2d.setColor(UIHelper.PRIMARY_COLOR);
                } else if (getModel().isRollover()) {
                    g2d.setColor(new Color(51, 65, 85));
                } else {
                    g2d.setColor(new Color(30, 41, 59));
                }
                
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(230, 48));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        if (isActive) {
            activeButton = button;
        }
        
        button.addActionListener(e -> {
            if (activeButton != null) {
                activeButton.repaint();
            }
            activeButton = button;
            button.repaint();
            
            cardLayout.show(contentPanel, panelName);
            if (panelName.equals("BIKES") || panelName.equals("RETURN") || panelName.equals("MANAGE")
                    || panelName.equals("REPORTS")) {
                refreshPanel(panelName);
            }
        });
        
        sidebar.add(button);
        sidebar.add(Box.createRigidArea(new Dimension(0, 8)));
    }
    private JPanel createHomePanel() {
        JPanel homePanel = new JPanel();
        homePanel.setLayout(new BorderLayout());
        homePanel.setBackground(UIHelper.BACKGROUND_COLOR);
        
        // Header section
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(UIHelper.BACKGROUND_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        
        // Welcome text with logo in proper panel
        JPanel welcomePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        welcomePanel.setOpaque(false);
        welcomePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        welcomePanel.setMaximumSize(new Dimension(1000, 60));
        welcomePanel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        
        JLabel welcomeText = new JLabel("Welcome back, " + currentUser.getName() + "!");
        welcomeText.setFont(new Font("Segoe UI", Font.BOLD, 32));
        welcomeText.setForeground(UIHelper.TEXT_PRIMARY);
        welcomePanel.add(welcomeText);
        
        JPanel emojiPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        emojiPanel.setOpaque(false);
        emojiPanel.setPreferredSize(new Dimension(50, 50));
        emojiPanel.setBorder(BorderFactory.createEmptyBorder(3, 5, 3, 5));
        JLabel emojiLabel = new JLabel("👋");
        emojiLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        emojiLabel.setBorder(BorderFactory.createEmptyBorder(2, 5, 2, 5));
        emojiPanel.add(emojiLabel);
        welcomePanel.add(emojiPanel);
        
        headerPanel.add(welcomePanel);
        
        headerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        JLabel subtitleLabel = new JLabel("Your Complete Bike Rental Management System");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitleLabel.setForeground(UIHelper.TEXT_SECONDARY);
        subtitleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        headerPanel.add(subtitleLabel);
        
        homePanel.add(headerPanel, BorderLayout.NORTH);
        
        // Cards section
        JPanel cardsPanel = new JPanel(new GridLayout(2, 2, 25, 25));
        cardsPanel.setBackground(UIHelper.BACKGROUND_COLOR);
        cardsPanel.setBorder(BorderFactory.createEmptyBorder(0, 40, 40, 40));
        
        cardsPanel.add(createInfoCard("🚲", "View Bikes", "Browse all available bikes", UIHelper.PRIMARY_COLOR));
        cardsPanel.add(createInfoCard("🎫", "Rent a Bike", "Start your rental journey", UIHelper.SECONDARY_COLOR));
        cardsPanel.add(createInfoCard("↩️", "Return Bike", "Complete your rental", UIHelper.WARNING_COLOR));
        
        if (currentUser.isAdmin()) {
            cardsPanel.add(createInfoCard("📊", "Reports", "View analytics & insights", UIHelper.ACCENT_COLOR));
        } else {
            cardsPanel.add(createInfoCard("👤", "My Profile", "Manage your account", new Color(139, 92, 246)));
        }
        
        homePanel.add(cardsPanel, BorderLayout.CENTER);
        return homePanel;
    }
    
    private JPanel createInfoCard(String icon, String title, String description, Color accentColor) {
        JPanel cardWrapper = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Draw shadow
                for (int i = 0; i < 4; i++) {
                    g2d.setColor(new Color(0, 0, 0, 8 - i * 2));
                    g2d.drawRoundRect(i, i, getWidth() - 1 - (i * 2), getHeight() - 1 - (i * 2), 16, 16);
                }
                
                // Draw card background
                g2d.setColor(Color.WHITE);
                g2d.fillRoundRect(4, 4, getWidth() - 9, getHeight() - 9, 12, 12);
                g2d.dispose();
            }
        };
        cardWrapper.setLayout(new BorderLayout());
        cardWrapper.setOpaque(false);
        cardWrapper.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cardWrapper.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        
        // Icon with proper spacing to prevent cutting
        JPanel iconPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 8));
        iconPanel.setOpaque(false);
        iconPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        iconPanel.setBorder(BorderFactory.createEmptyBorder(5, 0, 3, 0));
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        iconLabel.setBorder(BorderFactory.createEmptyBorder(3, 5, 3, 5));
        iconPanel.add(iconLabel);
        card.add(iconPanel);
        card.add(Box.createRigidArea(new Dimension(0, 12)));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(UIHelper.TEXT_PRIMARY);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(titleLabel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        
        JLabel descLabel = new JLabel("<html>" + description + "</html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descLabel.setForeground(UIHelper.TEXT_SECONDARY);
        descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(descLabel);
        card.add(Box.createVerticalGlue());
        
        cardWrapper.add(card, BorderLayout.CENTER);
        
        // Add hover effect
        cardWrapper.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                switch(title) {
                    case "View Bikes":
                        cardLayout.show(contentPanel, "BIKES");
                        refreshPanel("BIKES");
                        break;
                    case "Rent a Bike":
                        cardLayout.show(contentPanel, "RENT");
                        break;
                    case "Return Bike":
                        cardLayout.show(contentPanel, "RETURN");
                        refreshPanel("RETURN");
                        break;
                    case "Reports":
                        cardLayout.show(contentPanel, "REPORTS");
                        refreshPanel("REPORTS");
                        break;
                    case "My Profile":
                        showProfileDialog();
                        break;
                }
            }
            
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                card.setOpaque(true);
                card.setBackground(new Color(accentColor.getRed(), accentColor.getGreen(), accentColor.getBlue(), 10));
                titleLabel.setForeground(accentColor);
                cardWrapper.repaint();
            }
            
            public void mouseExited(java.awt.event.MouseEvent evt) {
                card.setOpaque(false);
                titleLabel.setForeground(UIHelper.TEXT_PRIMARY);
                cardWrapper.repaint();
            }
        });
        
        return cardWrapper;
    }
    private void refreshPanel(String panelName) {
        Component[] components = contentPanel.getComponents();
        for (Component comp : components) {
            if (comp instanceof BikeListPanel && panelName.equals("BIKES")) {
                ((BikeListPanel) comp).refreshTable();
            } else if (comp instanceof ReturnBikePanel && panelName.equals("RETURN")) {
                ((ReturnBikePanel) comp).refreshTable();
            } else if (comp instanceof BikeManagementPanel && panelName.equals("MANAGE")) {
                ((BikeManagementPanel) comp).refreshTable();
            } else if (comp instanceof ReportsPanel && panelName.equals("REPORTS")) {
                ((ReportsPanel) comp).refreshData();
            }
        }
    }
    private void logout() {
        int result = UIHelper.showModernConfirmDialog(this,
                "Are you sure you want to logout?",
                "Confirm Logout");
        if (result == JOptionPane.YES_OPTION) {
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
            dispose();
        }
    }

    private void showProfileDialog() {
        ProfileFrame profileFrame = new ProfileFrame(currentUser);
        profileFrame.setVisible(true);
    }
}