package ui;
import models.Bike;
import models.User;
import services.BikeService;
import utils.UIHelper;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class BikeListPanel extends JPanel {
    private JTable bikesTable;
    private DefaultTableModel tableModel;
    private BikeService bikeService;
    
    public BikeListPanel(User user) {
        this.bikeService = new BikeService();
        initComponents();
        loadBikes();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(15, 15));
        setBackground(UIHelper.BACKGROUND_COLOR);
        setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        
        // Header section
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(UIHelper.BACKGROUND_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 5, 20, 0));
        
        // Title with logo in proper panel
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        titlePanel.setBackground(UIHelper.BACKGROUND_COLOR);
        
        JLabel logoLabel = new JLabel("🚲");
        logoLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));
        titlePanel.add(logoLabel);
        
        JLabel titleLabel = new JLabel("Available Bikes");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(UIHelper.TEXT_PRIMARY);
        titlePanel.add(titleLabel);
        
        headerPanel.add(titlePanel, BorderLayout.WEST);
        
        JButton refreshButton = UIHelper.createModernButton("🔄 Refresh", UIHelper.PRIMARY_COLOR, UIHelper.PRIMARY_DARK);
        refreshButton.addActionListener(_ -> refreshTable());
        headerPanel.add(refreshButton, BorderLayout.EAST);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Table section
        String[] columns = { "ID", "Model", "Rate/Hour", "Availability", "Maintenance" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        bikesTable = new JTable(tableModel);
        bikesTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        bikesTable.setRowHeight(50);
        bikesTable.setSelectionBackground(new Color(99, 102, 241, 40));
        bikesTable.setSelectionForeground(UIHelper.TEXT_PRIMARY);
        bikesTable.setGridColor(UIHelper.BORDER_COLOR);
        bikesTable.setShowVerticalLines(true);
        bikesTable.setShowHorizontalLines(true);
        bikesTable.setIntercellSpacing(new Dimension(1, 1));
        
        JTableHeader header = bikesTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 15));
        header.setBackground(new Color(79, 70, 229)); // Darker indigo for better contrast
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 55));
        header.setBorder(BorderFactory.createEmptyBorder());
        header.setOpaque(true);
        
        // Custom header renderer for better visibility
        header.setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = new JLabel(value.toString());
                label.setFont(new Font("Segoe UI", Font.BOLD, 15));
                label.setForeground(Color.WHITE);
                label.setBackground(new Color(79, 70, 229));
                label.setOpaque(true);
                label.setHorizontalAlignment(SwingConstants.CENTER);
                label.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
                return label;
            }
        });
        
        // Custom cell renderer for styling
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component comp = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (!isSelected) {
                    if (row % 2 == 0) {
                        comp.setBackground(Color.WHITE);
                    } else {
                        comp.setBackground(new Color(249, 250, 251));
                    }
                }
                
                setFont(new Font("Segoe UI", Font.PLAIN, 14));
                setForeground(UIHelper.TEXT_PRIMARY);
                setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
                
                // Special styling for status columns
                if (column == 3 && value != null) { // Availability
                    String status = value.toString();
                    if (status.equalsIgnoreCase("available")) {
                        setForeground(UIHelper.SECONDARY_COLOR);
                        setFont(new Font("Segoe UI", Font.BOLD, 14));
                    } else {
                        setForeground(UIHelper.ACCENT_COLOR);
                        setFont(new Font("Segoe UI", Font.BOLD, 14));
                    }
                } else if (column == 4 && value != null) { // Maintenance
                    String status = value.toString();
                    if (status.equalsIgnoreCase("good")) {
                        setForeground(UIHelper.SECONDARY_COLOR);
                    } else if (status.equalsIgnoreCase("fair")) {
                        setForeground(UIHelper.WARNING_COLOR);
                    } else {
                        setForeground(UIHelper.ACCENT_COLOR);
                    }
                    setFont(new Font("Segoe UI", Font.BOLD, 14));
                } else if (column == 2) { // Rate
                    setFont(new Font("Segoe UI", Font.BOLD, 14));
                    setForeground(UIHelper.PRIMARY_COLOR);
                }
                
                return comp;
            }
        };
        
        for (int i = 0; i < bikesTable.getColumnCount(); i++) {
            bikesTable.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }
        
        JScrollPane scrollPane = new JScrollPane(bikesTable);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
            new UIHelper.RoundedBorder(UIHelper.BORDER_COLOR, 12),
            BorderFactory.createEmptyBorder()
        ));
        scrollPane.setBackground(Color.WHITE);
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        add(scrollPane, BorderLayout.CENTER);
    }
    private void loadBikes() {
        tableModel.setRowCount(0);
        List<Bike> bikes = bikeService.getAllBikes();
        for (Bike bike : bikes) {
            Object[] row = {
                    bike.getId(),
                    bike.getModel(),
                    "$" + bike.getRatePerHour(),
                    bike.getAvailabilityStatus(),
                    bike.getMaintenanceStatus()
            };
            tableModel.addRow(row);
        }
    }
    public void refreshTable() {
        loadBikes();
        UIHelper.showModernDialog(this,
                "Table refreshed successfully! All data is up to date.",
                "Refresh Complete",
                JOptionPane.INFORMATION_MESSAGE);
    }
}