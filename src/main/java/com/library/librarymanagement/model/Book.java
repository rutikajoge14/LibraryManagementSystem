package com.library.librarymanagement.model;


public class Book {

    private int bookId;
    private String title;
    private String genre;
    private String author;
    private double price;
    private int numOfPages;

    public Book() {
    }

    public Book(int bookId, String title, String genre, String author, double price, int numOfPages) {
        this.bookId = bookId;
        this.title = title;
        this.genre = genre;
        this.author = author;
        this.price = price;
        this.numOfPages = numOfPages;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getNumOfPages() {
        return numOfPages;
    }

    public void setNumOfPages(int numOfPages) {
        this.numOfPages = numOfPages;
    }
}
