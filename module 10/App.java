package main;

import java.util.Scanner;
import java.util.ArrayList;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        boolean exit = false;
        while (!exit) {
            System.out.println(
                "1) Lisää kirja\r\n" + 
                "2) Listaa kirjat\r\n" + 
                "3) Lainaa fiktiokirja\r\n" + 
                "4) Palauta fiktiokirja\r\n" + 
                "0) Lopeta ohjelma");

            String stringchoice = sc.nextLine();
            int intChoise = Integer.parseInt(stringchoice);
            
            switch (intChoise) {
                case 1:
                    System.out.println("Minkä kirjan haluat lisätä kirjastoon? 1) Fiktiokirja, 2) Tietokirja");
                    String bookChoiseString = sc.nextLine();
                    int bookChoiseInt = Integer.parseInt(bookChoiseString);

                    System.out.println("Anna kirjan nimi:");
                    String title = sc.nextLine();
                    System.out.println("Anna kirjailijan nimi:");
                    String writer = sc.nextLine();
                    System.out.println("Anna sivumäärä:");
                    String pageCountString = sc.nextLine();
                    int pageCountInt = Integer.parseInt(pageCountString);
                    System.out.println("Anna kirjojen määrä:");
                    String copiesString = sc.nextLine();
                    int copiesInt = Integer.parseInt(copiesString);

                    
                    Book newBook;
                    switch (bookChoiseInt) {
                        case 1:
                            newBook = new FictionBook(title, writer, pageCountInt, copiesInt);
                            Library.addBook(newBook);
                            System.out.println("Kirja lisätty kirjastoon!");
                            break;
                        case 2:
                            newBook = new NonFictionBook(title, writer, pageCountInt, copiesInt);
                            Library.addBook(newBook);
                            System.out.println("Kirja lisätty kirjastoon!");
                            break;
                        default:
                            System.out.println("Virheellinen valinta.");
                            break;
                    }

                    break;
                case 2:
                    Library.listBooks();
                    break;
                case 3:
                    System.out.println("Anna lainattavan kirjan nimi:");
                    String borrowTitle = sc.nextLine();
                    ArrayList<Book> books = Library.getBooks();
                    boolean notFoundBook = true;
                    for (Book book : books) {
                        if (book.title.equals(borrowTitle) && book instanceof FictionBook) {
                            Book rightBook = book;
                            FictionBook fictionBook = (FictionBook)rightBook;
                            fictionBook.borrow();
                            notFoundBook = false;
                            break;
                        }
                    }
                    if (notFoundBook) {
                        System.out.println("Kirjaa ei löytynyt tai sitä ei voi lainata.");
                    }
                    break;
                case 4:
                    System.out.println("Anna palautettavan kirjan nimi:");
                    String returnedTitle = sc.nextLine();
                    ArrayList<Book> books2 = Library.getBooks();
                    boolean notFoundBook2 = true;
                    for (Book book : books2) {
                        if (book.title.equals(returnedTitle) && book instanceof FictionBook) {
                            Book rightBook = book;
                            FictionBook fictionBook = (FictionBook)rightBook;
                            fictionBook.returnBook();
                            notFoundBook2 = false;
                            break;
                        }
                    }
                    if (notFoundBook2) {
                        System.out.println("Kirjaa ei löytynyt tai sitä ei voi palauttaa.");
                    }
                    break;
                case 0:
                    exit = true;
                    break;
                default:
                    System.out.println("Syöte oli väärä");
                    break;
            }
        }

        sc.close();
        System.out.println("Kiitos ohjelman käytöstä.");
    }

}

