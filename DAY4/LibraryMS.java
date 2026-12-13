package DAY4;

import java.util.Scanner;
import java.util.ArrayList;
// Registration Class
 class Registration {
    void registerUser(Scanner sc) {
        System.out.println("Enter your name:");
        String name = sc.nextLine();

        System.out.println("Enter your email:");
        String email = sc.nextLine();

        System.out.println("Enter your password:");
        String password = sc.nextLine();

        System.out.println("\nRegistration Successful!");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);

        if (password.length() > 0) {
            System.out.println("Password entered successfully!");
        }
    }
}
// Book Class
class Book {
    String bookName;
    boolean issued;
    Book(String name) {
        bookName = name;
        issued = false;
    }
}
// Books Class
class Books {
    ArrayList<Book> bookList = new ArrayList<>();
    // Add Books
    void addBooks(Scanner sc) {
        System.out.println("Enter number of books:");
        int n = sc.nextInt();
        sc.nextLine();
        if (n <= 0) {
            System.out.println("Invalid number!");
        }
        else {
            for (int i = 0; i < n; i++) {
                System.out.println("Enter book name:");
                String name = sc.nextLine();
                Book b = new Book(name);
                bookList.add(b);
            }
            System.out.println("Books added successfully!");
        }
    }
    // View Books
    void viewBooks() {
        if (bookList.size() == 0) {
            System.out.println("No books available!");
        }
        else {
            System.out.println("List of Books:");
            for (int i = 0; i < bookList.size(); i++) {
                Book b = bookList.get(i);
                System.out.println("Book: " + b.bookName);
                if (b.issued == true) {
                    System.out.println("Status: Issued");
                }
                else {
                    System.out.println("Status: Available");
                }
            }
        }
    }
    // Search Books
    void searchBooks(Scanner sc) {
        System.out.println("Enter book name to search:");
        String name = sc.nextLine();
        boolean found = false;
        for (int i = 0; i < bookList.size(); i++) {
            Book b = bookList.get(i);
            if (b.bookName.equals(name)) {
                System.out.println("Book found: " + b.bookName);
                found = true;
            }
        }
        if (found == false) {
            System.out.println("Book not found!");
        }
    }
    // Issue Books
    void issueBooks(Scanner sc) {
        System.out.println("Enter book name to issue:");
        String name = sc.nextLine();
        boolean found = false;
        for (int i = 0; i < bookList.size(); i++) {
            Book b = bookList.get(i);
            if (b.bookName.equals(name)) {
                found = true;
                if (b.issued == false) {
                    b.issued = true;
                    System.out.println("Book issued successfully!");
                }
                else {
                    System.out.println("Book already issued!");
                }
            }
        }
        if (found == false) {
            System.out.println("Book not found!");
        }
    }
    // Return Books
    void returnBooks(Scanner sc) {
        System.out.println("Enter book name to return:");
        String name = sc.nextLine();
        boolean found = false;
        for (int i = 0; i < bookList.size(); i++) {
            Book b = bookList.get(i);
            if (b.bookName.equals(name)) {
                found = true;
                if (b.issued == true) {
                    b.issued = false;
                    System.out.println("Book returned successfully!");
                }
                else {
                    System.out.println("Book was not issued!");
                }
            }
        }
        if (found == false) {
            System.out.println("Book not found!");
        }
    }
    // Delete Books
    void deleteBooks(Scanner sc) {
        System.out.println("Enter book name to delete:");
        String name = sc.nextLine();
        boolean found = false;
        for (int i = 0; i < bookList.size(); i++) {
            Book b = bookList.get(i);
            if (b.bookName.equals(name)) {
                found = true;
                if (b.issued == false) {
                    bookList.remove(i);
                    System.out.println("Book deleted successfully!");
                }
                else {
                    System.out.println("Cannot delete issued book!");
                }
                break;
            }
        }
        if (found == false) {
            System.out.println("Book not found!");
        }
    }
}

// Main Class
public class LibraryMS{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Registration r = new Registration();
        Books books = new Books();

        int choice;

        do {
            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Register User");
            System.out.println("2. Add Books");
            System.out.println("3. View Books");
            System.out.println("4. Search Books");
            System.out.println("5. Issue Books");
            System.out.println("6. Return Books");
            System.out.println("7. Delete Books");
            System.out.println("8. Exit");

            System.out.println("Enter your choice:");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    r.registerUser(sc);
                    break;
                case 2:
                    books.addBooks(sc);
                    break;
                case 3:
                    books.viewBooks();
                    break;
                case 4:
                    books.searchBooks(sc);
                    break;
                case 5:
                    books.issueBooks(sc);
                    break;
                case 6:
                    books.returnBooks(sc);
                    break;
                case 7:
                    books.deleteBooks(sc);
                    break;
                case 8:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 8);
        sc.close();
    }
}
