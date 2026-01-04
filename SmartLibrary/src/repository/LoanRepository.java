package repository;

import db.Database;
import model.Loan;

import java.sql.*;
import java.util.ArrayList;

public class LoanRepository {
    public boolean isBookBorrowed(int bookId) {
        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM loans WHERE bookId=? AND dateReturned IS NULL")) {
            ps.setInt(1, bookId);
            return ps.executeQuery().next();
        } catch (Exception e) {
            return false;
        }
    }

    public void borrow(Loan loan) {
        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement("INSERT INTO loans(bookId,studentId,dateBorrowed) VALUES(?,?,?)")) {
            ps.setInt(1, loan.bookId);
            ps.setInt(2, loan.studentId);
            ps.setString(3, loan.dateBorrowed);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void returnBook(int bookId, String date) {
        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement("UPDATE loans SET dateReturned=? WHERE bookId=? AND dateReturned IS NULL")) {
            ps.setString(1, date);
            ps.setInt(2, bookId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ArrayList<String> getAll() {
        ArrayList<String> list = new ArrayList<>();
        try (Connection c = Database.connect(); Statement st = c.createStatement(); ResultSet rs = st.executeQuery("SELECT * FROM loans")) {
            while (rs.next()) {
                list.add(rs.getInt("id") + " | Book:" + rs.getInt("bookId") + " | Student:" + rs.getInt("studentId") +
                        " | Borrowed:" + rs.getString("dateBorrowed") + " | Returned:" + rs.getString("dateReturned"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}