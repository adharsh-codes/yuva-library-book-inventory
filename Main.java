import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Book> books = new ArrayList<Book>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println(" Library Book Inventory Program");
        System.out.println("===================================");

        int choice = 0;

        while (choice != 5) {

            System.out.println();
            System.out.println("1. Add a book");
            System.out.println("2. List all books");
            System.out.println("3. Update a book");
            System.out.println("4. Delete a book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            String input = scanner.nextLine();

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number between 1 and 5.");
                continue;
            }

            if (choice == 1) {
                addBook();
            } else if (choice == 2) {
                listBooks();
            } else if (choice == 3) {
                updateBook();
            } else if (choice == 4) {
                deleteBook();
            } else if (choice == 5) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Please enter a number between 1 and 5.");
            }
        }

        scanner.close();
    }

    static void addBook() {
        System.out.println("--- Add a New Book ---");

        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).isbn.equals(isbn)) {
                System.out.println("A book with this ISBN already exists. Book not added.");
                return;
            }
        }

        System.out.print("Enter Title: ");
        String title = scanner.nextLine();

        System.out.print("Enter Author: ");
        String author = scanner.nextLine();

        int year = readYear();

        Book newBook = new Book(isbn, title, author, year);
        books.add(newBook);

        System.out.println("Book added successfully!");
    }

    static void listBooks() {
        System.out.println("--- All Books ---");

        if (books.size() == 0) {
            System.out.println("No books in the library yet.");
            return;
        }

        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
    }

    static void updateBook() {
        System.out.println("--- Update a Book ---");

        if (books.size() == 0) {
            System.out.println("No books to update yet.");
            return;
        }

        System.out.print("Enter the ISBN of the book you want to update: ");
        String isbn = scanner.nextLine();

        Book bookToUpdate = null;

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).isbn.equals(isbn)) {
                bookToUpdate = books.get(i);
                break;
            }
        }

        if (bookToUpdate == null) {
            System.out.println("No book found with that ISBN.");
            return;
        }

        System.out.println("Current details: " + bookToUpdate);

        System.out.print("Enter new Title: ");
        String newTitle = scanner.nextLine();

        System.out.print("Enter new Author: ");
        String newAuthor = scanner.nextLine();

        int newYear = readYear();

        bookToUpdate.title = newTitle;
        bookToUpdate.author = newAuthor;
        bookToUpdate.year = newYear;

        System.out.println("Book updated successfully!");
    }

    static void deleteBook() {
        System.out.println("--- Delete a Book ---");

        if (books.size() == 0) {
            System.out.println("No books to delete yet.");
            return;
        }

        System.out.print("Enter the ISBN of the book you want to delete: ");
        String isbn = scanner.nextLine();

        Book bookToDelete = null;

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).isbn.equals(isbn)) {
                bookToDelete = books.get(i);
                break;
            }
        }

        if (bookToDelete == null) {
            System.out.println("No book found with that ISBN.");
            return;
        }

        books.remove(bookToDelete);
        System.out.println("Book deleted successfully!");
    }

    static int readYear() {
        while (true) {
            System.out.print("Enter Publication Year: ");
            String input = scanner.nextLine();

            try {
                int year = Integer.parseInt(input);
                return year;
            } catch (NumberFormatException e) {
                System.out.println("That is not a valid number. Try again.");
            }
        }
    }
}