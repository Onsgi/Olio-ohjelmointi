package main;

public abstract class Book {
    String title;
    String author;
    int pages;
    int copies;

    public abstract String categorize();

    public void displayInfo(){
        System.out.println("Nimi: " + title + ", Kirjailija: " + author + ", Sivut: " + pages + ", Määrä: " + copies);
    }
}
