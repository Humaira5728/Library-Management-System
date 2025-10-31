package com.library.models;

public class Book {
	private int id;
    private String title;
    private String author;
    private String status;
    private int quantity;
    private String subjectId;
    private int serialNumber;


    public Book() {}

    public Book(int id, String title, String author, String status) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.status = status;
    }
    public int getId() {
    	return id;
    	}
    public void setId(int id) {
    	this.id = id;
    	}

    public String getTitle() {
    	return title;
    	}
    public void setTitle(String title) {
    	this.title = title;
    	}

    public String getAuthor() {
    	return author;
    	}
    public void setAuthor(String author) {
    	this.author = author;
    	}

    public String getStatus() {
    	return status;
    	}
    public void setStatus(String status) {
    	this.status = status;
    	}
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public String getSubjectId() {
        return subjectId;
    }
    public void setSubjectId(String subjectId) {
        this.subjectId = subjectId;
    }

    public int getSerialNumber() {
        return serialNumber;
    }
    public void setSerialNumber(int serialNumber) {
        this.serialNumber = serialNumber;
    }



}
