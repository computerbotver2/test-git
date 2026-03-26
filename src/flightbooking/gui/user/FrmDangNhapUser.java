package flightbooking.gui.user;

import flightbooking.bus.KhachHangBUS;
import flightbooking.util.SessionContext;
import flightbooking.dto.KhachHangDTO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class FrmDangNhapUser extends JFrame {

    private final JTextField txtUsername = new JTextField();
    private final JPasswordField txtPassword = new JPasswordField();
    private final KhachHangBUS khachHangBus = new KhachHangBUS();

    public FrmDangNhapUser() {
        setTitle("FlightBooking - Đăng Nhập");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout(0, 0));
        
        // Left: Background Image
        JPanel pnlLeft = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                try {
                    ImageIcon img = new ImageIcon(getClass().getResource("/resources/images/bien.jpg"));
                    g.drawImage(img.getImage(), 0, 0, getWidth(), getHeight(), null);
                } catch (Exception e) {
                    g.setColor(new Color(52, 152, 219));
                    g.fillRect(0, 0, getWidth(), getHeight());
                    g.setColor(Color.WHITE);
                    g.setFont(new Font("Segoe UI", Font.BOLD, 24));
                    g.drawString("FlightBooking", 50, 80);
                }
            }
        };
        pnlLeft.setPreferredSize(new Dimension(500, 0));

        // Right: Form Panel
        JPanel pnlRight = new JPanel(new GridBagLayout());
        pnlRight.setBackground(Color.WHITE);

        JPanel formContainer = new JPanel();
        formContainer.setLayout(new BoxLayout(formContainer, BoxLayout.Y_AXIS));
        formContainer.setBackground(Color.WHITE);
        formContainer.setBorder(new EmptyBorder(50, 50, 50, 50));

        // Title
        JLabel lblTitle = new JLabel("ĐĂNG NHẬP");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblTitle.setForeground(new Color(229, 25, 55));
        lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Subtitle
        JLabel lblSubtitle = new JLabel("Chào mừng bạn quay lại");
        lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitle.setForeground(new Color(100, 100, 100));
        lblSubtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        formContainer.add(lblTitle);
        formContainer.add(Box.createVerticalStrut(8));
        formContainer.add(lblSubtitle);
        formContainer.add(Box.createVerticalStrut(40));

        // Username Label & Input
        JLabel lblUser = new JLabel("Tên Đăng Nhập");
        lblUser.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblUser.setForeground(new Color(50, 50, 50));
        lblUser.setAlignmentX(Component.LEFT_ALIGNMENT);
        formContainer.add(lblUser);
        formContainer.add(Box.createVerticalStrut(8));

        txtUsername.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        txtUsername.setPreferredSize(new Dimension(300, 45));
        txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtUsername.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            new EmptyBorder(10, 12, 10, 12)
        ));
        txtUsername.setAlignmentX(Component.LEFT_ALIGNMENT);
        formContainer.add(txtUsername);
        formContainer.add(Box.createVerticalStrut(20));

        // Password Label & Input
        JLabel lblPass = new JLabel("Mật Khẩu");
        lblPass.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblPass.setForeground(new Color(50, 50, 50));
        lblPass.setAlignmentX(Component.LEFT_ALIGNMENT);
        formContainer.add(lblPass);
        formContainer.add(Box.createVerticalStrut(8));

        txtPassword.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        txtPassword.setPreferredSize(new Dimension(300, 45));
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            new EmptyBorder(10, 12, 10, 12)
        ));
        txtPassword.setAlignmentX(Component.LEFT_ALIGNMENT);
        formContainer.add(txtPassword);
        formContainer.add(Box.createVerticalStrut(35));

        // Login Button
        JButton btnLogin = new JButton("ĐĂNG NHẬP");
        btnLogin.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        btnLogin.setPreferredSize(new Dimension(300, 48));
        btnLogin.setBackground(new Color(229, 25, 55));
        btnLogin.setForeground(Color.BLACK);
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLogin.setFocusPainted(false);
        btnLogin.setBorder(new EmptyBorder(0, 0, 0, 0));
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnLogin.addActionListener(e -> handleLogin());
        formContainer.add(btnLogin);
        formContainer.add(Box.createVerticalStrut(12));

        // Register Button
        JButton btnRegister = new JButton("ĐĂNG KÝ TÀI KHOẢN MỚI");
        btnRegister.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        btnRegister.setPreferredSize(new Dimension(300, 48));
        btnRegister.setBackground(Color.WHITE);
        btnRegister.setForeground(new Color(229, 25, 55));
        btnRegister.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRegister.setFocusPainted(false);
        btnRegister.setBorder(BorderFactory.createLineBorder(new Color(229, 25, 55), 2));
        btnRegister.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRegister.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnRegister.addActionListener(e -> {
            new FrmDangKy().setVisible(true);
            this.dispose();
        });
        formContainer.add(btnRegister);

        pnlRight.add(formContainer);
        root.add(pnlLeft, BorderLayout.WEST);
        root.add(pnlRight, BorderLayout.CENTER);

        setContentPane(root);
    }

    private void handleLogin() {
        String u = txtUsername.getText().trim();
        String p = new String(txtPassword.getPassword());

        if (khachHangBus.dangNhap(this, u, p)) {
            KhachHangDTO user = khachHangBus.getByUsername(u);
            if (user != null) {
                SessionContext.setCurrentUser(user);
            }
            this.dispose();
            new FrmNguoiDung(user).setVisible(true);
        }
    }
}