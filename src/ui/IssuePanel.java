package ui;

import dao.BookDAO;
import dao.IssueDAO;

import javax.swing.*;
import java.awt.*;

public class IssuePanel extends JFrame {

    private IssueDAO issueDAO = new IssueDAO();
    private BookDAO bookDAO   = new BookDAO();
    private JTextField txtMemberId, txtBookId;

    public IssuePanel() {
        setTitle("📤 Issue Book");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 2, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        panel.setBackground(new Color(255, 245, 235));

        txtMemberId = new JTextField();
        txtBookId   = new JTextField();

        panel.add(new JLabel("📋 Enter Member ID:")); panel.add(txtMemberId);
        panel.add(new JLabel("📖 Enter Book ID:"));   panel.add(txtBookId);
        panel.add(new JLabel("")); panel.add(new JLabel(""));

        JButton btnIssue  = new JButton("📤 Issue Book");
        JButton btnCancel = new JButton("❌ Cancel");

        styleButton(btnIssue,  new Color(230, 126, 34));
        styleButton(btnCancel, new Color(127, 140, 141));

        panel.add(btnIssue); panel.add(btnCancel);

        JLabel noteLabel = new JLabel("* Due date will be set to 14 days from today", SwingConstants.CENTER);
        noteLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        noteLabel.setForeground(Color.GRAY);

        add(panel, BorderLayout.CENTER);
        add(noteLabel, BorderLayout.SOUTH);

        btnIssue.addActionListener(e -> {
            try {
                int memberId = Integer.parseInt(txtMemberId.getText().trim());
                int bookId   = Integer.parseInt(txtBookId.getText().trim());

                // First reduce available copies
                boolean bookUpdated = bookDAO.issueBook(bookId);
                if (!bookUpdated) {
                    JOptionPane.showMessageDialog(this, "❌ Book not available or invalid Book ID!");
                    return;
                }

                // Then record the issue
                boolean issued = issueDAO.issueBook(memberId, bookId);
                if (issued) {
                    JOptionPane.showMessageDialog(this, "✅ Book issued successfully!\nDue date: 14 days from today.");
                    txtMemberId.setText(""); txtBookId.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Failed to issue book. Check Member ID.");
                    bookDAO.returnBook(bookId); // Rollback
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "⚠️ Please enter valid numeric IDs!");
            }
        });

        btnCancel.addActionListener(e -> dispose());
    }

    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
