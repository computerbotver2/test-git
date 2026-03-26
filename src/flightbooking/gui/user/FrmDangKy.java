package flightbooking.gui.user;

import flightbooking.bus.KhachHangBUS;
import flightbooking.gui.user.theme.UserTheme;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class FrmDangKy extends JFrame {
    private final JTextField txtHoTen = new JTextField();
    private final JTextField txtSDT = new JTextField();
    private final JTextField txtUser = new JTextField();
    private final JPasswordField txtPass = new JPasswordField();
    private final JPasswordField txtConfirm = new JPasswordField();

    private final KhachHangBUS khachHangBus = new KhachHangBUS();

    public FrmDangKy() {
        setTitle("Đăng Ký Tài Khoản - FlightBooking");
        setSize(1000, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout(0, 0));
        
        // Left: Background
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
                }
            }
        };
        pnlLeft.setPreferredSize(new Dimension(450, 0));

        // Right: Form
        JPanel pnlRight = new JPanel(new GridBagLayout());
        pnlRight.setBackground(Color.WHITE);

        JPanel formContainer = new JPanel();
        formContainer.setLayout(new BoxLayout(formContainer, BoxLayout.Y_AXIS));
        formContainer.setBackground(Color.WHITE);
        formContainer.setBorder(new EmptyBorder(40, 45, 40, 45));

        // Title
        JLabel lblTitle = new JLabel("ĐĂNG KÝ");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 30));
        lblTitle.setForeground(new Color(229, 25, 55));
        lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblSubtitle = new JLabel("Tạo tài khoản mới để bắt đầu");
        lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSubtitle.setForeground(new Color(100, 100, 100));
        lblSubtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        formContainer.add(lblTitle);
        formContainer.add(Box.createVerticalStrut(5));
        formContainer.add(lblSubtitle);
        formContainer.add(Box.createVerticalStrut(30));

        // Form Fields
        addFormField(formContainer, "Họ và Tên", txtHoTen);
        addFormField(formContainer, "Số Điện Thoại", txtSDT);
        addFormField(formContainer, "Tên Đăng Nhập", txtUser);
        addFormField(formContainer, "Mật Khẩu", txtPass);
        addFormField(formContainer, "Nhập Lại Mật Khẩu", txtConfirm);

        formContainer.add(Box.createVerticalStrut(25));

        // Register Button
        JButton btnReg = new JButton("TẠO TÀI KHOẢN");
        btnReg.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        btnReg.setBackground(new Color(229, 25, 55));
        btnReg.setForeground(Color.BLACK);
        btnReg.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnReg.setFocusPainted(false);
        btnReg.setBorder(new EmptyBorder(0, 0, 0, 0));
        btnReg.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnReg.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnReg.addActionListener(e -> handleRegister());
        formContainer.add(btnReg);
        formContainer.add(Box.createVerticalStrut(12));

        // Back Button
        JButton btnBack = new JButton("← QUAY LẠI ĐĂNG NHẬP");
        btnBack.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        btnBack.setBackground(Color.WHITE);
        btnBack.setForeground(new Color(229, 25, 55));
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnBack.setFocusPainted(false);
        btnBack.setBorder(BorderFactory.createLineBorder(new Color(229, 25, 55), 2));
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBack.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnBack.addActionListener(e -> {
            new FrmDangNhapUser().setVisible(true);
            this.dispose();
        });
        formContainer.add(btnBack);

        pnlRight.add(formContainer);
        root.add(pnlLeft, BorderLayout.WEST);
        root.add(pnlRight, BorderLayout.CENTER);

        setContentPane(root);
    }

    private void addFormField(JPanel panel, String label, JComponent input) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lbl.setForeground(new Color(50, 50, 50));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(lbl);
        panel.add(Box.createVerticalStrut(6));

        if (input instanceof JTextField) {
            ((JTextField) input).setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
            ((JTextField) input).setPreferredSize(new Dimension(300, 42));
        } else if (input instanceof JPasswordField) {
            ((JPasswordField) input).setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
            ((JPasswordField) input).setPreferredSize(new Dimension(300, 42));
        }

        input.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        ((JComponent) input).setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            new EmptyBorder(10, 12, 10, 12)
        ));
        ((JComponent) input).setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(input);
        panel.add(Box.createVerticalStrut(15));
    }

    private void handleRegister() {
        String hoTen = txtHoTen.getText().trim();
        String sdt = txtSDT.getText().trim();
        String u = txtUser.getText().trim();
        String p = new String(txtPass.getPassword());
        String cp = new String(txtConfirm.getPassword());

        if (khachHangBus.dangKy(this, hoTen, sdt, u, p, cp)) {
            this.dispose();
            new FrmDangNhapUser().setVisible(true);
        }
    }
}