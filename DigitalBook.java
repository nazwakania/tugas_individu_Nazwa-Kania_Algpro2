/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugasindividu_algo;

/**
 *
 * @author Nazwa Kania
 */

public class DigitalBook extends Book implements Borrowable {
    private float fileSize; 

    public DigitalBook(String title, String author, String isbn, float fileSize) {
        super(title, author, isbn); 
        this.fileSize = fileSize;
    }

    // Polimorfisme: Override Display
    @Override
    public void display() {
        super.display(); 
        System.out.println("Ukuran File: " + fileSize + " MB (Download Link)"); // Sesuai permintaan slide
    }

    // Implementasi Interface Borrowable
    @Override
    public void borrow() {
        System.out.println("DigitalBook: " + getTitle() + " sedang diunduh (Borrowed).");
    }

    @Override
    public void returnItem() {
        System.out.println("DigitalBook: " + getTitle() + " telah dihapus (Returned).");
    }
}
