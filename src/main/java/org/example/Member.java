package org.example;

import java.time.LocalDate;

public class Member {
    private static int memberId = 0;
    private String name;
    private Book issuedBook;
    private LocalDate issuedDate;
    private LocalDate dueDate;

    public Member(String name, Book issuedBook, LocalDate issuedDate, LocalDate dueDate) {
        this.name = name;
        this.issuedBook = issuedBook;
        this.issuedDate = issuedDate;
        this.dueDate = dueDate;
    }
    public Member(String name){
        memberId++;
        this.name = name;
    }

    public Member(){}

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Book getIssuedBook() {
        return issuedBook;
    }

    public void setIssuedBook(Book issuedBook) {
        this.issuedBook = issuedBook;
    }

    public LocalDate getIssuedDate() {
        return issuedDate;
    }

    public void setIssuedDate(LocalDate issuedDate) {
        this.issuedDate = issuedDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}
