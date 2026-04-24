package dao;

import db.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IssueDAO {

    private Connection connection;

    public IssueDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    // Issue a book to a member
    public boolean issueBook(int memberId, int bookId) {
        String query = "INSERT INTO issued_books (member_id, book_id, issue_date, due_date) VALUES (?, ?, CURDATE(), DATE_ADD(CURDATE(), INTERVAL 14 DAY))";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, memberId);
            ps.setInt(2, bookId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error issuing book: " + e.getMessage());
            return false;
        }
    }

    // Return a book
    public boolean returnBook(int issueId) {
        String query = "UPDATE issued_books SET return_date=CURDATE(), status='returned' WHERE issue_id=?";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, issueId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error returning book: " + e.getMessage());
            return false;
        }
    }

    // Get all issued books (active)
    public List<String[]> getAllIssuedBooks() {
        List<String[]> records = new ArrayList<>();
        String query = "SELECT i.issue_id, m.name, b.title, i.issue_date, i.due_date, i.status " +
                       "FROM issued_books i " +
                       "JOIN members m ON i.member_id = m.member_id " +
                       "JOIN books b ON i.book_id = b.book_id " +
                       "WHERE i.status = 'issued'";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                records.add(new String[]{
                    String.valueOf(rs.getInt("issue_id")),
                    rs.getString("name"),
                    rs.getString("title"),
                    rs.getString("issue_date"),
                    rs.getString("due_date"),
                    rs.getString("status")
                });
            }
        } catch (SQLException e) {
            System.out.println("❌ Error fetching issued books: " + e.getMessage());
        }
        return records;
    }

    // Get overdue books
    public List<String[]> getOverdueBooks() {
        List<String[]> records = new ArrayList<>();
        String query = "SELECT i.issue_id, m.name, b.title, i.due_date " +
                       "FROM issued_books i " +
                       "JOIN members m ON i.member_id = m.member_id " +
                       "JOIN books b ON i.book_id = b.book_id " +
                       "WHERE i.status = 'issued' AND i.due_date < CURDATE()";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                records.add(new String[]{
                    String.valueOf(rs.getInt("issue_id")),
                    rs.getString("name"),
                    rs.getString("title"),
                    rs.getString("due_date")
                });
            }
        } catch (SQLException e) {
            System.out.println("❌ Error fetching overdue books: " + e.getMessage());
        }
        return records;
    }
}
