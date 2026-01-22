package main;

public class FictionBook extends Book implements Borrowable{
    int borrowed = 0;
    
    public FictionBook(String title, String author, int page_count, int copies_num) {
        this.title = title;
        this.author = author;
        this.pages = page_count;
        this.copies = copies_num;
    }

    @Override
    public String categorize() {
        return "Fiktiokirja";
    }

    @Override
    public void borrow() {
        if (this.copies > 0) {
            this.copies -= 1;
            borrowed += 1;
            System.out.println("Kirja " + this.title + " on nyt lainattu.");
        } else {
            System.out.println("Kirjaa " + this.title + " ei enään ole lainattavissa!");
        }
    }

    @Override
    public void returnBook() {
        if (borrowed > 0) {
            this.copies += 1;
            borrowed -= 1;
            System.out.println("Kirja " + this.title + " on palautettu.");
        } else {
            System.out.println("Kirja " + this.title + " ei ole lainassa.");
        }
    }
}
