package flightbooking.gui.user.pnl;

import flightbooking.bus.ChuyenBayBUS;
import flightbooking.dto.ChuyenBayDTO;
import flightbooking.gui.user.common.AppNavigator;
import flightbooking.gui.user.theme.UserTheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class PnlKetQuaChuyenBay extends JPanel {

    private final AppNavigator nav;
    private final ChuyenBayBUS chuyenBayBUS = new ChuyenBayBUS();

    private final DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "Tuyến", "Khởi Hành", "Đến", "Trạng Thái"}, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };

    private final JTable table = new JTable(model);

    public static int CHUYEN_BAY_ID_CHON = -1;

    public PnlKetQuaChuyenBay(AppNavigator nav) {
        this.nav = nav;

        setLayout(new BorderLayout(0, 0));
        setBackground(UserTheme.BG);

        add(buildHeader(), BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(0, 0));
        centerPanel.setBackground(UserTheme.BG);
        centerPanel.setBorder(new EmptyBorder(20, 30, 0, 30));

        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setRowHeight(35);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(240, 240, 240));

        JScrollPane scrollTable = new JScrollPane(table);
        scrollTable.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));

        centerPanel.add(scrollTable, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        add(buildActions(), BorderLayout.SOUTH);

        reload();
    }

    private JComponent buildHeader() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(UserTheme.BG);
        p.setBorder(new EmptyBorder(30, 30, 20, 30));

        JLabel title = new JLabel("Kết Quả Tìm Kiếm");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(229, 25, 55));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel sub = new JLabel("Chọn một chuyến bay để tiếp tục");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sub.setForeground(new Color(100, 100, 100));
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);

        p.add(title);
        p.add(Box.createVerticalStrut(5));
        p.add(sub);

        return p;
    }

    private JComponent buildActions() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 20));
        p.setBackground(UserTheme.BG);

        JButton back = createButton("← Quay Lại", new Color(240, 240, 240), new Color(16, 36, 105));
        JButton next = createButton("Chọn Ghế →", new Color(229, 25, 55), Color.WHITE);

        back.addActionListener(e -> nav.show("TIM_CHUYEN"));
        next.addActionListener(e -> chonChuyen());

        p.add(back);
        p.add(next);
        return p;
    }

    private JButton createButton(String text, Color bg, Color fg) {
        JButton b = new JButton(text);
        b.setPreferredSize(new Dimension(140, 42));
        b.setBackground(bg);
        b.setForeground(fg);
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createLineBorder(fg, 1));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    public void reload() {
        model.setRowCount(0);

        int di = PnlTimChuyenBay.SANBAY_DI_ID;
        int den = PnlTimChuyenBay.SANBAY_DEN_ID;
        String ngayStr = PnlTimChuyenBay.NGAY;

        if (di <= 0 || den <= 0 || ngayStr == null || ngayStr.isBlank()) return;

        LocalDate ngay = LocalDate.parse(ngayStr);
        List<ChuyenBayDTO> list = chuyenBayBUS.timChuyen(di, den, ngay);

        for (ChuyenBayDTO c : list) {
            String tuyen = (c.getSanBayDiTen() != null && c.getSanBayDenTen() != null)
                    ? (c.getSanBayDiTen() + " → " + c.getSanBayDenTen())
                    : ("Tuyến #" + c.getTuyenBayId());

            model.addRow(new Object[]{
                    c.getChuyenBayId(),
                    tuyen,
                    c.getGioKhoiHanh(),
                    c.getGioDen(),
                    c.getTrangThai()
            });
        }
    }

    private void chonChuyen() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một chuyến bay.");
            return;
        }
        CHUYEN_BAY_ID_CHON = Integer.parseInt(String.valueOf(model.getValueAt(row, 0)));
        nav.show("CHON_GHE");
        Component comp = nav.get("CHON_GHE");
        if (comp instanceof PnlChonGhe) {
            ((PnlChonGhe) comp).reload();
        }
    }
}