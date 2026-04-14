import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * HotelManagement.java - PREMIUM Edition
 * Java Swing + JDBC (MySQL) | DBMS Lab Experiment No. 11
 * Features: Dashboard, Search, Status Badges, Gradient Header,
 * Dark/Light Theme, Hover Buttons, Splash Screen
 */
public class HotelManagement extends JFrame {

    private boolean isDarkMode = false;

    // ========== LIGHT THEME ==========
    private static final Color L_PRIMARY = new Color(20, 30, 48);
    private static final Color L_PRIMARY2 = new Color(36, 59, 85);
    private static final Color L_SECONDARY = new Color(52, 101, 164);
    private static final Color L_ACCENT = new Color(0, 150, 136);
    private static final Color L_BG = new Color(243, 245, 249);
    private static final Color L_CARD = Color.WHITE;
    private static final Color L_TEXT = new Color(33, 37, 41);
    private static final Color L_TEXT_SEC = new Color(108, 117, 125);
    private static final Color L_BORDER = new Color(222, 226, 230);
    private static final Color L_INPUT_BG = Color.WHITE;
    private static final Color L_INPUT_BRD = new Color(206, 212, 218);
    private static final Color L_TBL_BG = Color.WHITE;
    private static final Color L_TBL_ALT = new Color(248, 249, 252);
    private static final Color L_TBL_SEL = new Color(200, 220, 245);
    private static final Color L_TBL_GRID = new Color(233, 236, 239);

    // ========== DARK THEME ==========
    private static final Color D_PRIMARY = new Color(15, 15, 25);
    private static final Color D_PRIMARY2 = new Color(25, 28, 42);
    private static final Color D_SECONDARY = new Color(100, 150, 230);
    private static final Color D_ACCENT = new Color(0, 200, 180);
    private static final Color D_BG = new Color(22, 24, 35);
    private static final Color D_CARD = new Color(32, 35, 50);
    private static final Color D_TEXT = new Color(225, 228, 238);
    private static final Color D_TEXT_SEC = new Color(130, 138, 158);
    private static final Color D_BORDER = new Color(50, 54, 68);
    private static final Color D_INPUT_BG = new Color(40, 43, 58);
    private static final Color D_INPUT_BRD = new Color(60, 64, 80);
    private static final Color D_TBL_BG = new Color(28, 30, 44);
    private static final Color D_TBL_ALT = new Color(35, 38, 52);
    private static final Color D_TBL_SEL = new Color(45, 65, 110);
    private static final Color D_TBL_GRID = new Color(48, 52, 65);

    // Active colors
    private Color cPri, cPri2, cSec, cAcc, cBg, cCard, cText, cTextSec;
    private Color cBorder, cInBg, cInBrd, cTblBg, cTblAlt, cTblSel, cTblGrid;

    private static final Color SUCCESS = new Color(34, 197, 94);
    private static final Color DANGER = new Color(239, 68, 68);
    private static final Color WARNING = new Color(245, 158, 11);
    private static final Color INFO_CLR = new Color(59, 130, 246);

    // Brighter variants for dark mode buttons
    private static final Color D_SUCCESS = new Color(74, 222, 128);
    private static final Color D_DANGER = new Color(252, 100, 100);
    private static final Color D_WARNING = new Color(252, 185, 65);
    private static final Color D_SEC_BTN = new Color(130, 170, 255);

    private JPanel mainPanel;

    public HotelManagement() {
        setColors();
        setTitle("Hotel Management System - Premium Edition");
        setSize(1050, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        mainPanel = new JPanel(new BorderLayout());
        buildUI();
        add(mainPanel);
    }

    private void setColors() {
        if (isDarkMode) {
            cPri = D_PRIMARY;
            cPri2 = D_PRIMARY2;
            cSec = D_SECONDARY;
            cAcc = D_ACCENT;
            cBg = D_BG;
            cCard = D_CARD;
            cText = D_TEXT;
            cTextSec = D_TEXT_SEC;
            cBorder = D_BORDER;
            cInBg = D_INPUT_BG;
            cInBrd = D_INPUT_BRD;
            cTblBg = D_TBL_BG;
            cTblAlt = D_TBL_ALT;
            cTblSel = D_TBL_SEL;
            cTblGrid = D_TBL_GRID;
        } else {
            cPri = L_PRIMARY;
            cPri2 = L_PRIMARY2;
            cSec = L_SECONDARY;
            cAcc = L_ACCENT;
            cBg = L_BG;
            cCard = L_CARD;
            cText = L_TEXT;
            cTextSec = L_TEXT_SEC;
            cBorder = L_BORDER;
            cInBg = L_INPUT_BG;
            cInBrd = L_INPUT_BRD;
            cTblBg = L_TBL_BG;
            cTblAlt = L_TBL_ALT;
            cTblSel = L_TBL_SEL;
            cTblGrid = L_TBL_GRID;
        }
    }

    private void toggleTheme() {
        isDarkMode = !isDarkMode;
        setColors();
        buildUI();
    }

    private void buildUI() {
        mainPanel.removeAll();
        mainPanel.setBackground(cBg);
        mainPanel.add(createHeader(), BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 14));
        tabs.setBackground(cCard);
        tabs.setForeground(cText);
        tabs.addTab("\uD83D\uDCCA Dashboard", createDashboard());
        tabs.addTab("\uD83C\uDFE8 Rooms", createRoomPanel());
        tabs.addTab("\uD83D\uDC64 Guests", createGuestPanel());
        tabs.addTab("\uD83D\uDCCB Bookings", createBookingPanel());
        tabs.addTab("\u2139\uFE0F About", createAboutPanel());
        mainPanel.add(tabs, BorderLayout.CENTER);

        // Footer
        JPanel footer = new GradientPanel(cPri, cPri2);
        footer.setLayout(new BorderLayout());
        footer.setBorder(new EmptyBorder(6, 15, 6, 15));
        JLabel fL = new JLabel("Hotel Management System \u2022 Premium Edition \u2022 DBMS Lab Exp 11");
        fL.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        fL.setForeground(new Color(160, 175, 200));
        JLabel fR = new JLabel("Java Swing + JDBC + MySQL ");
        fR.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        fR.setForeground(new Color(160, 175, 200));
        footer.add(fL, BorderLayout.WEST);
        footer.add(fR, BorderLayout.EAST);
        mainPanel.add(footer, BorderLayout.SOUTH);

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    // ==================== GRADIENT HEADER ====================
    private JPanel createHeader() {
        GradientPanel header = new GradientPanel(
                isDarkMode ? new Color(10, 12, 25) : new Color(15, 23, 42),
                isDarkMode ? new Color(30, 35, 55) : new Color(30, 58, 95));
        header.setLayout(new BorderLayout());
        header.setBorder(new EmptyBorder(18, 25, 18, 25));

        // Left: title
        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setOpaque(false);
        JLabel t1 = new JLabel("\uD83C\uDFE8 Hotel Management System");
        t1.setFont(new Font("Segoe UI", Font.BOLD, 24));
        t1.setForeground(Color.WHITE);
        JLabel t2 = new JLabel("DBMS Lab \u2022 Experiment No. 11 \u2022 Premium Edition");
        t2.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        t2.setForeground(new Color(148, 180, 220));
        left.add(t1);
        left.add(Box.createVerticalStrut(4));
        left.add(t2);

        // Right: buttons
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        right.setOpaque(false);
        JButton btnTheme = createPremiumButton(
                isDarkMode ? "\u2600\uFE0F Light" : "\uD83C\uDF19 Dark",
                isDarkMode ? new Color(250, 204, 21) : new Color(55, 65, 81),
                isDarkMode ? new Color(30, 30, 30) : Color.WHITE);
        btnTheme.addActionListener(e -> toggleTheme());
        JButton btnDB = createPremiumButton("Test DB", cAcc, Color.WHITE);
        btnDB.addActionListener(e -> testConnection());
        right.add(btnTheme);
        right.add(btnDB);

        header.add(left, BorderLayout.WEST);
        header.add(right, BorderLayout.EAST);
        return header;
    }

    // ==================== DASHBOARD ====================
    private JPanel createDashboard() {
        JPanel p = new JPanel(new BorderLayout(15, 15));
        p.setBackground(cBg);
        p.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Stats cards row
        JPanel cards = new JPanel(new GridLayout(2, 3, 15, 15));
        cards.setOpaque(false);

        int totalRooms = 0, available = 0, booked = 0, totalGuests = 0, totalBookings = 0;
        double revenue = 0;
        try (Connection conn = DBConnection.getConnection()) {
            ResultSet rs1 = conn.createStatement().executeQuery("SELECT COUNT(*) FROM rooms");
            if (rs1.next())
                totalRooms = rs1.getInt(1);
            ResultSet rs2 = conn.createStatement().executeQuery("SELECT COUNT(*) FROM rooms WHERE status='Available'");
            if (rs2.next())
                available = rs2.getInt(1);
            booked = totalRooms - available;
            ResultSet rs3 = conn.createStatement().executeQuery("SELECT COUNT(*) FROM guests");
            if (rs3.next())
                totalGuests = rs3.getInt(1);
            ResultSet rs4 = conn.createStatement().executeQuery("SELECT COUNT(*) FROM bookings");
            if (rs4.next())
                totalBookings = rs4.getInt(1);
            ResultSet rs5 = conn.createStatement().executeQuery("SELECT COALESCE(SUM(total_amount),0) FROM bookings");
            if (rs5.next())
                revenue = rs5.getDouble(1);
        } catch (SQLException ignored) {
        }

        cards.add(createStatCard("\uD83C\uDFE8", "Total Rooms", String.valueOf(totalRooms), cSec));
        cards.add(createStatCard("\u2705", "Available", String.valueOf(available), SUCCESS));
        cards.add(createStatCard("\uD83D\uDD12", "Booked", String.valueOf(booked), DANGER));
        cards.add(createStatCard("\uD83D\uDC64", "Total Guests", String.valueOf(totalGuests), INFO_CLR));
        cards.add(createStatCard("\uD83D\uDCCB", "Bookings", String.valueOf(totalBookings), WARNING));
        cards.add(createStatCard("\uD83D\uDCB0", "Revenue", "\u20B9" + String.format("%.0f", revenue),
                new Color(139, 92, 246)));

        p.add(cards, BorderLayout.NORTH);

        // Recent bookings
        JPanel recentPanel = createCardPanel("Recent Bookings");
        String[] cols = { "Booking ID", "Guest", "Room", "Check-In", "Amount (\u20B9)" };
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        JTable table = createStyledTable(model);
        try (Connection conn = DBConnection.getConnection()) {
            ResultSet rs = conn.createStatement().executeQuery(
                    "SELECT b.booking_id,g.name,r.room_number,b.check_in,b.total_amount " +
                            "FROM bookings b JOIN guests g ON b.guest_id=g.guest_id " +
                            "JOIN rooms r ON b.room_id=r.room_id ORDER BY b.booking_id DESC LIMIT 5");
            while (rs.next()) {
                model.addRow(new Object[] { rs.getInt(1), rs.getString(2), rs.getString(3),
                        rs.getString(4), rs.getDouble(5) });
            }
        } catch (SQLException ignored) {
        }
        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createEmptyBorder());
        sp.getViewport().setBackground(cCard);
        recentPanel.add(sp, BorderLayout.CENTER);
        p.add(recentPanel, BorderLayout.CENTER);

        // Refresh button
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottom.setOpaque(false);
        JButton btnRefresh = createPremiumButton("\uD83D\uDD04 Refresh Dashboard", cSec, Color.WHITE);
        btnRefresh.addActionListener(e -> {
            buildUI();
        });
        bottom.add(btnRefresh);
        p.add(bottom, BorderLayout.SOUTH);

        return p;
    }

    private JPanel createStatCard(String icon, String label, String value, Color accent) {
        JPanel card = new JPanel(new BorderLayout(10, 5)) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(cCard);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 16, 16));
                // accent bar on left
                g2.setColor(accent);
                g2.fill(new RoundRectangle2D.Float(0, 0, 5, getHeight(), 4, 4));
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(new EmptyBorder(18, 20, 18, 15));

        JLabel iconLbl = new JLabel(icon);
        iconLbl.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));
        card.add(iconLbl, BorderLayout.WEST);

        JPanel textP = new JPanel();
        textP.setLayout(new BoxLayout(textP, BoxLayout.Y_AXIS));
        textP.setOpaque(false);
        JLabel valLbl = new JLabel(value);
        valLbl.setFont(new Font("Segoe UI", Font.BOLD, 26));
        valLbl.setForeground(accent);
        JLabel nameLbl = new JLabel(label);
        nameLbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        nameLbl.setForeground(cTextSec);
        textP.add(valLbl);
        textP.add(nameLbl);
        card.add(textP, BorderLayout.CENTER);

        return card;
    }

    // ==================== ROOM PANEL ====================
    private JPanel createRoomPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(cBg);
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        // Form card
        JPanel form = createCardPanel("Add New Room");
        JPanel formInner = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        formInner.setOpaque(false);
        JTextField tfRoomNo = mkField(8);
        JComboBox<String> cbType = new JComboBox<>(new String[] { "Single", "Double", "Suite", "Deluxe" });
        cbType.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cbType.setBackground(cInBg);
        cbType.setForeground(cText);
        JTextField tfPrice = mkField(8);
        formInner.add(mkLbl("Room No:"));
        formInner.add(tfRoomNo);
        formInner.add(mkLbl("Type:"));
        formInner.add(cbType);
        formInner.add(mkLbl("Price (\u20B9):"));
        formInner.add(tfPrice);
        JButton btnAdd = createPremiumButton("\u2795 Add Room", SUCCESS, Color.WHITE);
        formInner.add(btnAdd);
        form.add(formInner, BorderLayout.CENTER);

        // Search bar
        JPanel searchP = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchP.setOpaque(false);
        JTextField tfSearch = mkField(15);
        tfSearch.setToolTipText("Search rooms...");
        searchP.add(mkLbl("\uD83D\uDD0D"));
        searchP.add(tfSearch);
        form.add(searchP, BorderLayout.EAST);
        panel.add(form, BorderLayout.NORTH);

        // Table
        String[] cols = { "Room ID", "Room No", "Type", "Price (\u20B9)", "Status" };
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        JTable table = createStyledTable(model);
        // Status badge renderer
        table.getColumnModel().getColumn(4).setCellRenderer(new StatusBadgeRenderer());
        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createLineBorder(cBorder));
        sp.getViewport().setBackground(cTblBg);
        panel.add(sp, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        btnPanel.setOpaque(false);
        JButton btnRef = createPremiumButton("\uD83D\uDD04 Refresh", cSec, Color.WHITE);
        JButton btnDel = createPremiumButton("\uD83D\uDDD1 Delete", DANGER, Color.WHITE);
        btnPanel.add(btnRef);
        btnPanel.add(btnDel);
        panel.add(btnPanel, BorderLayout.SOUTH);

        loadRooms(model);

        // Search filter
        tfSearch.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                String q = tfSearch.getText().trim().toLowerCase();
                filterTable(model, "SELECT * FROM rooms ORDER BY room_id",
                        new String[] { "room_id", "room_number", "room_type", "price", "status" }, q);
            }
        });

        btnAdd.addActionListener(e -> {
            String rn = tfRoomNo.getText().trim(), pr = tfPrice.getText().trim();
            if (rn.isEmpty() || pr.isEmpty()) {
                showError("Fill Room No and Price!");
                return;
            }
            try (Connection c = DBConnection.getConnection()) {
                PreparedStatement ps = c
                        .prepareStatement("INSERT INTO rooms(room_number,room_type,price) VALUES(?,?,?)");
                ps.setString(1, rn);
                ps.setString(2, (String) cbType.getSelectedItem());
                ps.setDouble(3, Double.parseDouble(pr));
                ps.executeUpdate();
                showSuccess("Room added!");
                tfRoomNo.setText("");
                tfPrice.setText("");
                loadRooms(model);
            } catch (SQLException ex) {
                showError(ex.getMessage());
            }
        });
        btnRef.addActionListener(e -> loadRooms(model));
        btnDel.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                showError("Select a room!");
                return;
            }
            int id = (int) model.getValueAt(row, 0);
            if (JOptionPane.showConfirmDialog(this, "Delete Room " + id + "?") == JOptionPane.YES_OPTION) {
                try (Connection c = DBConnection.getConnection()) {
                    PreparedStatement ps = c.prepareStatement("DELETE FROM rooms WHERE room_id=?");
                    ps.setInt(1, id);
                    ps.executeUpdate();
                    showSuccess("Deleted!");
                    loadRooms(model);
                } catch (SQLException ex) {
                    showError(ex.getMessage());
                }
            }
        });
        return panel;
    }

    private void loadRooms(DefaultTableModel m) {
        m.setRowCount(0);
        try (Connection c = DBConnection.getConnection()) {
            ResultSet rs = c.createStatement().executeQuery("SELECT * FROM rooms ORDER BY room_id");
            while (rs.next())
                m.addRow(new Object[] { rs.getInt("room_id"), rs.getString("room_number"),
                        rs.getString("room_type"), rs.getDouble("price"), rs.getString("status") });
        } catch (SQLException e) {
            showError(e.getMessage());
        }
    }

    // ==================== GUEST PANEL ====================
    private JPanel createGuestPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(cBg);
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel form = createCardPanel("Add New Guest");
        JPanel r1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        r1.setOpaque(false);
        JTextField tfN = mkField(10), tfP = mkField(10), tfE = mkField(10), tfA = mkField(10);
        r1.add(mkLbl("Name:"));
        r1.add(tfN);
        r1.add(mkLbl("Phone:"));
        r1.add(tfP);
        r1.add(mkLbl("Email:"));
        r1.add(tfE);
        r1.add(mkLbl("Address:"));
        r1.add(tfA);
        JButton btnAdd = createPremiumButton("\u2795 Add", isDarkMode ? D_SUCCESS : SUCCESS, Color.WHITE);
        r1.add(btnAdd);

        JPanel searchP = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchP.setOpaque(false);
        JTextField tfSearch = mkField(15);
        searchP.add(mkLbl("\uD83D\uDD0D"));
        searchP.add(tfSearch);

        form.add(r1, BorderLayout.CENTER);
        form.add(searchP, BorderLayout.EAST);
        panel.add(form, BorderLayout.NORTH);

        String[] cols = { "ID", "Name", "Phone", "Email", "Address" };
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        JTable table = createStyledTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createLineBorder(cBorder));
        sp.getViewport().setBackground(cTblBg);
        panel.add(sp, BorderLayout.CENTER);

        JPanel bp = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        bp.setOpaque(false);
        JButton btnRef = createPremiumButton("\uD83D\uDD04 Refresh", cSec, Color.WHITE);
        JButton btnDel = createPremiumButton("\uD83D\uDDD1 Delete", DANGER, Color.WHITE);
        bp.add(btnRef);
        bp.add(btnDel);
        panel.add(bp, BorderLayout.SOUTH);

        loadGuests(model);

        tfSearch.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                filterTable(model, "SELECT * FROM guests ORDER BY guest_id",
                        new String[] { "guest_id", "name", "phone", "email", "address" },
                        tfSearch.getText().trim().toLowerCase());
            }
        });

        btnAdd.addActionListener(e -> {
            String n = tfN.getText().trim(), p = tfP.getText().trim();
            if (n.isEmpty() || p.isEmpty()) {
                showError("Name & Phone required!");
                return;
            }
            try (Connection c = DBConnection.getConnection()) {
                PreparedStatement ps = c
                        .prepareStatement("INSERT INTO guests(name,phone,email,address) VALUES(?,?,?,?)");
                ps.setString(1, n);
                ps.setString(2, p);
                ps.setString(3, tfE.getText().trim());
                ps.setString(4, tfA.getText().trim());
                ps.executeUpdate();
                showSuccess("Guest added!");
                tfN.setText("");
                tfP.setText("");
                tfE.setText("");
                tfA.setText("");
                loadGuests(model);
            } catch (SQLException ex) {
                showError(ex.getMessage());
            }
        });
        btnRef.addActionListener(e -> loadGuests(model));
        btnDel.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                showError("Select a guest!");
                return;
            }
            int id = (int) model.getValueAt(row, 0);
            if (JOptionPane.showConfirmDialog(this, "Delete Guest " + id + "?") == JOptionPane.YES_OPTION) {
                try (Connection c = DBConnection.getConnection()) {
                    c.prepareStatement("DELETE FROM guests WHERE guest_id=" + id).executeUpdate();
                    showSuccess("Deleted!");
                    loadGuests(model);
                } catch (SQLException ex) {
                    showError(ex.getMessage());
                }
            }
        });
        return panel;
    }

    private void loadGuests(DefaultTableModel m) {
        m.setRowCount(0);
        try (Connection c = DBConnection.getConnection()) {
            ResultSet rs = c.createStatement().executeQuery("SELECT * FROM guests ORDER BY guest_id");
            while (rs.next())
                m.addRow(new Object[] { rs.getInt("guest_id"), rs.getString("name"),
                        rs.getString("phone"), rs.getString("email"), rs.getString("address") });
        } catch (SQLException e) {
            showError(e.getMessage());
        }
    }

    // ==================== BOOKING PANEL ====================
    private JPanel createBookingPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(cBg);
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel form = createCardPanel("New Booking (Check-In)");
        JPanel fi = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        fi.setOpaque(false);
        JTextField tfGI = mkField(5), tfRI = mkField(5), tfCI = mkField(9), tfCO = mkField(9), tfAmt = mkField(7);
        tfCI.setText("2026-04-08");
        tfCO.setText("2026-04-10");
        fi.add(mkLbl("Guest ID:"));
        fi.add(tfGI);
        fi.add(mkLbl("Room ID:"));
        fi.add(tfRI);
        fi.add(mkLbl("Check-In:"));
        fi.add(tfCI);
        fi.add(mkLbl("Check-Out:"));
        fi.add(tfCO);
        fi.add(mkLbl("Amount:"));
        fi.add(tfAmt);
        JButton btnBook = createPremiumButton("\u2705 Book", SUCCESS, Color.WHITE);
        fi.add(btnBook);
        form.add(fi, BorderLayout.CENTER);
        panel.add(form, BorderLayout.NORTH);

        String[] cols = { "ID", "Guest", "Room", "Check-In", "Check-Out", "Amount (\u20B9)" };
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        JTable table = createStyledTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createLineBorder(cBorder));
        sp.getViewport().setBackground(cTblBg);
        panel.add(sp, BorderLayout.CENTER);

        JPanel bp = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        bp.setOpaque(false);
        JButton btnRef = createPremiumButton("\uD83D\uDD04 Refresh", cSec, Color.WHITE);
        JButton btnCO = createPremiumButton("\uD83D\uDEAA Check-Out", WARNING, new Color(30, 30, 30));
        bp.add(btnRef);
        bp.add(btnCO);
        panel.add(bp, BorderLayout.SOUTH);

        loadBookings(model);

        btnBook.addActionListener(e -> {
            String gi = tfGI.getText().trim(), ri = tfRI.getText().trim(), ci = tfCI.getText().trim(),
                    co = tfCO.getText().trim(), amt = tfAmt.getText().trim();
            if (gi.isEmpty() || ri.isEmpty() || ci.isEmpty() || amt.isEmpty()) {
                showError("Guest ID, Room ID, Check-In & Amount required!");
                return;
            }
            try (Connection c = DBConnection.getConnection()) {
                PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO bookings(guest_id,room_id,check_in,check_out,total_amount) VALUES(?,?,?,?,?)");
                ps.setInt(1, Integer.parseInt(gi));
                ps.setInt(2, Integer.parseInt(ri));
                ps.setString(3, ci);
                ps.setString(4, co.isEmpty() ? null : co);
                ps.setDouble(5, Double.parseDouble(amt));
                ps.executeUpdate();
                c.prepareStatement("UPDATE rooms SET status='Booked' WHERE room_id=" + ri).executeUpdate();
                showSuccess("Booked!");
                tfGI.setText("");
                tfRI.setText("");
                tfAmt.setText("");
                loadBookings(model);
            } catch (SQLException ex) {
                showError(ex.getMessage());
            }
        });
        btnRef.addActionListener(e -> loadBookings(model));
        btnCO.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                showError("Select booking!");
                return;
            }
            int bid = (int) model.getValueAt(row, 0);
            try (Connection c = DBConnection.getConnection()) {
                ResultSet rs = c.createStatement().executeQuery("SELECT room_id FROM bookings WHERE booking_id=" + bid);
                if (rs.next()) {
                    c.createStatement().executeUpdate(
                            "UPDATE rooms SET status='Available' WHERE room_id=" + rs.getInt(1));
                }
                c.createStatement().executeUpdate("DELETE FROM bookings WHERE booking_id=" + bid);
                showSuccess("Checked out!");
                loadBookings(model);
            } catch (SQLException ex) {
                showError(ex.getMessage());
            }
        });
        return panel;
    }

    private void loadBookings(DefaultTableModel m) {
        m.setRowCount(0);
        try (Connection c = DBConnection.getConnection()) {
            ResultSet rs = c.createStatement().executeQuery(
                    "SELECT b.booking_id,g.name,r.room_number,b.check_in,b.check_out,b.total_amount " +
                            "FROM bookings b JOIN guests g ON b.guest_id=g.guest_id " +
                            "JOIN rooms r ON b.room_id=r.room_id ORDER BY b.booking_id");
            while (rs.next())
                m.addRow(new Object[] { rs.getInt(1), rs.getString(2), rs.getString(3),
                        rs.getString(4), rs.getString(5), rs.getDouble(6) });
        } catch (SQLException e) {
            showError(e.getMessage());
        }
    }

    // ==================== ABOUT PANEL ====================
    private JPanel createAboutPanel() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(cBg);

        JPanel card = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(cCard);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 20, 20));
                g2.dispose();
            }
        };
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setOpaque(false);
        card.setBorder(new EmptyBorder(35, 45, 35, 45));

        JLabel t1 = new JLabel("\uD83C\uDFE8 Hotel Management System");
        t1.setFont(new Font("Segoe UI", Font.BOLD, 22));
        t1.setForeground(cSec);
        t1.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel t2 = new JLabel("Premium Edition \u2022 DBMS Lab Experiment 11");
        t2.setFont(new Font("Segoe UI", Font.BOLD, 14));
        t2.setForeground(cAcc);
        t2.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel t3 = new JLabel("Design Simple GUI and Backend Connectivity");
        t3.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        t3.setForeground(cTextSec);
        t3.setAlignmentX(Component.CENTER_ALIGNMENT);

        JSeparator sep = new JSeparator();
        sep.setMaximumSize(new Dimension(350, 1));
        sep.setForeground(cBorder);

        String html = "<html><center><b>Tech Stack:</b> Java Swing + JDBC + MySQL<br><br>" +
                "<b>Premium Features:</b><br>" +
                "\u2022 Live Dashboard with Statistics<br>" +
                "\u2022 Real-time Search & Filtering<br>" +
                "\u2022 Dark / Light Theme Toggle<br>" +
                "\u2022 Status Badges (Available/Booked)<br>" +
                "\u2022 Gradient Header & Rounded Cards<br>" +
                "\u2022 Room, Guest & Booking Management<br><br>" +
                "<b>Department of Computer Engineering</b><br>DBMS Lab 2114114</center></html>";
        JLabel info = new JLabel(html);
        info.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        info.setForeground(cText);
        info.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel theme = new JLabel("Theme: " + (isDarkMode ? "\uD83C\uDF19 Dark" : "\u2600\uFE0F Light"));
        theme.setFont(new Font("Segoe UI", Font.BOLD, 13));
        theme.setForeground(cAcc);
        theme.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(t1);
        card.add(Box.createVerticalStrut(5));
        card.add(t2);
        card.add(Box.createVerticalStrut(3));
        card.add(t3);
        card.add(Box.createVerticalStrut(18));
        card.add(sep);
        card.add(Box.createVerticalStrut(18));
        card.add(info);
        card.add(Box.createVerticalStrut(15));
        card.add(theme);

        p.add(card);
        return p;
    }

    // ==================== HELPERS ====================

    private void filterTable(DefaultTableModel model, String sql, String[] colNames, String query) {
        model.setRowCount(0);
        try (Connection c = DBConnection.getConnection()) {
            ResultSet rs = c.createStatement().executeQuery(sql);
            while (rs.next()) {
                Object[] row = new Object[colNames.length];
                boolean match = query.isEmpty();
                for (int i = 0; i < colNames.length; i++) {
                    row[i] = rs.getObject(colNames[i]);
                    if (!match && row[i] != null && row[i].toString().toLowerCase().contains(query))
                        match = true;
                }
                if (match)
                    model.addRow(row);
            }
        } catch (SQLException ignored) {
        }
    }

    private JPanel createCardPanel(String title) {
        JPanel card = new JPanel(new BorderLayout(5, 5)) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(cCard);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 14, 14));
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(0, 0, 0, 0),
                BorderFactory.createCompoundBorder(
                        BorderFactory.createTitledBorder(
                                BorderFactory.createEmptyBorder(), " " + title + " ",
                                TitledBorder.LEFT, TitledBorder.TOP,
                                new Font("Segoe UI", Font.BOLD, 13), cSec),
                        new EmptyBorder(5, 12, 10, 12))));
        return card;
    }

    private JButton createPremiumButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color drawColor;
                if (getModel().isPressed()) {
                    drawColor = bg.darker();
                } else if (getModel().isRollover()) {
                    drawColor = bg.brighter();
                } else {
                    drawColor = bg;
                }
                // Fill rounded background
                g2.setColor(drawColor);
                g2.fill(new RoundRectangle2D.Float(1, 1, getWidth() - 2, getHeight() - 2, 12, 12));
                // Border outline for dark mode visibility
                if (isDarkMode) {
                    g2.setColor(new Color(drawColor.getRed(), drawColor.getGreen(), drawColor.getBlue(), 180));
                    g2.setStroke(new BasicStroke(1.5f));
                    g2.draw(new RoundRectangle2D.Float(1, 1, getWidth() - 3, getHeight() - 3, 12, 12));
                }
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setForeground(fg);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setBorder(new EmptyBorder(10, 20, 10, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setOpaque(false);
        return btn;
    }

    private JLabel mkLbl(String t) {
        JLabel l = new JLabel(t);
        l.setFont(new Font("Segoe UI", Font.BOLD, 12));
        l.setForeground(cText);
        return l;
    }

    private JTextField mkField(int cols) {
        JTextField tf = new JTextField(cols);
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setBackground(cInBg);
        tf.setForeground(cText);
        tf.setCaretColor(cText);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(cInBrd), new EmptyBorder(6, 8, 6, 8)));
        return tf;
    }

    private JTable createStyledTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(32);
        table.setBackground(cTblBg);
        table.setForeground(cText);
        table.setSelectionBackground(cTblSel);
        table.setSelectionForeground(cText);
        table.setGridColor(cTblGrid);
        table.setShowGrid(true);
        table.setIntercellSpacing(new Dimension(1, 1));

        JTableHeader h = table.getTableHeader();
        h.setFont(new Font("Segoe UI", Font.BOLD, 13));
        h.setBackground(isDarkMode ? new Color(20, 24, 38) : L_PRIMARY);
        h.setForeground(Color.WHITE);
        h.setReorderingAllowed(false);
        h.setPreferredSize(new Dimension(h.getPreferredSize().width, 36));
        ((DefaultTableCellRenderer) h.getDefaultRenderer()).setHorizontalAlignment(SwingConstants.CENTER);

        DefaultTableCellRenderer r = new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t, Object v,
                    boolean sel, boolean foc, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, v, sel, foc, row, col);
                if (!sel) {
                    c.setBackground(row % 2 == 0 ? cTblBg : cTblAlt);
                    c.setForeground(cText);
                }
                setHorizontalAlignment(SwingConstants.CENTER);
                return c;
            }
        };
        for (int i = 0; i < table.getColumnCount(); i++)
            table.getColumnModel().getColumn(i).setCellRenderer(r);
        return table;
    }

    private void testConnection() {
        try (Connection c = DBConnection.getConnection()) {
            if (c != null && !c.isClosed())
                JOptionPane.showMessageDialog(this,
                        "\u2705 Connected Successfully!\nMySQL @ localhost:3306/hotel_management",
                        "Connection OK", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "\u274C Failed: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showSuccess(String m) {
        JOptionPane.showMessageDialog(this, m, "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showError(String m) {
        JOptionPane.showMessageDialog(this, m, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // ==================== STATUS BADGE RENDERER ====================
    class StatusBadgeRenderer extends DefaultTableCellRenderer {
        public Component getTableCellRendererComponent(JTable t, Object v,
                boolean sel, boolean foc, int row, int col) {
            JLabel lbl = (JLabel) super.getTableCellRendererComponent(t, v, sel, foc, row, col);
            lbl.setHorizontalAlignment(SwingConstants.CENTER);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
            String status = v != null ? v.toString() : "";
            if (!sel) {
                lbl.setBackground(row % 2 == 0 ? cTblBg : cTblAlt);
                if (status.equals("Available")) {
                    lbl.setForeground(SUCCESS);
                    lbl.setText("\u2705 " + status);
                } else if (status.equals("Booked")) {
                    lbl.setForeground(DANGER);
                    lbl.setText("\uD83D\uDD12 " + status);
                } else {
                    lbl.setForeground(cText);
                }
            }
            return lbl;
        }
    }

    // ==================== GRADIENT PANEL ====================
    static class GradientPanel extends JPanel {
        private final Color c1, c2;

        GradientPanel(Color c1, Color c2) {
            this.c1 = c1;
            this.c2 = c2;
            setOpaque(false);
        }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setPaint(new GradientPaint(0, 0, c1, getWidth(), 0, c2));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // ==================== SPLASH SCREEN ====================
    private static void showSplash() {
        JWindow splash = new JWindow();
        JPanel content = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(
                        new GradientPaint(0, 0, new Color(15, 23, 42), getWidth(), getHeight(), new Color(30, 58, 95)));
                g2.fillRect(0, 0, getWidth(), getHeight());
                // Title
                g2.setFont(new Font("Segoe UI", Font.BOLD, 30));
                g2.setColor(Color.WHITE);
                g2.drawString("\uD83C\uDFE8 Hotel Management", 80, 100);
                g2.setFont(new Font("Segoe UI", Font.PLAIN, 16));
                g2.setColor(new Color(148, 180, 220));
                g2.drawString("Premium Edition \u2022 Loading...", 130, 135);
                // Progress bar
                g2.setColor(new Color(0, 150, 136));
                g2.fill(new RoundRectangle2D.Float(60, 170, 330, 6, 6, 6));
                g2.setFont(new Font("Segoe UI", Font.PLAIN, 11));
                g2.setColor(new Color(120, 140, 170));
                g2.drawString("DBMS Lab \u2022 Experiment 11 \u2022 Java Swing + JDBC + MySQL", 60, 205);
                g2.dispose();
            }
        };
        content.setPreferredSize(new Dimension(450, 240));
        splash.setContentPane(content);
        splash.pack();
        splash.setLocationRelativeTo(null);
        splash.setVisible(true);
        try {
            Thread.sleep(1800);
        } catch (InterruptedException ignored) {
        }
        splash.dispose();
    }

    // ==================== MAIN ====================
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        showSplash();

        SwingUtilities.invokeLater(() -> {
            HotelManagement app = new HotelManagement();
            app.setVisible(true);
        });
    }
}
