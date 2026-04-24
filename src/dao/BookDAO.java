package dao;

import db.DatabaseConnection;
import model.Book;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// DAO Pattern - Separates database logic from UI
public class BookDAO {

    private Connection connection;

    public BookDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    // CREATE - Add new book
    public boolean addBook(Book book) {
        String query = "INSERT INTO books (title, author, category, total_copies, available_copies) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getCategory());
            ps.setInt(4, book.getTotalCopies());
            ps.setInt(5, book.getAvailableCopies());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error adding book: " + e.getMessage());
            return false;
        }
    }

    // READ - Get all books
    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        String query = "SELECT * FROM books";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                Book book = new Book(
                    rs.getInt("book_id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("category"),
                    rs.getInt("total_copies"),
                    rs.getInt("available_copies")
                );
                books.add(book);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error fetching books: " + e.getMessage());
        }
        return books;
    }

    // READ - Search book by title
    public List<Book> searchBookByTitle(String title) {
        List<Book> books = new ArrayList<>();
        String query = "SELECT * FROM books WHERE title LIKE ?";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, "%" + title + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                books.add(new Book(
                    rs.getInt("book_id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("category"),
                    rs.getInt("total_copies"),
                    rs.getInt("available_copies")
                ));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error searching book: " + e.getMessage());
        }
        return books;
    }

    // UPDATE - Update book details
    public boolean updateBook(Book book) {
        String query = "UPDATE books SET title=?, author=?, category=?, total_copies=? WHERE book_id=?";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getCategory());
            ps.setInt(4, book.getTotalCopies());
            ps.setInt(5, book.getBookId());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error updating book: " + e.getMessage());
            return false;
        }
    }

    // DELETE - Delete a book
    public boolean deleteBook(int bookId) {
        String query = "DELETE FROM books WHERE book_id=?";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, bookId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error deleting book: " + e.getMessage());
            return false;
        }
    }

    // UPDATE - Reduce available copies when book is issued
    public boolean issueBook(int bookId) {
        String query = "UPDATE books SET available_copies = available_copies - 1 WHERE book_id=? AND available_copies > 0";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, bookId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error issuing book: " + e.getMessage());
            return false;
        }
    }

    // UPDATE - Increase available copies when book is returned
    public boolean returnBook(int bookId) {
        String query = "UPDATE books SET available_copies = available_copies + 1 WHERE book_id=? AND available_copies < total_copies";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, bookId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error returning book: " + e.getMessage());
            return false;
        }
    }
}
