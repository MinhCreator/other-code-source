import javax.swing.*;
import java.awt.*;

public class login extends JFrame {
    private JTextField txtUser;
    private JPasswordField txtPass;

    public login() {
        setTitle("Quản Lý");
        setSize(600, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        add(createLeftPanel(), BorderLayout.WEST);
        add(createRightPanel(), BorderLayout.CENTER);

        setVisible(true);
    }

    // LEFT PANEL
    private JPanel createLeftPanel() {
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(0, 153, 153));
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setPreferredSize(new Dimension(250, 0));
        JLabel logo = new JLabel("LOGO", SwingConstants.CENTER);
        logo.setFont(new Font("Arial", Font.BOLD, 30));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel appName = new JLabel("Quản Lý");
        appName.setForeground(Color.WHITE);
        appName.setAlignmentX(Component.CENTER_ALIGNMENT);

        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(logo);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        leftPanel.add(appName);
        leftPanel.add(Box.createVerticalGlue());

        return leftPanel;
    }

    // RIGHT PANEL
    private JPanel createRightPanel() {
        JPanel rightPanel = new JPanel(new BorderLayout(10, 10));
        rightPanel.setBackground(new Color(0, 0, 0));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
//        rightPanel.add(createFormPanelGridLayout(), BorderLayout.CENTER); <- Muốn dùng cách 1 thì mở dòng này ra nhé
        rightPanel.add(createFormPanelGridBag(), BorderLayout.CENTER); 
        rightPanel.add(createButtonPanel(), BorderLayout.SOUTH);
        return rightPanel;
    }

    // Cach 1: GridLayout (Dùng cách này thì đơn gian nhưng k tự custom kích thước được
    // private JPanel createFormPanelGridLayout() {
    //     JPanel formPanel = new JPanel(new GridLayout(2, 2, 5, 5));


    //     formPanel.add(new JLabel("Tài Khoản:"));
    //     txtUser = new JTextField();
    //     formPanel.add(txtUser);

    //     formPanel.add(new JLabel("Mật Khẩu:"));
    //     txtPass = new JPasswordField();
    //     formPanel.add(txtPass);

    //     return formPanel;
    // }

    // Cach 2: GridBagLayout (ưu tiên cách này hơn)
    private JPanel createFormPanelGridBag() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0: label "Tài Khoản"
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0; 
        gbc.anchor = GridBagConstraints.EAST;
        JLabel lblUser = new JLabel("Tài Khoản:");
        formPanel.add(lblUser, gbc);

        // Row 0: field
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0; // field giãn hết không gian còn lại
        txtUser = new JTextField();
        txtUser.setPreferredSize(new Dimension(200, 30));
        formPanel.add(txtUser, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        JLabel lblPass = new JLabel("Mật Khẩu:");
        lblPass.setHorizontalAlignment(SwingConstants.RIGHT);
        formPanel.add(lblPass, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        txtPass = new JPasswordField();
        txtPass.setPreferredSize(new Dimension(200, 30));
        formPanel.add(txtPass, gbc);

        return formPanel;
    }
    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnLogin = new JButton("Đăng Nhập");
        JButton btnRegister = new JButton("Đăng Ký");

        Dimension btnSize = new Dimension(110, 30);
        btnLogin.setPreferredSize(btnSize);
        btnRegister.setPreferredSize(btnSize);

        buttonPanel.add(btnLogin);
        buttonPanel.add(btnRegister);

        btnLogin.addActionListener(e -> {
            String user = txtUser.getText().trim();
            String pass = new String(txtPass.getPassword()).trim();
            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin", "Lỗi", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Đăng nhập thành công (giả lập): " + user);
            }
        });

        return buttonPanel;
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(login::new);
    }
}