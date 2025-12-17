/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tugasindividu_algo;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Nazwa Kania
 */
public class Main {
    public static void main(String[] args) {
        
        // Demonstrasi Polimorfisme menggunakan tipe Interface Borrowable
        List<Borrowable> items = new ArrayList<>();
        
        items.add(new DigitalBook("OOP Java Guide", "Budi Santoso", "978-602-123", 5.5f));
        items.add(new PrintedBook("Filosofi Teras", "Henry M.", "978-602-456", 2018, 0.4f));
        items.add(new DigitalBook("Clean Code", "Robert C. Martin", "978-013-123", 10.2f));

        System.out.println("==== DAFTAR PEMINJAMAN ====");
        
        // Polimorfisme Aksi: borrow()
        for (Borrowable item : items) {
            item.borrow();
        }

        System.out.println("\n==== TAMPILKAN DETAIL ====");
        
        // Polimorfisme Display: display()
        for (Borrowable item : items) {
            // Casting aman karena kita tahu semua item adalah Book
            ((Book) item).display(); 
            System.out.println("--------------------------------");
        }
        
        System.out.println("\n==== DEMO PENGEMBALIAN ====");
         for (Borrowable item : items) {
            item.returnItem();
        }
    }
}
