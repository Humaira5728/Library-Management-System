package com.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.library.models.Book;
import com.library.util.DBUtil;

public class BookDAO {

    // ✅ Add Book with Quantity
    public boolean addBook(Book book) {
        boolean rowInserted = false;
        String sql = "INSERT INTO books (title, author, status, quantity) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, book.getTitle());
            stmt.setString(2, book.getAuthor());
            stmt.setString(3, book.getStatus());
            stmt.setInt(4, book.getQuantity()); // NEW quantity field

            int rows = stmt.executeUpdate();
            rowInserted = rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return rowInserted;
    }

   
    
    
    public List<Book> getAllBooks() {
        List<Book> bookList = new ArrayList<>();
        String sql = "select * from books";

        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Book book = new Book();
                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));
                book.setStatus(rs.getString("status"));
                book.setQuantity(rs.getInt("quantity"));  
                bookList.add(book);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bookList;
    }



    
    
    

    public List<Book> searchBooks(String query) {
        List<Book> list = new ArrayList<>();
        String sql = "SELECT * FROM books WHERE title LIKE ? OR author LIKE ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String q = "%" + query + "%";
            ps.setString(1, q);
            ps.setString(2, q);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Book b = new Book();
                b.setId(rs.getInt("id"));
                b.setTitle(rs.getString("title"));
                b.setAuthor(rs.getString("author"));
                b.setStatus(rs.getString("status"));
                b.setQuantity(rs.getInt("quantity"));
                list.add(b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }


    
    
    
    

    // ✅ Reduce quantity when borrowed
    public boolean reduceQuantity(int bookId) {
        String sql = "UPDATE books SET quantity = quantity - 1 WHERE id = ? AND quantity > 0";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, bookId);
            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ✅ Increase quantity when returned
    public boolean increaseQuantity(int bookId) {
        String sql = "UPDATE books SET quantity = quantity + 1 WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, bookId);
            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ✅ Update status if quantity = 0 or > 0
    public void updateStatusBasedOnQuantity(int bookId) {
        String sql = "UPDATE books SET status = CASE WHEN quantity = 0 THEN 'borrowed' ELSE 'available' END WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, bookId);
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ Delete book
    public boolean deleteBook(int id) {
        boolean deleted = false;
        String sql = "DELETE FROM books WHERE id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            deleted = rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return deleted;
    }
}
