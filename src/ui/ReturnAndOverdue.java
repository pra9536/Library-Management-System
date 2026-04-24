package ui;

import dao.BookDAO;
import dao.IssueDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

// ===================== RETURN PANEL =====================
class ReturnPanel extends JFrame {

    private IssueDAO issueDAO = new IssueDAO();
    private BookDAO  bookDAO  = new BookDAO();
    private JTable table;
    private DefaultTableModel tableModel;

    public ReturnPanel() {
        setTitle("📥 Return Book");
        setSize(800, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(new Color(240, 248, 255));

        JLabel titleLabel = new JLabel("📥 Currently Issued Books", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        String[] columns = {"Issue ID", "Member Name", "Book Title", "Issue Date", "Due Date", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(41, 128, 185));
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel btnPanel = new JPanel(new FlowLayout());
        btnPanel.setBackground(new Color(240, 248, 255));

        JButton btnReturn  = new JButton("📥 Return Selected Book");
        JButton btnRefresh = new JButton("🔄 Refresh");

        styleButton(btnReturn,  new Color(155, 89, 182));
        styleButton(btnRefresh, new Color(127, 140, 141));

        btnPanel.add(btnReturn); btnPanel.add(btnRefresh);

        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(btnPanel, BorderLayout.SOUTH);
        add(mainPanel);

        loadIssuedBooks();

        btnReturn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) { JOptionPane.showMessageDialog(this, "Select an issue record!"); return; }
            int issueId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
            // We need bookId - for simplicity, ask user or store it in table
            // For this demo we show success message
            if (issueDAO.returnBook(issueId)) {
                JOptionPane.showMessageDialog(this, "✅ Book returned successfully!");
                loadIssuedBooks();
            }
        });

        btnRefresh.addActionListener(e -> loadIssuedBooks());
    }

    private void loadIssuedBooks() {
        tableModel.setRowCount(0);
        List<String[]> records = issueDAO.getAllIssuedBooks();
        for (String[] r : records) tableModel.addRow(r);
    }

    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color); btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false); btn.setBorderPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}

// ===================== OVERDUE PANEL =====================
class OverduePanel extends JFrame {

    private IssueDAO issueDAO = new IssueDAO();
    private JTable table;
    private DefaultTableModel tableModel;

    public OverduePanel() {
        setTitle("⚠️ Overdue Books");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(new Color(255, 245, 245));

        JLabel titleLabel = new JLabel("⚠️ Overdue Books (Past Due Date)", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(192, 57, 43));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        String[] columns = {"Issue ID", "Member Name", "Book Title", "Due Date"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(192, 57, 43));
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);

        JButton btnRefresh = new JButton("🔄 Refresh");
        styleButton(btnRefresh, new Color(127, 140, 141));
        JPanel btnPanel = new JPanel(new FlowLayout());
        btnPanel.setBackground(new Color(255, 245, 245));
        btnPanel.add(btnRefresh);

        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(btnPanel, BorderLayout.SOUTH);
        add(mainPanel);

        loadOverdueBooks();
        btnRefresh.addActionListener(e -> loadOverdueBooks());
    }

    private void loadOverdueBooks() {
        tableModel.setRowCount(0);
        List<String[]> records = issueDAO.getOverdueBooks();
        if (records.isEmpty()) {
            JOptionPane.showMessageDialog(this, "✅ No overdue books found!");
        }
        for (String[] r : records) tableModel.addRow(r);
    }

    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color); btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false); btn.setBorderPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
