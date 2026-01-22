package main;

public class NonFictionBook extends Book{

    public NonFictionBook(String title, String author, int page_count, int copies_num) {
        this.title = title;
        this.author = author;
        this.pages = page_count;
        this.copies = copies_num;
    }

    @Override
    public String categorize() {
        return "Tietokirja";
    }
}
