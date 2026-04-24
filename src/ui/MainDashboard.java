package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainDashboard extends JFrame {

    public MainDashboard() {
        setTitle("📚 Library Management System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(25, 42, 86));

        // Title Label
        JLabel titleLabel = new JLabel("📚 Library Management System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(30, 0, 10, 0));

        JLabel subtitleLabel = new JLabel("Admin Dashboard", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(180, 200, 255));
        subtitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));

        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(new Color(25, 42, 86));
        titlePanel.add(titleLabel, BorderLayout.NORTH);
        titlePanel.add(subtitleLabel, BorderLayout.SOUTH);

        // Button Panel
        JPanel buttonPanel = new JPanel(new GridLayout(2, 3, 20, 20));
        buttonPanel.setBackground(new Color(25, 42, 86));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 60, 20, 60));

        // Buttons
        JButton btnBooks     = createMenuButton("📖 Manage Books",     new Color(52, 152, 219));
        JButton btnMembers   = createMenuButton("👥 Manage Members",   new Color(46, 204, 113));
        JButton btnIssue     = createMenuButton("📤 Issue Book",       new Color(230, 126, 34));
        JButton btnReturn    = createMenuButton("📥 Return Book",      new Color(155, 89, 182));
        JButton btnOverdue   = createMenuButton("⚠️ Overdue Books",    new Color(231, 76, 60));
        JButton btnExit      = createMenuButton("🚪 Exit",             new Color(127, 140, 141));

        buttonPanel.add(btnBooks);
        buttonPanel.add(btnMembers);
        buttonPanel.add(btnIssue);
        buttonPanel.add(btnReturn);
        buttonPanel.add(btnOverdue);
        buttonPanel.add(btnExit);

        // Footer
        JLabel footer = new JLabel("Library Management System v1.0 | Developed by Prateek Yadav", SwingConstants.CENTER);
        footer.setFont(new Font("Arial", Font.ITALIC, 11));
        footer.setForeground(new Color(150, 170, 210));
        footer.setBorder(BorderFactory.createEmptyBorder(10, 0, 15, 0));

        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        mainPanel.add(footer, BorderLayout.SOUTH);

        add(mainPanel);

        // Button Actions
        btnBooks.addActionListener(e -> new BookPanel().setVisible(true));
        btnMembers.addActionListener(e -> new MemberPanel().setVisible(true));
        btnIssue.addActionListener(e -> new IssuePanel().setVisible(true));
        btnReturn.addActionListener(e -> new ReturnPanel().setVisible(true));
        btnOverdue.addActionListener(e -> new OverduePanel().setVisible(true));
        btnExit.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to exit?", "Exit", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    private JButton createMenuButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(160, 70));

        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.darker());
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
        return button;
    }
}
