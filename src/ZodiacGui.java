package src;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.Map;
import java.io.File;

public class ZodiacGui extends JFrame {

    // --- Color Scheme Definition ---
    private static final Color DARK_BG = new Color(30, 33, 43);       // Deep Space/Navy
    private static final Color CARD_BG = new Color(45, 49, 66);       // Slightly lighter card background
    private static final Color ACCENT_BLUE = new Color(137, 180, 250); // Celestial Blue Accent
    private static final Color LIGHT_TEXT = new Color(220, 220, 220); // FIX: Used for main text, table foreground
    private static final Color DARK_TEXT_CONTRAST = new Color(0, 0, 0); // FIX: Used for dropdown list and text fields
    
    
    // GUI Components
    private JComboBox<String> zodiacTypeComboBox;
    private JLabel dayLabel, monthLabel, yearLabel;
    private JTextField dayField, monthField, yearField;
    private JButton calculateButton;
    
    // Output Components for new design
    private JSplitPane outputSplitPane;
    private JLabel imageLabel;
    private JTable resultTable;
    private DefaultTableModel tableModel;
    private JScrollPane tableScrollPane;
    
    private final ZodiacDBFetcher dbFetcher = new ZodiacDBFetcher();

    public ZodiacGui() {
        super("Zodiac Sign Calculator");
        // Apply dark theme settings
        applyCosmologyTheme();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 650); 
        setMinimumSize(new Dimension(650, 500)); // Ensure it's large enough for content
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(DARK_BG);

        // --- Input Panel Setup ---
        JPanel inputPanel = createInputPanel();
        
        // --- Output Panel Setup (The New Design) ---
        
        // 1. Image Panel (Left Side of Split Pane)
        imageLabel = new JLabel("Select a Zodiac", SwingConstants.CENTER);
        imageLabel.setPreferredSize(new Dimension(250, 400));
        imageLabel.setForeground(ACCENT_BLUE);
        imageLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        imageLabel.setVerticalTextPosition(SwingConstants.BOTTOM);
        imageLabel.setHorizontalTextPosition(SwingConstants.CENTER);
        
        JPanel imagePanel = new JPanel(new BorderLayout());
        imagePanel.setBackground(CARD_BG);
        imagePanel.add(imageLabel, BorderLayout.CENTER);

        // 2. Table Panel (Right Side of Split Pane)
        String[] columnNames = {"Parameter", "Value"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        resultTable = new JTable(tableModel);
        styleTable(resultTable);
        
        tableScrollPane = new JScrollPane(resultTable);
        tableScrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(ACCENT_BLUE),
            "Profile Details", 0, 0, new Font("SansSerif", Font.BOLD, 14), ACCENT_BLUE
        ));
        tableScrollPane.setBackground(CARD_BG);
        tableScrollPane.getViewport().setBackground(CARD_BG); // Set viewport background

        // 3. Split Pane Integration
        outputSplitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, imagePanel, tableScrollPane);
        outputSplitPane.setDividerLocation(250); // Fixed size for image panel
        outputSplitPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(DARK_BG, 10), "Your Zodiac Profile", 
            0, 0, new Font("Monospaced", Font.BOLD, 16), LIGHT_TEXT // Use LIGHT_TEXT for title
        ));
        outputSplitPane.setBackground(DARK_BG);

        // --- Add Panels to Frame ---
        add(inputPanel, BorderLayout.NORTH);
        add(outputSplitPane, BorderLayout.CENTER);

        // Action Listeners
        zodiacTypeComboBox.addActionListener(_ -> updateInputFields());
        calculateButton.addActionListener(new CalculateListener());

        updateInputFields();
    }
    
    // --- Setup Helper Methods ---

    private JPanel createInputPanel() {
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridBagLayout());
        inputPanel.setBackground(CARD_BG);
        inputPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(ACCENT_BLUE),
            "Enter Your Birth Details", 0, 0, new Font("SansSerif", Font.BOLD, 14), ACCENT_BLUE
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 15, 5, 15);
        gbc.anchor = GridBagConstraints.WEST;

        String[] zodiacTypes = {"Western Zodiac", "Chinese Zodiac", "Egyptian Zodiac", "Celtic Zodiac", "Mayan Zodiac"};
        zodiacTypeComboBox = new JComboBox<>(zodiacTypes);
        
        // FIX 1: Force dark text for the combo box display and list
        zodiacTypeComboBox.setBackground(Color.WHITE); 
        zodiacTypeComboBox.setForeground(DARK_TEXT_CONTRAST);
        // FIX 1: Apply custom renderer for the dropdown list items (safely suppress the unchecked cast warning)
        @SuppressWarnings("unchecked")
        ListCellRenderer<Object> comboRenderer = (ListCellRenderer<Object>) zodiacTypeComboBox.getRenderer();
        zodiacTypeComboBox.setRenderer(new DarkComboBoxRenderer(comboRenderer));

        gbc.gridx = 0; gbc.gridy = 0; inputPanel.add(new JLabel("Zodiac Type:"), gbc);
        gbc.gridx = 1; inputPanel.add(zodiacTypeComboBox, gbc);

        gbc.gridx = 0; gbc.gridy = 1; dayLabel = new JLabel("Day :"); inputPanel.add(dayLabel, gbc);
        gbc.gridx = 1; dayField = new JTextField(10); inputPanel.add(dayField, gbc);
        gbc.gridx = 2; gbc.gridy = 1; monthLabel = new JLabel("Month :"); inputPanel.add(monthLabel, gbc);
        gbc.gridx = 3; monthField = new JTextField(10); inputPanel.add(monthField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2; yearLabel = new JLabel("Year (e.g., 1999):"); inputPanel.add(yearLabel, gbc);
        gbc.gridx = 1; yearField = new JTextField(10); inputPanel.add(yearField, gbc);

        gbc.gridx = 3; gbc.gridy = 2; gbc.anchor = GridBagConstraints.CENTER;
        calculateButton = new JButton("Calculate My Zodiac");
        calculateButton.setBackground(ACCENT_BLUE);
        calculateButton.setForeground(DARK_BG);
        inputPanel.add(calculateButton, gbc);
        
        // Apply dark styling to text fields and labels
        styleInputComponent(dayLabel, dayField);
        styleInputComponent(monthLabel, monthField);
        styleInputComponent(yearLabel, yearField);
        
        return inputPanel;
    }

    private void styleInputComponent(JLabel label, JTextField field) {
        label.setForeground(LIGHT_TEXT); // Use light text for labels against CARD_BG
        field.setBackground(Color.WHITE);
        field.setForeground(DARK_TEXT_CONTRAST);
        field.setCaretColor(DARK_TEXT_CONTRAST);
    }
    
    private void styleTable(JTable table) {
        table.setBackground(CARD_BG);
        table.setForeground(LIGHT_TEXT); // FIX 2: Use light text for table data
        table.setGridColor(DARK_BG);
        table.getTableHeader().setBackground(ACCENT_BLUE);
        table.getTableHeader().setForeground(DARK_BG);
        table.setSelectionBackground(ACCENT_BLUE.darker());
        table.setFillsViewportHeight(true);
        table.setBorder(BorderFactory.createEmptyBorder());
    }

    private void applyCosmologyTheme() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // fallback
        }
        
        // Deeply customize UI Manager Defaults for a dark look
        UIManager.put("Panel.background", DARK_BG);
        UIManager.put("Label.foreground", LIGHT_TEXT); // Default label color
        UIManager.put("Button.background", ACCENT_BLUE);
        UIManager.put("Button.foreground", DARK_BG);
        UIManager.put("TitledBorder.titleColor", ACCENT_BLUE);
        UIManager.put("TitledBorder.border", BorderFactory.createLineBorder(ACCENT_BLUE));
        
        // ComboBox Styling adjustments
        UIManager.put("ComboBox.background", Color.WHITE);
        UIManager.put("ComboBox.foreground", DARK_TEXT_CONTRAST); 
        UIManager.put("ComboBox.selectionBackground", ACCENT_BLUE);
        UIManager.put("ComboBox.selectionForeground", LIGHT_TEXT);
        
        UIManager.put("TextField.background", Color.WHITE);
        UIManager.put("TextField.foreground", DARK_TEXT_CONTRAST);
    }
    
    // --- Custom Renderer Class for JComboBox ---
    /**
     * Forces the dropdown list text to be dark against the default white background.
     */
    class DarkComboBoxRenderer extends DefaultListCellRenderer {
        private final ListCellRenderer<Object> defaultRenderer;

        public DarkComboBoxRenderer(ListCellRenderer<Object> defaultRenderer) {
            this.defaultRenderer = defaultRenderer;
            setOpaque(true);
        }

        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
            // Get the default component for painting
            Component c = defaultRenderer.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

            // Force dark text color
            c.setForeground(DARK_TEXT_CONTRAST);
            
            // Set selection colors for contrast
            if (isSelected) {
                c.setBackground(ACCENT_BLUE);
                c.setForeground(LIGHT_TEXT);
            } else {
                c.setBackground(Color.WHITE);
                c.setForeground(DARK_TEXT_CONTRAST);
            }

            return c;
        }
    }

    // --- Core Logic (Unchanged) ---

    private void updateInputFields() {
        String selected = (String) zodiacTypeComboBox.getSelectedItem();
        if (selected == null) return;

        boolean dayMonthVisible = selected.equals("Western Zodiac") || 
                                  selected.equals("Egyptian Zodiac") || 
                                  selected.equals("Celtic Zodiac") ||
                                  selected.equals("Mayan Zodiac");
        
        boolean yearVisible = selected.equals("Chinese Zodiac");
        
        dayLabel.setVisible(dayMonthVisible);
        dayField.setVisible(dayMonthVisible);
        monthLabel.setVisible(dayMonthVisible);
        monthField.setVisible(dayMonthVisible);
        
        yearLabel.setVisible(yearVisible);
        yearField.setVisible(yearVisible);
        
        updateImageDisplay(selected, "Select a Zodiac");

        revalidate();
        repaint();
    }

    /**
 * Loads an image resource using the ClassLoader, or falls back to file system.
 * This is the robust way to handle images in packaged JAR applications.
 * @param fileName The name of the image file (e.g., "western_logo.png").
 * @return An ImageIcon if found, or null otherwise.
 */
private ImageIcon loadImageResource(String fileName) {
    if (fileName == null || fileName.isEmpty()) {
        return null;
    }
    
    // 1. Attempt to load the resource using the ClassLoader
    // The path starts with a '/' to indicate the root of the classpath (your 'images' folder)
    java.net.URL imageUrl = getClass().getResource("/image/" + fileName);

    if (imageUrl != null) {
        // Resource found in the classpath (likely inside the JAR/compiled files)
        return new ImageIcon(imageUrl);
    } else {
        // 2. Fallback to direct file system access (for IDE testing)
        File imageFile = new File("image/" + fileName);
        if (imageFile.exists()) {
            return new ImageIcon(imageFile.getAbsolutePath());
        }
    }
    // Resource or file not found
    return null;
}

/**
 * Updates the image display label using the robust resource loading method.
 * @param zodiacType The currently selected zodiac type.
 * @param status The text to display under the image (e.g., the Sign Name).
 */
private void updateImageDisplay(String zodiacType, String status) {
    try {
        String fileName = "";
        switch (zodiacType) {
            case "Western Zodiac": fileName = "westrnzodiak.png"; break;
            case "Chinese Zodiac": fileName = "chinesezodiak.png"; break;
            case "Egyptian Zodiac": fileName = "egyptianzodiak.jpg"; break;
            case "Celtic Zodiac": fileName = "celticzodiak.jpg"; break;
            case "Mayan Zodiac": fileName = "mayanzodiak.jpg"; break;
            default: fileName = "";
        }

        // --- Use the robust helper method ---
        ImageIcon icon = loadImageResource(fileName);
        
        if (icon != null) {
            // Scale image to fit the panel (max 200px wide, height adjusted proportionally)
            Image img = icon.getImage().getScaledInstance(200, -1, Image.SCALE_SMOOTH); 
            imageLabel.setIcon(new ImageIcon(img));
            imageLabel.setText(status);
        } else {
            imageLabel.setIcon(null);
            imageLabel.setText("Image not found: " + "image/" + fileName);
        }
    } catch (Exception e) {
        imageLabel.setIcon(null);
        imageLabel.setText("Error loading image.");
        e.printStackTrace();
    }
}

    private class CalculateListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String selectedZodiac = (String) zodiacTypeComboBox.getSelectedItem();
            
            tableModel.setRowCount(0);

            try {
                int day = dayField.isVisible() ? Integer.parseInt(dayField.getText()) : 0;
                int month = monthField.isVisible() ? Integer.parseInt(monthField.getText()) : 0;
                int year = yearField.isVisible() ? Integer.parseInt(yearField.getText()) : 0;

                if (dayField.isVisible() && (day < 1 || day > 31)) {
                    throw new NumberFormatException("Day must be between 1 and 31.");
                }
                if (monthField.isVisible() && (month < 1 || month > 12)) {
                    throw new NumberFormatException("Month must be between 1 and 12.");
                }
                
                Map<String, String> details = dbFetcher.getZodiacDetails(selectedZodiac, day, month, year);
                
                if (details.isEmpty() || details.containsKey("Error")) {
                    String errorMsg = details.getOrDefault("Error", "Check database connection and console.");
                    tableModel.addRow(new Object[]{"Fetch Error", errorMsg});
                    updateImageDisplay(selectedZodiac, "ERROR");
                    JOptionPane.showMessageDialog(ZodiacGui.this, errorMsg, "Data Fetch Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    populateTable(details);
                    updateImageDisplay(selectedZodiac, details.get("Zodiac Sign"));
                }

            } catch (NumberFormatException ex) {
                String errorMsg = "Invalid input. Please enter valid numbers. " + ex.getMessage();
                tableModel.addRow(new Object[]{"Input Error", errorMsg});
                updateImageDisplay(selectedZodiac, "Input Error");
                JOptionPane.showMessageDialog(ZodiacGui.this, errorMsg, "Input Error", JOptionPane.ERROR_MESSAGE);
            } catch (SQLException ex) {
                String errorMsg = "Database connection/query error. See console for SQL details.";
                tableModel.addRow(new Object[]{"DB Error", ex.getMessage()});
                ex.printStackTrace();
                updateImageDisplay(selectedZodiac, "DB ERROR");
                JOptionPane.showMessageDialog(ZodiacGui.this, errorMsg, "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void populateTable(Map<String, String> details) {
        tableModel.setRowCount(0);
        String sign = details.remove("Zodiac Sign");
        if (sign != null) {
            tableModel.addRow(new Object[]{"Zodiac Sign", sign});
        }

        for (Map.Entry<String, String> entry : details.entrySet()) {
            tableModel.addRow(new Object[]{entry.getKey(), entry.getValue()});
        }
        
        // FIX 3: Set preferred width for column 0 (Parameter) and ensure column 1 (Value) is wider
        TableColumnModel tcm = resultTable.getColumnModel();
        tcm.getColumn(0).setPreferredWidth(120); // Slightly reduced width for Parameter column
        tcm.getColumn(1).setPreferredWidth(500); // Increased width for Value column

        // Apply MultiLineCellRenderer to ensure text wrapping and dynamic height
        tcm.getColumn(1).setCellRenderer(new MultiLineCellRenderer(resultTable));
    }

    // Custom cell renderer to wrap text in the value column
    class MultiLineCellRenderer extends JTextArea implements javax.swing.table.TableCellRenderer {
        private final int defaultRowHeight;

        public MultiLineCellRenderer(JTable table) {
            this.defaultRowHeight = table.getRowHeight();
            setLineWrap(true);
            setWrapStyleWord(true);
            setOpaque(true);
            setFont(new Font("SansSerif", Font.PLAIN, 13));
            setBorder(BorderFactory.createEmptyBorder(2, 5, 2, 5)); // Add padding
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            
            setText(value != null ? value.toString() : "");
            
            // Match table styling
            if (isSelected) {
                setBackground(table.getSelectionBackground());
                setForeground(table.getSelectionForeground());
            } else {
                setBackground(table.getBackground());
                setForeground(table.getForeground());
            }
            
            // Dynamic row height calculation
            int preferredHeight = getPreferredSize().height;
            
            // Check how many default rows are required to display the content
            int requiredRows = (int) Math.ceil((double) preferredHeight / defaultRowHeight);
            int newHeight = Math.max(defaultRowHeight, requiredRows * defaultRowHeight);

            // Only update the row height if it's different from the current height
            if (table.getRowHeight(row) != newHeight) {
                final int setHeight = newHeight;
                // Must ensure this is run on the Swing dispatch thread
                SwingUtilities.invokeLater(() -> {
                    if (table.getRowHeight(row) != setHeight) {
                        table.setRowHeight(row, setHeight);
                    }
                });
            } else if (table.getRowHeight(row) != defaultRowHeight && requiredRows <= 1) {
                // Shrink row back if content no longer requires extra space
                 SwingUtilities.invokeLater(() -> {
                    if (table.getRowHeight(row) != defaultRowHeight) {
                         table.setRowHeight(row, defaultRowHeight);
                    }
                });
            }
            
            return this;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ZodiacGui().setVisible(true));
    }
}

