package repository;

import db.Database;
import model.Book;

import java.sql.*;
import java.util.ArrayList;

public class BookRepository {
    public void add(Book book) {
        String sql = "INSERT INTO books(title,author,year) VALUES(?,?,?)";
        try (Connection c = Database.connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getYear());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Book> getAll() {
        ArrayList<Book> list = new ArrayList<>();
        try (Connection c = Database.connect(); Statement st = c.createStatement(); ResultSet rs = st.executeQuery("SELECT * FROM books")) {
            while (rs.next()) {
                list.add(new Book(rs.getInt("id"), rs.getString("title"), rs.getString("author"), rs.getInt("year")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}