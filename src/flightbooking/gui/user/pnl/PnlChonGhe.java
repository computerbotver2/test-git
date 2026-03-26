package flightbooking.gui.user.pnl;

import java.util.List;
import java.util.ArrayList;

import flightbooking.bus.DatVeBUS;
import flightbooking.dto.GheDTO;
import flightbooking.gui.user.common.AppNavigator;
import flightbooking.gui.user.common.TempVeStore;
import flightbooking.gui.user.theme.UserTheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.*;

public class PnlChonGhe extends JPanel {

    private final AppNavigator nav;
    private final DatVeBUS datVeBUS = new DatVeBUS();
    private final JLabel lblInfo = new JLabel("Chọn ghế");
    private JComponent seatArea;

    public static Integer GHE_ID_DANG_CHON = null;
    public static String GHE_TEXT_DA_CHON = "";

    public PnlChonGhe(AppNavigator nav) {
        this.nav = nav;

        setLayout(new BorderLayout(0, 0));
        setBackground(UserTheme.BG);

        add(buildHeader(), BorderLayout.NORTH);

        seatArea = new JPanel();
        add(seatArea, BorderLayout.CENTER);

        JPanel south = new JPanel(new BorderLayout());
        south.setOpaque(false);
        south.add(buildLegend(), BorderLayout.NORTH);
        south.add(buildActions(), BorderLayout.SOUTH);

        add(south, BorderLayout.SOUTH);
    }

    private JComponent buildHeader() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(UserTheme.BG);
        p.setBorder(new EmptyBorder(30, 30, 20, 30));

        JLabel title = new JLabel("Chọn Ghế");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(229, 25, 55));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel sub = new JLabel("Chọn chỗ ngồi ưa thích");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sub.setForeground(new Color(100, 100, 100));
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);

        p.add(title);
        p.add(Box.createVerticalStrut(5));
        p.add(sub);

        return p;
    }

    private JComponent buildSeatMap() {
        int chuyenBayId = PnlKetQuaChuyenBay.CHUYEN_BAY_ID_CHON;
        List<GheDTO> ds = datVeBUS.dsGheCuaChuyen(chuyenBayId);

        if (ds.isEmpty()) {
            JPanel empty = new JPanel();
            empty.add(new JLabel("Không có ghế"));
            return empty;
        }

        Map<Integer, Map<Integer, GheDTO>> map = new HashMap<>();
        TreeSet<Integer> rows = new TreeSet<>();
        int maxCol = 0;

        for (GheDTO g : ds) {
            rows.add(g.getRowIndex());
            if (g.getColIndex() > maxCol) maxCol = g.getColIndex();
            map.computeIfAbsent(g.getRowIndex(), k -> new HashMap<>()).put(g.getColIndex(), g);
        }

        int aisle = maxCol / 2;

        JPanel grid = new JPanel(new GridLayout(rows.size() + 1, maxCol + 2, 6, 6));
        grid.setBackground(UserTheme.CARD);
        grid.setBorder(new EmptyBorder(25, 25, 25, 25));

        // Header
        grid.add(new JLabel(""));
        for (int c = 1; c <= maxCol; c++) {
            char colLetter = (char) ('A' + c - 1);
            JLabel col = new JLabel(String.valueOf(colLetter), SwingConstants.CENTER);
            col.setFont(new Font("Segoe UI", Font.BOLD, 11));
            grid.add(col);
            if (c == aisle) grid.add(new JLabel(""));
        }

        List<Integer> gheDaChon = new ArrayList<>();
        for (int i = 0; i < TempVeStore.getAll().size(); i++) {
            if (i == TempVeStore.CURRENT_INDEX) continue;
            gheDaChon.add(TempVeStore.getAll().get(i).getGheId());
        }

        // Seats
        for (int r : rows) {
            JLabel rowLabel = new JLabel(String.valueOf(r), SwingConstants.CENTER);
            rowLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
            grid.add(rowLabel);

            Map<Integer, GheDTO> colMap = map.get(r);

            for (int c = 1; c <= maxCol; c++) {
                GheDTO g = (colMap != null) ? colMap.get(c) : null;

                if (g == null) {
                    grid.add(new JLabel(""));
                } else {
                    JButton b = new JButton(g.getTenGhe());
                    b.setPreferredSize(new Dimension(50, 40));
                    b.setFont(new Font("Segoe UI", Font.PLAIN, 10));
                    b.setFocusPainted(false);

                    if (g.isDaDat() || (g.getTrangThai() != null && g.getTrangThai() == 0) || gheDaChon.contains(g.getGheId())) {
                        b.setEnabled(false);
                        b.setBackground(new Color(100, 100, 100));
                        b.setForeground(Color.WHITE);
                    } else {
                        colorSeat(b, g.getHangGheId());
                        b.setForeground(Color.BLACK);

                        b.addActionListener(e -> {
                            // Reset colors
                            for (Component comp : grid.getComponents()) {
                                if (comp instanceof JButton) {
                                    JButton btn = (JButton) comp;
                                    for (GheDTO seat : ds) {
                                        if (seat.getTenGhe().equals(btn.getText())) {
                                            colorSeat(btn, seat.getHangGheId());
                                            break;
                                        }
                                    }
                                }
                            }

                            GHE_ID_DANG_CHON = g.getGheId();
                            GHE_TEXT_DA_CHON = "Ghế " + g.getTenGhe();
                            b.setBackground(new Color(76, 175, 80));
                            b.setForeground(Color.WHITE);
                            lblInfo.setText("✓ Đã chọn: " + g.getTenGhe());
                        });
                    }

                    if (GHE_ID_DANG_CHON != null && g.getGheId() == GHE_ID_DANG_CHON) {
                        b.setBackground(new Color(76, 175, 80));
                        b.setForeground(Color.WHITE);
                    }

                    grid.add(b);
                }

                if (c == aisle) grid.add(new JLabel(""));
            }
        }

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(UserTheme.BG);
        wrapper.setBorder(new EmptyBorder(20, 30, 0, 30));
        wrapper.add(new JScrollPane(grid), BorderLayout.CENTER);

        return wrapper;
    }

    private void colorSeat(JButton btn, Integer hangGheId) {
        if (hangGheId == null) {
            btn.setBackground(Color.LIGHT_GRAY);
            return;
        }

        switch (hangGheId) {
            case 3:
                btn.setBackground(new Color(255, 107, 107));
                break;
            case 2:
                btn.setBackground(new Color(255, 193, 7));
                break;
            case 4:
                btn.setBackground(new Color(66, 213, 165));
                break;
            case 1:
                btn.setBackground(new Color(66, 185, 245));
                break;
            default:
                btn.setBackground(Color.LIGHT_GRAY);
        }
    }

    private JComponent buildActions() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 20));
        p.setBackground(UserTheme.BG);

        JButton back = createButton("← Quay Lại", new Color(240, 240, 240), new Color(16, 36, 105));
        JButton next = createButton("Tiếp Tục →", new Color(229, 25, 55), Color.WHITE);

        back.addActionListener(e -> nav.show("KQ_CHUYEN"));
        next.addActionListener(e -> {
            if (GHE_ID_DANG_CHON == null) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn ghế.");
                return;
            }
            nav.show("HANH_KHACH");
            Component comp = nav.get("HANH_KHACH");
            if (comp instanceof PnlThongTinHanhKhach) {
                ((PnlThongTinHanhKhach) comp).reload();
            }
        });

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
        DatVeBUS.ThongTinHanhKhachVaGhe current = TempVeStore.getCurrent();

        if (current != null) {
            GHE_ID_DANG_CHON = current.getGheId();
            lblInfo.setText("✓ Đã chọn: " + current.getGheId());
        } else {
            GHE_ID_DANG_CHON = null;
            lblInfo.setText("Chọn ghế");
        }

        remove(seatArea);
        seatArea = buildSeatMap();
        add(seatArea, BorderLayout.CENTER);

        revalidate();
        repaint();
    }

    private JPanel buildLegend() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 15));
        p.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            "HẠNG VÉ",
            javax.swing.border.TitledBorder.LEFT,
            javax.swing.border.TitledBorder.TOP,
            new Font("Segoe UI", Font.BOLD, 11)
        ));
        p.setBackground(UserTheme.CARD);

        p.add(colorBox(new Color(255, 107, 107), "First Class"));
        p.add(colorBox(new Color(255, 193, 7), "Business"));
        p.add(colorBox(new Color(66, 213, 165), "Premium Eco"));
        p.add(colorBox(new Color(66, 185, 245), "Economy"));
        p.add(colorBox(new Color(100, 100, 100), "Đã Đặt"));
        p.add(colorBox(new Color(76, 175, 80), "Chọn"));

        return p;
    }

    private JPanel colorBox(Color c, String text) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        p.setOpaque(false);

        JLabel box = new JLabel();
        box.setOpaque(true);
        box.setBackground(c);
        box.setPreferredSize(new Dimension(18, 18));
        box.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));

        p.add(box);
        p.add(lbl);

        return p;
    }
}