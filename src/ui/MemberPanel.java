package ui;

import dao.MemberDAO;
import model.Member;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MemberPanel extends JFrame {

    private MemberDAO memberDAO = new MemberDAO();
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtName, txtEmail, txtPhone, txtSearch;

    public MemberPanel() {
        setTitle("👥 Manage Members");
        setSize(800, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(new Color(240, 255, 245));

        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        formPanel.setBackground(new Color(240, 255, 245));
        formPanel.setBorder(BorderFactory.createTitledBorder("📝 Register New Member"));

        txtName   = new JTextField(); txtName.setToolTipText("Member Name");
        txtEmail  = new JTextField(); txtEmail.setToolTipText("Email Address");
        txtPhone  = new JTextField(); txtPhone.setToolTipText("Phone Number");
        txtSearch = new JTextField(); txtSearch.setToolTipText("Search by name...");

        formPanel.add(new JLabel("Name:"));   formPanel.add(txtName);
        formPanel.add(new JLabel("Email:"));  formPanel.add(txtEmail);
        formPanel.add(new JLabel("Phone:"));  formPanel.add(txtPhone);
        formPanel.add(new JLabel("Search:")); formPanel.add(txtSearch);

        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout());
        btnPanel.setBackground(new Color(240, 255, 245));

        JButton btnAdd    = new JButton("➕ Register");
        JButton btnDelete = new JButton("🗑️ Delete");
        JButton btnSearch = new JButton("🔍 Search");
        JButton btnRefresh= new JButton("🔄 Refresh");

        styleButton(btnAdd,    new Color(46, 204, 113));
        styleButton(btnDelete, new Color(231, 76, 60));
        styleButton(btnSearch, new Color(230, 126, 34));
        styleButton(btnRefresh,new Color(127, 140, 141));

        btnPanel.add(btnAdd); btnPanel.add(btnDelete);
        btnPanel.add(btnSearch); btnPanel.add(btnRefresh);

        // Table
        String[] columns = {"ID", "Name", "Email", "Phone", "Membership Date"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(39, 174, 96));
        table.getTableHeader().setForeground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(table);

        JPanel topSection = new JPanel(new BorderLayout());
        topSection.setBackground(new Color(240, 255, 245));
        topSection.add(formPanel, BorderLayout.CENTER);
        topSection.add(btnPanel, BorderLayout.SOUTH);

        mainPanel.add(topSection, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        add(mainPanel);

        loadMembers();

        btnAdd.addActionListener(e -> {
            String name  = txtName.getText().trim();
            String email = txtEmail.getText().trim();
            String phone = txtPhone.getText().trim();
            if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields are required!");
                return;
            }
            Member m = new Member(name, email, phone);
            if (memberDAO.addMember(m)) {
                JOptionPane.showMessageDialog(this, "✅ Member registered!");
                clearFields(); loadMembers();
            }
        });

        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) { JOptionPane.showMessageDialog(this, "Select a member!"); return; }
            int id = (int) tableModel.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "Delete this member?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (memberDAO.deleteMember(id))
                    JOptionPane.showMessageDialog(this, "✅ Member deleted!");
                loadMembers();
            }
        });

        btnSearch.addActionListener(e -> {
            String keyword = txtSearch.getText().trim();
            if (keyword.isEmpty()) { loadMembers(); return; }
            List<Member> results = memberDAO.searchMemberByName(keyword);
            tableModel.setRowCount(0);
            for (Member mem : results)
                tableModel.addRow(new Object[]{mem.getMemberId(), mem.getName(),
                    mem.getEmail(), mem.getPhone(), mem.getMembershipDate()});
        });

        btnRefresh.addActionListener(e -> { clearFields(); loadMembers(); });
    }

    private void loadMembers() {
        tableModel.setRowCount(0);
        for (Member m : memberDAO.getAllMembers())
            tableModel.addRow(new Object[]{m.getMemberId(), m.getName(),
                m.getEmail(), m.getPhone(), m.getMembershipDate()});
    }

    private void clearFields() {
        txtName.setText(""); txtEmail.setText(""); txtPhone.setText(""); txtSearch.setText("");
    }

    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
