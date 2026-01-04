package model;

public class Loan {
    public int studentId;
    public int bookId;
    public String dateBorrowed;

    public Loan(int bookId, int studentId, String dateBorrowed) {
        this.bookId = bookId;
        this.studentId = studentId;
        this.dateBorrowed = dateBorrowed;
    }

    public int getBookId() {
        return bookId;
    }
}