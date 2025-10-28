package com.example.labweek8;

public class Book {
    long id;
    String title;
    String author;
    String genre;
    int year;

    public Book() {}

    public Book(long id, String title, String author, String genre, int year) {
        this.id = id; this.title = title; this.author = author; this.genre = genre; this.year = year;
    }

    public Book(String title, String author, String genre, int year) {
        this(0, title, author, genre, year);
    }
}

