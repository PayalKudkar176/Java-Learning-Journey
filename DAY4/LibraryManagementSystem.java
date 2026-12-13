package DAY4;

import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;

// 1. Registration Class
class Registration {

    private String name;
    private String email;
    private String password;

    void registerUser(Scanner sc) {

        System.out.println("\nEnter your name:");
        name = sc.nextLine();

        System.out.println("Enter your email:");
        email = sc.nextLine();

        System.out.println("Enter your password:");
        password = sc.nextLine();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            System.out.println("All fields are required!");
            return;
        }

        System.out.println("\nUser registered successfully!");
        System.out.println("Welcome " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Password length: " + getPassword().length());
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}

// 2. Book Class
class Book {

    private String bookName;
    private boolean issued;
    private LocalDate dueDate;

    Book(String bookName) {
        this.bookName = bookName;
        this.issued = false;
        this.dueDate = null;
    }

    public String getBookName() {
        return bookName;
    }

    public boolean isIssued() {
        return issued;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void issueBook() {
        issued = true;
        dueDate = LocalDate.now().plusDays(7);
    }

    public void returnBook() {
        issued = false;
        dueDate = null;
    }
}

// 3. Library Class
class Library {

    private ArrayList<Book> books = new ArrayList<>();

    // Add Books
    void addBooks(Scanner sc) {

        System.out.println("\nEnter number of books to add:");
        int n = sc.nextInt();
        sc.nextLine();

        if (n <= 0) {
            System.out.println("Invalid number of books!");
            return;
        }

        for (int i = 0; i < n; i++) {

            System.out.println("Enter book name " + (i + 1) + ":");
            String name = sc.nextLine();

            books.add(new Book(name));
        }

        System.out.println("Books added successfully!");
    }

    // View Books
    void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("\nNo books available!");
            return;
        }

        System.out.println("\n========== BOOK LIST ==========");

        for (Book b : books) {

            System.out.println("Book Name: " + b.getBookName());

            if (b.isIssued()) {
                System.out.println("Status: Issued");
            } else {
                System.out.println("Status: Available");
            }

            System.out.println("--------------------------");
        }
    }

    // Search Books
    void searchBooks(Scanner sc) {

        System.out.println("\nEnter book name to search:");
        String name = sc.nextLine();

        Book book = findBook(name);

        if (book != null) {
            System.out.println("Book found: " + book.getBookName());
            System.out.println("Status: " +
                    (book.isIssued() ? "Issued" : "Available"));
        } else {
            System.out.println("Book not found!");
        }
    }

    // Issue Books
    void issueBooks(Scanner sc) {

        System.out.println("\nEnter book name to issue:");
        String name = sc.nextLine();

        Book book = findBook(name);

        if (book == null) {
            System.out.println("Book not found!");
        }
        else if (book.isIssued()) {
            System.out.println("Book is already issued!");
        }
        else {
            book.issueBook();

            System.out.println("Book issued successfully!");
            System.out.println("Due Date: " + book.getDueDate());
        }
    }

    // Return Books
    void returnBooks(Scanner sc) {

        System.out.println("\nEnter book name to return:");
        String name = sc.nextLine();

        Book book = findBook(name);

        if (book == null) {
            System.out.println("Book not found!");
        }
        else if (!book.isIssued()) {
            System.out.println("This book was not issued!");
        }
        else {
            book.returnBook();
            System.out.println("Book returned successfully!");
        }
    }

    // Delete Books
    void deleteBooks(Scanner sc) {

        System.out.println("\nEnter book name to delete:");
        String name = sc.nextLine();

        Book book = findBook(name);

        if (book == null) {
            System.out.println("Book not found!");
        }
        else if (book.isIssued()) {
            System.out.println("Cannot delete an issued book!");
        }
        else {
            books.remove(book);
            System.out.println("Book deleted successfully!");
        }
    }

    // Due Date
    void dueDate(Scanner sc) {

        System.out.println("\nEnter book name:");
        String name = sc.nextLine();

        Book book = findBook(name);

        if (book == null) {
            System.out.println("Book not found!");
        }
        else if (!book.isIssued()) {
            System.out.println("This book is not issued!");
        }
        else {
            System.out.println("Book Name: " + book.getBookName());
            System.out.println("Due Date: " + book.getDueDate());
        }
    }

    // Common Search Method
    private Book findBook(String name) {

        for (Book b : books) {

            if (b.getBookName().equalsIgnoreCase(name)) {
                return b;
            }
        }

        return null;
    }
}

// 4. Main Class
public class LibraryManagementSystem {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        Registration registration = new Registration();
        Library library = new Library();

        int choice;

        System.out.println("Welcome to Library Management System");

        do {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Register User");
            System.out.println("2. Add Books");
            System.out.println("3. View Books");
            System.out.println("4. Search Book");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Delete Book");
            System.out.println("8. Check Due Date");
            System.out.println("9. Exit");

            System.out.println("\nEnter your choice:");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    registration.registerUser(sc);
                    break;

                case 2:
                    library.addBooks(sc);
                    break;

                case 3:
                    library.viewBooks();
                    break;

                case 4:
                    library.searchBooks(sc);
                    break;

                case 5:
                    library.issueBooks(sc);
                    break;

                case 6:
                    library.returnBooks(sc);
                    break;

                case 7:
                    library.deleteBooks(sc);
                    break;

                case 8:
                    library.dueDate(sc);
                    break;

                case 9:
                    System.out.println("Thank you for using Library Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 9);

        sc.close();
    }
}
