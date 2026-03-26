package flightbooking.gui.user.pnl;

import flightbooking.dto.KhachHangDTO;
import flightbooking.gui.user.FrmMyTickets;
import flightbooking.gui.user.FrmDangNhapUser;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class PnlUserInfo extends JPanel {

    public PnlUserInfo(KhachHangDTO user) {

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setPreferredSize(new Dimension(260, 0));
        setBorder(new EmptyBorder(25, 20, 25, 20));
        setBackground(new Color(240, 245, 250));

        // Avatar
        JLabel lblAvatar = new JLabel("👤");
        lblAvatar.setFont(new Font("Arial", Font.PLAIN, 56));
        lblAvatar.setAlignmentX(Component.CENTER_ALIGNMENT);

        add(lblAvatar);
        add(Box.createVerticalStrut(18));

        // User Name
        JLabel lblName = new JLabel("<html><b>Tên:</b></html>");
        lblName.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblName.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblName.setForeground(new Color(50, 50, 50));
        add(lblName);

        JLabel nameValue = new JLabel(safe(user.getHoTen()));
        nameValue.setAlignmentX(Component.LEFT_ALIGNMENT);
        nameValue.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        nameValue.setForeground(new Color(100, 100, 100));
        add(nameValue);

        add(Box.createVerticalStrut(12));

        // Username
        JLabel lblUsername = new JLabel("<html><b>Tài Khoản:</b></html>");
        lblUsername.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblUsername.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblUsername.setForeground(new Color(50, 50, 50));
        add(lblUsername);

        JLabel usernameValue = new JLabel(safe(user.getTenDangNhap()));
        usernameValue.setAlignmentX(Component.LEFT_ALIGNMENT);
        usernameValue.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        usernameValue.setForeground(new Color(100, 100, 100));
        add(usernameValue);

        add(Box.createVerticalStrut(12));

        // Points
        JLabel lblPoints = new JLabel("<html><b>Điểm Tích Lũy:</b></html>");
        lblPoints.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblPoints.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblPoints.setForeground(new Color(50, 50, 50));
        add(lblPoints);

        JLabel pointsValue = new JLabel(user.getDiemTichLuy() + " 🏅");
        pointsValue.setAlignmentX(Component.LEFT_ALIGNMENT);
        pointsValue.setFont(new Font("Segoe UI", Font.BOLD, 13));
        pointsValue.setForeground(new Color(229, 25, 55));
        add(pointsValue);

        add(Box.createVerticalStrut(25));

        // My Tickets Button
        JButton btnMyTickets = new JButton("🎫 VÉ CỦA TÔI");
        btnMyTickets.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnMyTickets.setMaximumSize(new Dimension(220, 44));
        btnMyTickets.setBackground(new Color(66, 185, 245));
        btnMyTickets.setForeground(Color.WHITE);
        btnMyTickets.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnMyTickets.setFocusPainted(false);
        btnMyTickets.setBorder(new EmptyBorder(8, 0, 8, 0));
        btnMyTickets.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnMyTickets.addActionListener(e -> {
            new FrmMyTickets(user.getTaiKhoanKhachHangId()).setVisible(true);
        });

        add(btnMyTickets);
        add(Box.createVerticalStrut(12));

        // Logout Button
        JButton btnLogout = new JButton("🚪 ĐĂNG XUẤT");
        btnLogout.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogout.setMaximumSize(new Dimension(220, 44));
        btnLogout.setBackground(new Color(229, 25, 55));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnLogout.setFocusPainted(false);
        btnLogout.setBorder(new EmptyBorder(8, 0, 8, 0));
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Bạn chắc chắn muốn đăng xuất?", "Xác Nhận", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                SwingUtilities.getWindowAncestor(this).dispose();
                new FrmDangNhapUser().setVisible(true);
            }
        });

        add(btnLogout);
        add(Box.createVerticalGlue());
    }

    private String safe(String s) {
        return (s == null || s.isEmpty()) ? "N/A" : s;
    }
}