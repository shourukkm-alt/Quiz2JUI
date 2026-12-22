import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class LoginPanel extends JFrame {

    private static final Color BG_COLOR = new Color(0xF2, 0xF2, 0xF2);
    private static final Color TITLE_BLUE = new Color(0x1E, 0x5E, 0xC6);
    private static final Color LOGIN_BLUE = new Color(0x23, 0x5A, 0xB8);
    private static final Color EXIT_GRAY = new Color(0x6E, 0x74, 0x82);
    private static final Color FIELD_BORDER = new Color(0x9A, 0xA0, 0xA6);
    private static final Color TEXT_DARK = new Color(0x1F, 0x1F, 0x1F);

    private final JTextField username;
    private final JPasswordField password;
    private final JButton loginButton;
    private final JButton exitButton;

    public LoginPanel() {
        setTitle("Student Registration");
        setSize(480, 370);
        setMinimumSize(new Dimension(420, 340));

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_COLOR);
        mainPanel.setBorder(new EmptyBorder(24, 24, 24, 24));

        JLabel title = new JLabel("Student Registration", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(TITLE_BLUE);
        title.setBorder(new EmptyBorder(4, 0, 20, 0));
        mainPanel.add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(BG_COLOR);

        JLabel userLabel = createFieldLabel("Username");
        username = createStyledTextField();

        JLabel passLabel = createFieldLabel("Password");
        password = createStyledPasswordField();

        loginButton = createActionButton("Login", LOGIN_BLUE);
        exitButton = createActionButton("Exit", EXIT_GRAY);

        formPanel.add(userLabel);
        formPanel.add(Box.createVerticalStrut(6));
        formPanel.add(username);
        formPanel.add(Box.createVerticalStrut(16));

        formPanel.add(passLabel);
        formPanel.add(Box.createVerticalStrut(6));
        formPanel.add(password);
        formPanel.add(Box.createVerticalStrut(22));

        formPanel.add(loginButton);
        formPanel.add(Box.createVerticalStrut(12));
        formPanel.add(exitButton);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        setContentPane(mainPanel);

        loginButton.addActionListener(e -> {
            String usernameInput = username.getText().trim();
            String passwordInput = new String(password.getPassword());

            if (usernameInput.equals("admin") && passwordInput.equals("admin")) {
                dispose();
                new StudentsPanel("Abdallah");
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        exitButton.addActionListener(e -> System.exit(0));
        getRootPane().setDefaultButton(loginButton);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        label.setForeground(TEXT_DARK);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        field.setBackground(Color.WHITE);
        field.setForeground(TEXT_DARK);
        field.setCaretColor(TEXT_DARK);
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        field.setPreferredSize(new Dimension(400, 38));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setBorder(new CompoundBorder(
            new LineBorder(FIELD_BORDER, 1),
            new EmptyBorder(6, 10, 6, 10)
        ));
        return field;
    }

    private JPasswordField createStyledPasswordField() {
        JPasswordField field = new JPasswordField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        field.setBackground(Color.WHITE);
        field.setForeground(TEXT_DARK);
        field.setCaretColor(TEXT_DARK);
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        field.setPreferredSize(new Dimension(400, 38));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setBorder(new CompoundBorder(
            new LineBorder(FIELD_BORDER, 1),
            new EmptyBorder(6, 10, 6, 10)
        ));
        return field;
    }

    private JButton createActionButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 18));
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setContentAreaFilled(true);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        button.setPreferredSize(new Dimension(400, 46));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginPanel::new);
    }
}