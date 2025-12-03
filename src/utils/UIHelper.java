package utils;
import javax.swing.*;
import javax.swing.border.AbstractBorder;
import java.awt.*;

public class UIHelper {
    // Modern color palette
    public static final Color PRIMARY_COLOR = new Color(99, 102, 241); // Indigo
    public static final Color PRIMARY_DARK = new Color(79, 70, 229);
    public static final Color PRIMARY_LIGHT = new Color(129, 140, 248);
    public static final Color SECONDARY_COLOR = new Color(16, 185, 129); // Emerald
    public static final Color SECONDARY_DARK = new Color(5, 150, 105);
    public static final Color ACCENT_COLOR = new Color(244, 63, 94); // Rose
    public static final Color WARNING_COLOR = new Color(251, 146, 60); // Orange
    public static final Color BACKGROUND_COLOR = new Color(249, 250, 251);
    public static final Color CARD_COLOR = Color.WHITE;
    public static final Color TEXT_PRIMARY = new Color(17, 24, 39);
    public static final Color TEXT_SECONDARY = new Color(107, 114, 128);
    public static final Color BORDER_COLOR = new Color(229, 231, 235);
    
    public static void styleButton(JButton button, Color backgroundColor, Color foregroundColor) {
        button.setBackground(backgroundColor);
        button.setForeground(foregroundColor);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
    
    public static void styleButton(JButton button, Color backgroundColor, Color foregroundColor, int padding) {
        styleButton(button, backgroundColor, foregroundColor);
        button.setBorder(BorderFactory.createEmptyBorder(padding, padding * 2, padding, padding * 2));
    }
    
    public static JButton createStyledButton(String text, Color backgroundColor, int fontSize) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, fontSize));
        styleButton(button, backgroundColor, Color.WHITE, 10);
        return button;
    }
    
    public static JButton createModernButton(String text, Color bgColor, Color hoverColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isPressed()) {
                    g2d.setColor(bgColor.darker());
                } else if (getModel().isRollover()) {
                    g2d.setColor(hoverColor);
                } else {
                    g2d.setColor(bgColor);
                }
                
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(12, 24, 12, 24));
        return button;
    }
    
    public static void showModernDialog(Component parent, String message, String title, int messageType) {
        // Main container panel with extra padding
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(35, 50, 35, 50));
        mainPanel.setPreferredSize(new Dimension(500, 300));
        
        // Content panel with proper layout
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.WHITE);
        
        // Icon based on message type
        String icon = "ℹ️";
        Color iconColor = PRIMARY_COLOR;
        if (messageType == JOptionPane.ERROR_MESSAGE) {
            icon = "❌";
            iconColor = ACCENT_COLOR;
        } else if (messageType == JOptionPane.WARNING_MESSAGE) {
            icon = "⚠️";
            iconColor = WARNING_COLOR;
        } else if (messageType == JOptionPane.INFORMATION_MESSAGE) {
            icon = "✅";
            iconColor = SECONDARY_COLOR;
        }
        
        // Icon with proper spacing
        JPanel iconPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        iconPanel.setOpaque(false);
        iconPanel.setMaximumSize(new Dimension(450, 65));
        iconPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 38));
        iconLabel.setBorder(BorderFactory.createEmptyBorder(5, 8, 5, 8));
        iconPanel.add(iconLabel);
        contentPanel.add(iconPanel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 12)));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(iconColor);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPanel.add(titleLabel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Create a text area with proper wrapping
        JTextArea messageArea = new JTextArea(message);
        messageArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        messageArea.setForeground(TEXT_SECONDARY);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        messageArea.setEditable(false);
        messageArea.setOpaque(false);
        messageArea.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        messageArea.setColumns(30);
        messageArea.setRows(4);
        messageArea.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JPanel messageWrapper = new JPanel(new BorderLayout());
        messageWrapper.setOpaque(false);
        messageWrapper.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        messageWrapper.add(messageArea, BorderLayout.CENTER);
        contentPanel.add(messageWrapper);
        
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        JOptionPane.showMessageDialog(parent, mainPanel, title, JOptionPane.PLAIN_MESSAGE);
    }
    
    public static int showModernConfirmDialog(Component parent, String message, String title) {
        // Main container panel with extra padding
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(35, 50, 35, 50));
        mainPanel.setPreferredSize(new Dimension(500, 300));
        
        // Content panel with proper layout
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.WHITE);
        
        // Icon with proper spacing
        JPanel iconPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        iconPanel.setOpaque(false);
        iconPanel.setMaximumSize(new Dimension(450, 65));
        iconPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
        JLabel iconLabel = new JLabel("❓");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 38));
        iconLabel.setBorder(BorderFactory.createEmptyBorder(5, 8, 5, 8));
        iconPanel.add(iconLabel);
        contentPanel.add(iconPanel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 12)));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(PRIMARY_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPanel.add(titleLabel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Create a text area with proper wrapping
        JTextArea messageArea = new JTextArea(message);
        messageArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        messageArea.setForeground(TEXT_SECONDARY);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        messageArea.setEditable(false);
        messageArea.setOpaque(false);
        messageArea.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        messageArea.setColumns(30);
        messageArea.setRows(4);
        messageArea.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JPanel messageWrapper = new JPanel(new BorderLayout());
        messageWrapper.setOpaque(false);
        messageWrapper.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        messageWrapper.add(messageArea, BorderLayout.CENTER);
        contentPanel.add(messageWrapper);
        
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        return JOptionPane.showConfirmDialog(parent, mainPanel, title, 
            JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE);
    }
    
    public static JPanel createRoundedPanel(Color bgColor, int radius) {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(bgColor);
                g2d.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
                g2d.dispose();
                super.paintComponent(g);
            }
        };
    }
    
    public static JPanel createShadowPanel() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Draw shadow
                for (int i = 0; i < 5; i++) {
                    g2d.setColor(new Color(0, 0, 0, 10 - i * 2));
                    g2d.drawRoundRect(i, i, getWidth() - 1 - (i * 2), getHeight() - 1 - (i * 2), 16, 16);
                }
                
                // Draw card background
                g2d.setColor(getBackground());
                g2d.fillRoundRect(5, 5, getWidth() - 11, getHeight() - 11, 12, 12);
                g2d.dispose();
            }
        };
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return panel;
    }
    
    public static JTextField createModernTextField(int columns) {
        JTextField field = new JTextField(columns);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(BORDER_COLOR, 8),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        return field;
    }
    
    public static JPasswordField createModernPasswordField(int columns) {
        JPasswordField field = new JPasswordField(columns);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(BORDER_COLOR, 8),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        return field;
    }
    
    public static class RoundedBorder extends AbstractBorder {
        private Color color;
        private int radius;
        
        public RoundedBorder(Color color, int radius) {
            this.color = color;
            this.radius = radius;
        }
        
        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setColor(color);
            g2d.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
            g2d.dispose();
        }
        
        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(2, 2, 2, 2);
        }
    }
}