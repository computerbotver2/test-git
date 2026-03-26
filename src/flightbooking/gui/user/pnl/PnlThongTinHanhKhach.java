package flightbooking.gui.user.pnl;

import flightbooking.bus.DatVeBUS;
import flightbooking.dto.HanhKhachDTO;
import flightbooking.gui.user.common.AppNavigator;
import flightbooking.gui.user.common.TempVeStore;
import flightbooking.gui.user.theme.UserTheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class PnlThongTinHanhKhach extends JPanel {

    private final AppNavigator nav;

    public static String HO_TEN = "";
    public static String SO_GIAY_TO = "";

    private final JTextField txtHoTen = new JTextField();
    private final JTextField txtSoGiayTo = new JTextField();

    public PnlThongTinHanhKhach(AppNavigator nav) {
        this.nav = nav;

        setLayout(new BorderLayout(0, 0));
        setBackground(UserTheme.BG);

        add(buildHeader(), BorderLayout.NORTH);
        add(buildForm(), BorderLayout.CENTER);
        add(buildActions(), BorderLayout.SOUTH);
    }

    private JComponent buildHeader() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(UserTheme.BG);
        p.setBorder(new EmptyBorder(30, 30, 20, 30));

        JLabel title = new JLabel("Thông Tin Hành Khách");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(229, 25, 55));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel step = new JLabel("BƯỚC 3 CỦA 4 - Nhập thông tin hành khách");
        step.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        step.setForeground(new Color(150, 150, 150));
        step.setAlignmentX(Component.LEFT_ALIGNMENT);

        p.add(title);
        p.add(Box.createVerticalStrut(5));
        p.add(step);

        return p;
    }

    private JComponent buildForm() {
        JPanel wrapper = new JPanel();
        wrapper.setLayout(new GridBagLayout());
        wrapper.setBackground(UserTheme.BG);

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(UserTheme.CARD);
        card.setBorder(new EmptyBorder(30, 40, 30, 40));

        // Full Name
        JLabel lblHoTen = new JLabel("Họ và Tên *");
        lblHoTen.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblHoTen.setForeground(new Color(50, 50, 50));
        lblHoTen.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(lblHoTen);
        card.add(Box.createVerticalStrut(8));

        txtHoTen.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        txtHoTen.setPreferredSize(new Dimension(400, 45));
        txtHoTen.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtHoTen.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            new EmptyBorder(10, 12, 10, 12)
        ));
        txtHoTen.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(txtHoTen);
        card.add(Box.createVerticalStrut(20));

        // Identity Number
        JLabel lblSoGiayTo = new JLabel("Số Giấy Tờ / Hộ Chiếu *");
        lblSoGiayTo.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblSoGiayTo.setForeground(new Color(50, 50, 50));
        lblSoGiayTo.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(lblSoGiayTo);
        card.add(Box.createVerticalStrut(8));

        txtSoGiayTo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        txtSoGiayTo.setPreferredSize(new Dimension(400, 45));
        txtSoGiayTo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtSoGiayTo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            new EmptyBorder(10, 12, 10, 12)
        ));
        txtSoGiayTo.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(txtSoGiayTo);
        card.add(Box.createVerticalGlue());

        wrapper.add(card);
        return wrapper;
    }

    private JComponent buildActions() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 20));
        p.setBackground(UserTheme.BG);

        JButton back = createButton("← Quay Lại", new Color(240, 240, 240), new Color(16, 36, 105));
        JButton next = createButton("Xác Nhận →", new Color(229, 25, 55), Color.WHITE);

        back.addActionListener(e -> {
            nav.show("CHON_GHE");
            Component comp = nav.get("CHON_GHE");
            if (comp instanceof PnlChonGhe) {
                ((PnlChonGhe) comp).reload();
            }
        });

        next.addActionListener(e -> {
            HO_TEN = txtHoTen.getText().trim();
            SO_GIAY_TO = txtSoGiayTo.getText().trim();
            if (HO_TEN.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập họ tên.");
                return;
            }

            DatVeBUS.ThongTinHanhKhachVaGhe item = new DatVeBUS.ThongTinHanhKhachVaGhe();
            HanhKhachDTO hk = new HanhKhachDTO();
            hk.setHoTen(HO_TEN);
            hk.setSoGiayTo(SO_GIAY_TO);
            item.setHanhKhach(hk);
            item.setGheId(PnlChonGhe.GHE_ID_DANG_CHON);
            TempVeStore.upsertCurrent(item);
            PnlChonGhe.GHE_ID_DANG_CHON = null;

            nav.show("XAC_NHAN");
            SwingUtilities.invokeLater(() -> {
                Component comp = nav.get("XAC_NHAN");
                if (comp instanceof PnlXacNhanDatVe) {
                    ((PnlXacNhanDatVe) comp).reload();
                }
            });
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

        if (current != null && current.getHanhKhach() != null) {
            txtHoTen.setText(current.getHanhKhach().getHoTen());
            txtSoGiayTo.setText(current.getHanhKhach().getSoGiayTo());
        } else {
            txtHoTen.setText("");
            txtSoGiayTo.setText("");
        }
    }
}