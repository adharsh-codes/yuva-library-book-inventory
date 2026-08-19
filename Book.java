public class Book {

    String isbn;
    String title;
    String author;
    int year;

    public Book(String isbn, String title, String author, int year) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String toString() {
        return "ISBN: " + isbn + ", Title: " + title + ", Author: " + author + ", Year: " + year;
    }
}