package hallsymphony.ui;

import hallsymphony.data.UserFileManager;
import hallsymphony.model.User;
import hallsymphony.util.UIHelper;

import javax.swing.*;
import java.awt.*;

/**
 * LoginPanel - the login screen shown at startup.
 */
public class LoginPanel extends JPanel {

    private final MainFrame mainFrame;
    private JTextField     usernameField;
    private JPasswordField passwordField;
    private final UserFileManager  userFM = new UserFileManager();

    public LoginPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setBackground(UIHelper.LIGHT_BG);
        setLayout(new BorderLayout());
        buildUI();
    }

    private void buildUI() {
        // ── Left branding panel ───────────────────────────────────────────
        JPanel brandPanel = new JPanel(new GridBagLayout());
        brandPanel.setBackground(UIHelper.DARK_BLUE);
        brandPanel.setPreferredSize(new Dimension(280, 0));

        JPanel brandContent = new JPanel();
        brandContent.setLayout(new BoxLayout(brandContent, BoxLayout.Y_AXIS));
        brandContent.setOpaque(false);

        JLabel icon = new JLabel("🏛");
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 60));
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel name = new JLabel("HALL SYMPHONY");
        name.setFont(new Font("Arial", Font.BOLD, 20));
        name.setForeground(Color.WHITE);
        name.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sub = new JLabel("Booking System");
        sub.setFont(new Font("Arial", Font.PLAIN, 14));
        sub.setForeground(new Color(180, 210, 255));
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        brandContent.add(Box.createVerticalStrut(20));
        brandContent.add(icon);
        brandContent.add(Box.createVerticalStrut(12));
        brandContent.add(name);
        brandContent.add(sub);
        brandPanel.add(brandContent);

        // ── Right login form ──────────────────────────────────────────────
        JPanel formWrapper = new JPanel(new GridBagLayout());
        formWrapper.setBackground(UIHelper.LIGHT_BG);

        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setOpaque(false);

        JLabel title = UIHelper.titleLabel("Sign In");
        title.setAlignmentX(LEFT_ALIGNMENT);

        JLabel hint = new JLabel("admin/admin123 | manager/manager123 | scheduler1/sched123 | john_doe/john123");
        hint.setFont(new Font("Arial", Font.ITALIC, 11));
        hint.setForeground(Color.GRAY);
        hint.setAlignmentX(LEFT_ALIGNMENT);

        usernameField = UIHelper.makeField(22);
        usernameField.setMaximumSize(new Dimension(320, 36));
        usernameField.setAlignmentX(LEFT_ALIGNMENT);

        passwordField = UIHelper.makePasswordField(22);
        passwordField.setMaximumSize(new Dimension(320, 36));
        passwordField.setAlignmentX(LEFT_ALIGNMENT);

        JButton loginBtn = UIHelper.primaryBtn("Login");
        loginBtn.setAlignmentX(LEFT_ALIGNMENT);
        loginBtn.setMaximumSize(new Dimension(320, 38));

        JPanel regRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        regRow.setOpaque(false);
        regRow.setAlignmentX(LEFT_ALIGNMENT);
        JLabel regLabel = new JLabel("New customer? ");
        regLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        JButton regLink = new JButton("Register here");
        regLink.setFont(new Font("Arial", Font.BOLD, 12));
        regLink.setBorderPainted(false);
        regLink.setContentAreaFilled(false);
        regLink.setForeground(UIHelper.MID_BLUE);
        regLink.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        regRow.add(regLabel);
        regRow.add(regLink);

        form.add(title);
        form.add(Box.createVerticalStrut(6));
        form.add(hint);
        form.add(Box.createVerticalStrut(24));
        form.add(UIHelper.boldLabel("Username"));
        form.add(Box.createVerticalStrut(4));
        form.add(usernameField);
        form.add(Box.createVerticalStrut(12));
        form.add(UIHelper.boldLabel("Password"));
        form.add(Box.createVerticalStrut(4));
        form.add(passwordField);
        form.add(Box.createVerticalStrut(20));
        form.add(loginBtn);
        form.add(Box.createVerticalStrut(14));
        form.add(regRow);

        formWrapper.add(form);

        add(brandPanel, BorderLayout.WEST);
        add(formWrapper, BorderLayout.CENTER);

        // ── Actions ───────────────────────────────────────────────────────
        loginBtn.addActionListener(e -> doLogin());
        passwordField.addActionListener(e -> doLogin());
        regLink.addActionListener(e -> mainFrame.showCard(MainFrame.REGISTER_CARD));
    }

    private void doLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            UIHelper.showError(this, "Please enter both username and password.");
            return;
        }

        User user = userFM.login(username, password);

        if (user == null) {
            UIHelper.showError(this, "Invalid username or password, or account is disabled.");
        } else {
            mainFrame.openDashboard(user);
        }
    }
}
