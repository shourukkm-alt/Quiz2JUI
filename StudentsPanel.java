import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class StudentsPanel extends JFrame {

    private static final Color BG_COLOR = new Color(0xF2, 0xF2, 0xF2);
    private static final Color HEADER_BG = new Color(0xE8, 0xEA, 0xED);
    private static final Color GRID_COLOR = new Color(0xC8, 0xCC, 0xD0);
    private static final Color ROW_ALT = new Color(0xF9, 0xFA, 0xFB);
    private static final Color SELECTION_BG = new Color(0xD6, 0xE6, 0xFF);
    private static final Color TEXT_DARK = new Color(0x1A, 0x1A, 0x1A);

    private static final Color ADD_BLUE = new Color(0x1F, 0x5B, 0xB8);
    private static final Color EDIT_GREEN = new Color(0x19, 0xA8, 0x3B);
    private static final Color DELETE_RED = new Color(0xD6, 0x1B, 0x1B);

    private final JTable studentTable;
    private final DefaultTableModel model;

    public StudentsPanel() {
        this("Abdallah");
    }

    public StudentsPanel(String loggedInUser) {
        setTitle("Student Management System");
        setSize(860, 620);
        setMinimumSize(new Dimension(700, 460));

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_COLOR);

        // Top Header Bar
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(BG_COLOR);
        topBar.setBorder(new EmptyBorder(14, 14, 12, 14));

        JLabel welcomeLabel = new JLabel("Welcome, " + loggedInUser);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        welcomeLabel.setForeground(TEXT_DARK);

        JLabel systemLabel = new JLabel("Student CRUD System");
        systemLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        systemLabel.setForeground(TEXT_DARK);

        topBar.add(welcomeLabel, BorderLayout.WEST);
        topBar.add(systemLabel, BorderLayout.EAST);
        mainPanel.add(topBar, BorderLayout.NORTH);

        // Table Setup
        String[] columnNames = {"ID", "Name", "Age", "Email", "Phone"};
        model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        studentTable = new JTable(model);
        configureTable();

        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"2", "Ahmed", "22", "ahmed@gmail.com", "12345678"});
        model.addRow(new Object[]{"3", "Mona", "21", "mona@gmail.com", "11223344"});

        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(GRID_COLOR, 1));
        scrollPane.getViewport().setBackground(BG_COLOR);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Bottom Action Buttons
        JButton addNewButton = createCrudButton("Add new", ADD_BLUE);
        JButton editButton = createCrudButton("Edit", EDIT_GREEN);
        JButton deleteButton = createCrudButton("Delete", DELETE_RED);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 14, 0));
        buttonPanel.setBackground(BG_COLOR);
        buttonPanel.setBorder(new EmptyBorder(10, 8, 10, 8));
        buttonPanel.add(addNewButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        setContentPane(mainPanel);

        // Add New Action
        addNewButton.addActionListener(e -> showStudentDialog(null));

        // Edit Action
        editButton.addActionListener(e -> {
            int selectedRow = studentTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a student");
                return;
            }
            showStudentDialog(selectedRow);
        });

        // Delete Action
        deleteButton.addActionListener(e -> {
            int selectedRow = studentTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a student");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this student?",
                "Delete Student",
                JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                model.removeRow(selectedRow);
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void configureTable() {
        studentTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        studentTable.setRowHeight(26);
        studentTable.setGridColor(GRID_COLOR);
        studentTable.setShowGrid(true);
        studentTable.setSelectionBackground(SELECTION_BG);
        studentTable.setSelectionForeground(TEXT_DARK);
        studentTable.setFillsViewportHeight(true);
        studentTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JTableHeader header = studentTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        header.setBackground(HEADER_BG);
        header.setForeground(TEXT_DARK);
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(header.getWidth(), 32));

        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column
            ) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : ROW_ALT);
                    c.setForeground(TEXT_DARK);
                }
                setBorder(new EmptyBorder(0, 6, 0, 6));
                return c;
            }
        };

        for (int i = 0; i < studentTable.getColumnCount(); i++) {
            studentTable.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }

        studentTable.getColumnModel().getColumn(0).setPreferredWidth(70);
        studentTable.getColumnModel().getColumn(1).setPreferredWidth(180);
        studentTable.getColumnModel().getColumn(2).setPreferredWidth(80);
        studentTable.getColumnModel().getColumn(3).setPreferredWidth(260);
        studentTable.getColumnModel().getColumn(4).setPreferredWidth(170);
    }

    private JButton createCrudButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setContentAreaFilled(true);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(0, 44));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void showStudentDialog(Integer rowIndex) {
        boolean isEdit = rowIndex != null;

        JTextField id = new JTextField(isEdit ? model.getValueAt(rowIndex, 0).toString() : "");
        JTextField name = new JTextField(isEdit ? model.getValueAt(rowIndex, 1).toString() : "");
        JTextField age = new JTextField(isEdit ? model.getValueAt(rowIndex, 2).toString() : "");
        JTextField email = new JTextField(isEdit ? model.getValueAt(rowIndex, 3).toString() : "");
        JTextField phone = new JTextField(isEdit ? model.getValueAt(rowIndex, 4).toString() : "");

        Object[] fields = {
            "ID:", id,
            "Name:", name,
            "Age:", age,
            "Email:", email,
            "Phone:", phone
        };

        int result = JOptionPane.showConfirmDialog(
            this,
            fields,
            isEdit ? "Edit Student" : "Add Student",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {
            if (id.getText().trim().isEmpty() || name.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "ID and Name are required");
                return;
            }

            Object[] rowData = {
                id.getText().trim(),
                name.getText().trim(),
                age.getText().trim(),
                email.getText().trim(),
                phone.getText().trim()
            };

            if (isEdit) {
                for (int col = 0; col < rowData.length; col++) {
                    model.setValueAt(rowData[col], rowIndex, col);
                }
            } else {
                model.addRow(rowData);
            }
        }
    }
}