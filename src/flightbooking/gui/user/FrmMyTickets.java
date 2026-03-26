package flightbooking.gui.user;

import flightbooking.bus.ThongTinVeBUS;
import flightbooking.dto.ThongTinVeDTO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;
import java.time.format.DateTimeFormatter;

public class FrmMyTickets extends JFrame {

    private DefaultTableModel model = new DefaultTableModel(
            new Object[]{"Tuyến", "Ngày Bay", "Ghế", "Hạng"}, 0
    );

    private JTable table = new JTable(model);
    private List<ThongTinVeDTO> data;

    public FrmMyTickets(int khachHangId) {
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) {
                    showDetail();
                }
            }
        });
        table.setDefaultEditor(Object.class, null);
        table.setRowHeight(38);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(240, 240, 240));
        table.getTableHeader().setForeground(new Color(50, 50, 50));

        setTitle("Vé Của Tôi - FlightBooking");
        setSize(850, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(new Color(245, 245, 245));

        // Header
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBorder(new EmptyBorder(20, 30, 20, 30));
        header.setBackground(new Color(229, 25, 55));

        JLabel title = new JLabel("🎫 Vé Của Tôi");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Quản lý và xem chi tiết các vé của bạn");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(255, 255, 255, 200));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        header.add(title);
        header.add(Box.createVerticalStrut(5));
        header.add(subtitle);

        // Table
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(new EmptyBorder(20, 30, 0, 30));
        tablePanel.setBackground(new Color(245, 245, 245));

        JScrollPane scrollTable = new JScrollPane(table);
        scrollTable.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));

        tablePanel.add(scrollTable);

        // Actions
        JPanel actions = buildActions();

        root.add(header, BorderLayout.NORTH);
        root.add(tablePanel, BorderLayout.CENTER);
        root.add(actions, BorderLayout.SOUTH);

        setContentPane(root);
        loadData(khachHangId);
    }

    private void loadData(int khachHangId) {
        ThongTinVeBUS bus = new ThongTinVeBUS();
        data = bus.getSimpleByKhachHang(khachHangId);

        model.setRowCount(0);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        for (ThongTinVeDTO t : data) {
            model.addRow(new Object[]{
                    t.getSanBayDi() + " → " + t.getSanBayDen(),
                    t.getGioKhoiHanh().format(fmt),
                    t.getTenGhe(),
                    t.getHangGhe()
            });
        }
    }

    private JPanel buildActions() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 18));
        p.setBackground(new Color(245, 245, 245));
        p.setBorder(new EmptyBorder(20, 30, 20, 30));

        JButton btnDetail = new JButton("XEM CHI TIẾT");
        btnDetail.setPreferredSize(new Dimension(140, 42));
        btnDetail.setBackground(new Color(229, 25, 55));
        btnDetail.setForeground(Color.WHITE);
        btnDetail.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnDetail.setFocusPainted(false);
        btnDetail.setBorder(new EmptyBorder(0, 0, 0, 0));
        btnDetail.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnDetail.addActionListener(e -> showDetail());

        JButton btnClose = new JButton("ĐÓNG");
        btnClose.setPreferredSize(new Dimension(140, 42));
        btnClose.setBackground(Color.WHITE);
        btnClose.setForeground(new Color(229, 25, 55));
        btnClose.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnClose.setFocusPainted(false);
        btnClose.setBorder(BorderFactory.createLineBorder(new Color(229, 25, 55), 2));
        btnClose.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnClose.addActionListener(e -> this.dispose());

        p.add(btnDetail);
        p.add(btnClose);

        return p;
    }

    private String formatTien(BigDecimal v) {
        if (v == null) return "0 VND";
        return String.format("%,d VND", v.longValue());
    }

    private void showDetail() {
        int row = table.getSelectedRow();

        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một vé để xem chi tiết.");
            return;
        }

        ThongTinVeDTO t = data.get(row);

        JOptionPane.showMessageDialog(this,
                "========== CHI TIẾT VÉ ==========\n\n" +
                "👤 Hành khách: " + t.getHoTen() + "\n" +
                "📄 Giấy tờ: " + t.getSoGiayTo() + "\n\n" +
                "✈️  Tuyến: " + t.getSanBayDi() + " → " + t.getSanBayDen() + "\n" +
                "🕐 Khởi hành: " + t.getGioKhoiHanh() + "\n\n" +
                "🛫 Máy bay: " + t.getTenMayBay() + "\n" +
                "💺 Ghế: " + t.getTenGhe() + "\n" +
                "🎫 Hạng: " + t.getHangGhe() + "\n\n" +
                "💰 Giá: " + formatTien(t.getGia()),
                "Chi Tiết Vé",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}