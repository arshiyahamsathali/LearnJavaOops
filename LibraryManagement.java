import java.util.*;

class Book {
    String name;
    String author;

    public Book(String name, String author) {
        this.name = name;
        this.author = author;
    }
}

public class LibraryManagement {

    ArrayList<Book> books = new ArrayList<>();

    public void addBook(String name, String author) {
        Book b = new Book(name, author);
        books.add(b);
        System.out.println("Book Added Successfully!");
    }

    public void displayBooks() {
        for (Book bo : books) {
            System.out.println(bo.name + " by " + bo.author);
        }
    }

    public static void main(String[] args) {
        LibraryManagement lm = new LibraryManagement();
        lm.addBook("Arsh", "Java");
        lm.addBook("Shofi", "Web Dev");
        lm.displayBooks();
    }
}
