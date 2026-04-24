package ui;

import dao.BookDAO;
import model.Book;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BookPanel extends JFrame {

    private BookDAO bookDAO = new BookDAO();
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtTitle, txtAuthor, txtCategory, txtCopies, txtSearch;

    public BookPanel() {
        setTitle("📖 Manage Books");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(new Color(240, 245, 255));

        // ---- TOP: FORM PANEL ----
        JPanel formPanel = new JPanel(new GridLayout(3, 4, 10, 10));
        formPanel.setBackground(new Color(240, 245, 255));
        formPanel.setBorder(BorderFactory.createTitledBorder("📝 Add / Update Book"));

        txtTitle    = new JTextField(); txtTitle.setToolTipText("Book Title");
        txtAuthor   = new JTextField(); txtAuthor.setToolTipText("Author Name");
        txtCategory = new JTextField(); txtCategory.setToolTipText("Category");
        txtCopies   = new JTextField(); txtCopies.setToolTipText("Total Copies");
        txtSearch   = new JTextField(); txtSearch.setToolTipText("Search by title...");

        formPanel.add(new JLabel("Title:")); formPanel.add(txtTitle);
        formPanel.add(new JLabel("Author:")); formPanel.add(txtAuthor);
        formPanel.add(new JLabel("Category:")); formPanel.add(txtCategory);
        formPanel.add(new JLabel("Total Copies:")); formPanel.add(txtCopies);
        formPanel.add(new JLabel("Search:")); formPanel.add(txtSearch);

        // ---- BUTTONS ----
        JPanel btnPanel = new JPanel(new FlowLayout());
        btnPanel.setBackground(new Color(240, 245, 255));

        JButton btnAdd    = new JButton("➕ Add Book");
        JButton btnUpdate = new JButton("✏️ Update");
        JButton btnDelete = new JButton("🗑️ Delete");
        JButton btnSearch = new JButton("🔍 Search");
        JButton btnRefresh= new JButton("🔄 Refresh");

        styleButton(btnAdd,    new Color(46, 204, 113));
        styleButton(btnUpdate, new Color(52, 152, 219));
        styleButton(btnDelete, new Color(231, 76, 60));
        styleButton(btnSearch, new Color(230, 126, 34));
        styleButton(btnRefresh,new Color(127, 140, 141));

        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnSearch);
        btnPanel.add(btnRefresh);

        // ---- TABLE ----
        String[] columns = {"ID", "Title", "Author", "Category", "Total", "Available"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(52, 73, 94));
        table.getTableHeader().setForeground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(table);

        JPanel topSection = new JPanel(new BorderLayout());
        topSection.setBackground(new Color(240, 245, 255));
        topSection.add(formPanel, BorderLayout.CENTER);
        topSection.add(btnPanel, BorderLayout.SOUTH);

        mainPanel.add(topSection, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        add(mainPanel);

        loadBooks();

        // ---- ACTIONS ----
        btnAdd.addActionListener(e -> {
            try {
                String title    = txtTitle.getText().trim();
                String author   = txtAuthor.getText().trim();
                String category = txtCategory.getText().trim();
                int copies      = Integer.parseInt(txtCopies.getText().trim());

                if (title.isEmpty() || author.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Title and Author are required!");
                    return;
                }
                Book book = new Book(title, author, category, copies);
                if (bookDAO.addBook(book)) {
                    JOptionPane.showMessageDialog(this, "✅ Book added successfully!");
                    clearFields();
                    loadBooks();
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Failed to add book.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "⚠️ Copies must be a number!");
            }
        });

        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) { JOptionPane.showMessageDialog(this, "Please select a book!"); return; }
            int id = (int) tableModel.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "Delete this book?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (bookDAO.deleteBook(id)) {
                    JOptionPane.showMessageDialog(this, "✅ Book deleted!");
                    loadBooks();
                }
            }
        });

        btnSearch.addActionListener(e -> {
            String keyword = txtSearch.getText().trim();
            if (keyword.isEmpty()) { loadBooks(); return; }
            List<Book> results = bookDAO.searchBookByTitle(keyword);
            tableModel.setRowCount(0);
            for (Book b : results) {
                tableModel.addRow(new Object[]{b.getBookId(), b.getTitle(), b.getAuthor(),
                    b.getCategory(), b.getTotalCopies(), b.getAvailableCopies()});
            }
        });

        btnRefresh.addActionListener(e -> { clearFields(); loadBooks(); });

        // Auto-fill form on row click
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int row = table.getSelectedRow();
                txtTitle.setText((String) tableModel.getValueAt(row, 1));
                txtAuthor.setText((String) tableModel.getValueAt(row, 2));
                txtCategory.setText((String) tableModel.getValueAt(row, 3));
                txtCopies.setText(String.valueOf(tableModel.getValueAt(row, 4)));
            }
        });

        btnUpdate.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) { JOptionPane.showMessageDialog(this, "Please select a book!"); return; }
            try {
                int id = (int) tableModel.getValueAt(row, 0);
                Book book = new Book(id, txtTitle.getText(), txtAuthor.getText(),
                    txtCategory.getText(), Integer.parseInt(txtCopies.getText()), 0);
                if (bookDAO.updateBook(book)) {
                    JOptionPane.showMessageDialog(this, "✅ Book updated!");
                    clearFields(); loadBooks();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "⚠️ Copies must be a number!");
            }
        });
    }

    private void loadBooks() {
        tableModel.setRowCount(0);
        List<Book> books = bookDAO.getAllBooks();
        for (Book b : books) {
            tableModel.addRow(new Object[]{b.getBookId(), b.getTitle(), b.getAuthor(),
                b.getCategory(), b.getTotalCopies(), b.getAvailableCopies()});
        }
    }

    private void clearFields() {
        txtTitle.setText(""); txtAuthor.setText("");
        txtCategory.setText(""); txtCopies.setText(""); txtSearch.setText("");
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
