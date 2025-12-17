/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugasindividu_algo;

/**
 *
 * @author Nazwa Kania
 */

public class PrintedBook extends Book implements Borrowable {
    private int firstPrintYear;
    private float weight;       

    public PrintedBook(String title, String author, String isbn, int year, float weight) {
        super(title, author, isbn);
        this.firstPrintYear = year;
        this.weight = weight;
    }

    // Polimorfisme: Override Display
    @Override
    public void display() {
        super.display(); 
        System.out.println("Tahun Cetak: " + firstPrintYear);
        System.out.println("Berat      : " + weight + " kg (Shelf Location)");
    }

    // Implementasi Interface Borrowable
    @Override
    public void borrow() {
        System.out.println("PrintedBook: " + getTitle() + " sedang diambil dari rak fisik (Borrowed).");
    }

    @Override
    public void returnItem() {
        System.out.println("PrintedBook: " + getTitle() + " dikembalikan ke meja pustakawan (Returned).");
    }
}
