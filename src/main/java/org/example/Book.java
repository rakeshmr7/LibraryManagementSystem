package org.example;

public class Book {
    private static int bookId = 0;
    private String title;
    private String author;
    private String issuedStatus;

    public Book(String title, String author, String issuedStatus) {
        bookId++;
        this.title = title;
        this.author = author;
        this.issuedStatus = issuedStatus;
    }

    public Book(){}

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

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIssuedStatus() {
        return issuedStatus;
    }

    public void setIssuedStatus(String issuedStatus) {
        this.issuedStatus = issuedStatus;
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", issuedStatus='" + issuedStatus + '\'' +
                '}';
    }
}
