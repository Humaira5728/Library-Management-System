package com.library.models;

import java.sql.Date;

public class BorrowedBook {
    private int id;
    private int studentId;
    private String username;    // NEW
    private int bookId;
    private String bookTitle;   // NEW
    private Date issueDate;
    private Date returnDate;
    private Date dueDate;
    private String borrowId;


    public BorrowedBook() {}

    public BorrowedBook(int id, int studentId, String username, int bookId, String bookTitle, Date issueDate) {
        this.id = id;
        this.studentId = studentId;
        this.username = username;
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.issueDate = issueDate;
    }

    // Existing Getters & Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public int getStudentId() {
        return studentId;
    }
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getBookId() {
        return bookId;
    }
    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public Date getIssueDate() {
        return issueDate;
    }
    public void setIssueDate(Date issueDate) {
        this.issueDate = issueDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }
    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    // NEW Getters & Setters
    public String getBookTitle() {
        return bookTitle;
    }
    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public Date getDueDate() {
        return dueDate;
    }
    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }
    public String getBorrowId() { return borrowId; }
    public void setBorrowId(String borrowId) { this.borrowId = borrowId; }

}
