package edu.oop; // Do not remove

// implement your solution below
public class Book{
    // Creaating the attributes
    private String title;
    private String author;
    private int pages;

    // Creaating the consstructor
    public Book(String title, String author, int pages){
        this.title = title;
        this.author = author;
        this.pages = pages;

    }

    //Creating the getters
    public String getTitle() {
        return this.title;
    }

    public String getAuthor() {
        return this.author;
    }

    public int getPages() {
        return this.pages;
    }

    //Creating the displayer.
    public void displayDetails(){
        System.out.println("Title: " + this.title);
        System.out.println("Author: " + this.author);
        System.out.println("Pages: "+ this.pages);
    }
}