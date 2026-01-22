package main;

import java.util.ArrayList;

public class Library {
    static ArrayList<Book> books = new ArrayList<Book>();
        
    public static void addBook(Book book) {
        books.add(book);
    }

    public static ArrayList<Book> getBooks() {
        return books;        
    }

    public static void listBooks() {
        int i = 0;
        for (Book book : books) {
            book.displayInfo();
            if (book instanceof FictionBook) {
                System.out.println("Kirjan kategoria: Fiktiokirja");
            } else if (book instanceof NonFictionBook) {
                System.out.println("Kirjan kategoria: Tietokirja");
            }
            i += book.copies;
        }
        System.out.println("Kirjojen määrä kirjastossa on: " + i);
    }
}