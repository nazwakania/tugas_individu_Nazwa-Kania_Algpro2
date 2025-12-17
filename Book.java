/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugasindividu_algo;

/**
 *
 * @author Nazwa Kania
 */

public class Book {
    private String title;
    private String author;
    private String isbn;
    
    public Book(String title, String author, String isbn){
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }
    
    // Getter dan Setter (Enkapsulasi)
    public String getTitle() {
        return title;
    }
    
    public String getAuthor(){
        return author;
    } 
    
    public String getIsbn(){
        return isbn;
    }
    
    // Metode Display Dasar (untuk di-override)
    public void display(){
        // Metode induk untuk Polymorphism
        System.out.println(" === Detail Buku === ");
        System.out.println("Judul   : " + title);
        System.out.println("Penulis : " + author);
        System.out.println("Isbn    : " + isbn);
    }
}
