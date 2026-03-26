package flightbooking.gui.user.pnl;

import flightbooking.bus.SanBayBUS;
import flightbooking.dto.SanBayDTO;
import flightbooking.gui.user.common.AppNavigator;
import flightbooking.gui.user.theme.UserTheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class PnlTimChuyenBay extends JPanel {

    private final AppNavigator nav;
    private final SanBayBUS sanBayBUS = new SanBayBUS();

    private final JComboBox<Item> cbDi = new JComboBox<>();
    private final JComboBox<Item> cbDen = new JComboBox<>();
    private final JTextField txtNgay = new JTextField("2026-02-05");

    public static int SANBAY_DI_ID = -1;
    public static int SANBAY_DEN_ID = -1;
    public static String NGAY = "";

    public PnlTimChuyenBay(AppNavigator nav) {
        this.nav = nav;
        setLayout(new BorderLayout(0, 0));
        setBackground(UserTheme.BG);

        add(buildTop(), BorderLayout.NORTH);
        add(buildCenter(), BorderLayout.CENTER);

        loadSanBay();
    }

    private JComponent buildTop() {
        JPanel top = new JPanel();
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.setBackground(UserTheme.BG);
        top.setBorder(new EmptyBorder(30, 30, 20, 30));

        JLabel title = new JLabel("Tìm Chuyến Bay");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(229, 25, 55));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Khám phá hàng ngàn chuyến bay tuyệt vời");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(new Color(100, 100, 100));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        top.add(title);
        top.add(Box.createVerticalStrut(8));
        top.add(subtitle);
        top.add(Box.createVerticalStrut(25));

        // Search Card
        JPanel card = new JPanel();
        card.setLayout(new GridBagLayout());
        card.setBackground(UserTheme.CARD);
        card.setBorder(new EmptyBorder(25, 30, 25, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(0, 10, 0, 10);

        // Departure
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        JLabel lblDi = new JLabel("SÂN BAY ĐI");
        lblDi.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblDi.setForeground(new Color(16, 36, 105));
        card.add(lblDi, gbc);

        cbDi.setPreferredSize(new Dimension(150, 38));
        cbDi.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        gbc.gridy = 1;
        card.add(cbDi, gbc);

        // Destination
        gbc.gridx = 1;
        gbc.gridy = 0;
        JLabel lblDen = new JLabel("SÂN BAY ĐẾN");
        lblDen.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblDen.setForeground(new Color(16, 36, 105));
        card.add(lblDen, gbc);

        cbDen.setPreferredSize(new Dimension(150, 38));
        cbDen.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        gbc.gridy = 1;
        card.add(cbDen, gbc);

        // Date
        gbc.gridx = 2;
        gbc.gridy = 0;
        JLabel lblDate = new JLabel("NGÀY BAY");
        lblDate.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblDate.setForeground(new Color(16, 36, 105));
        card.add(lblDate, gbc);

        txtNgay.setPreferredSize(new Dimension(150, 38));
        txtNgay.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtNgay.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            new EmptyBorder(8, 10, 8, 10)
        ));
        gbc.gridy = 1;
        card.add(txtNgay, gbc);

        // Search Button
        gbc.gridx = 3;
        gbc.gridy = 1;
        gbc.weightx = 0.1;
        JButton btnSearch = new JButton("TÌM");
        btnSearch.setPreferredSize(new Dimension(100, 38));
        btnSearch.setBackground(new Color(229, 25, 55));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnSearch.setFocusPainted(false);
        btnSearch.setBorder(new EmptyBorder(0, 0, 0, 0));
        btnSearch.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSearch.addActionListener(e -> timChuyen());
        card.add(btnSearch, gbc);

        top.add(card);
        return top;
    }

    private JComponent buildCenter() {
        JPanel center = new JPanel();
        center.setLayout(new BorderLayout());
        center.setBackground(UserTheme.BG);
        center.setBorder(new EmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("Chuyến Bay Nổi Bật");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(new Color(229, 25, 55));

        JLabel subtitle = new JLabel("Những chuyến bay được yêu thích nhất");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(100, 100, 100));

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);
        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitle);

        center.add(titlePanel, BorderLayout.NORTH);
        return center;
    }

    private void loadSanBay() {
        cbDi.removeAllItems();
        cbDen.removeAllItems();
        List<SanBayDTO> list = sanBayBUS.dsSanBay();
        for (SanBayDTO s : list) {
            Item it = new Item(s.getSanBayId(), s.getTenSanBay());
            cbDi.addItem(it);
            cbDen.addItem(it);
        }
    }

    private void timChuyen() {
        Item di = (Item) cbDi.getSelectedItem();
        Item den = (Item) cbDen.getSelectedItem();
        String ngay = txtNgay.getText().trim();

        if (di == null || den == null || ngay.isEmpty()) return;
        if (di.id == den.id) {
            JOptionPane.showMessageDialog(this, "Điểm đi và đến không được trùng nhau.");
            return;
        }

        SANBAY_DI_ID = di.id;
        SANBAY_DEN_ID = den.id;
        NGAY = ngay;

        nav.show("KQ_CHUYEN");
        Component comp = nav.get("KQ_CHUYEN");
        if (comp instanceof PnlKetQuaChuyenBay) {
            ((PnlKetQuaChuyenBay) comp).reload();
        }
    }

    private static class Item {
        final int id;
        final String text;

        Item(int id, String text) {
            this.id = id;
            this.text = text;
        }

        @Override
        public String toString() {
            return text;
        }
    }
}