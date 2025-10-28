package com.example.addfragment;

public class Song {
    private String title;
    private String author;
    private String publisher;
    private String publishDate;

    // Empty constructor required for Firestore
    public Song() {}

    public Song(String title, String author, String publisher, String publishDate) {
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.publishDate = publishDate;
    }

    // Getters and setters
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getPublisher() { return publisher; }
    public String getPublishDate() { return publishDate; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setPublisher(String publisher) { this.publisher = publisher; }
    public void setPublishDate(String publishDate) { this.publishDate = publishDate; }
}
