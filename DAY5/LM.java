package DAY5;

import java.util.Scanner;
// Custom Exception 1
class BookNotFoundException extends Exception {
    BookNotFoundException(String msg) {
        super(msg);
    }
}
// Custom Exception 2
class BookAlreadyIssuedException extends Exception {
    BookAlreadyIssuedException(String msg) {
        super(msg);
    }
}
// Custom Exception 3
class BookNotAvailableException extends Exception {
    BookNotAvailableException(String msg) {
        super(msg);
    }
}
// Custom Exception 4
class InvalidBookIDException extends Exception {
    InvalidBookIDException(String msg) {
        super(msg);
    }
}
// LibraryM Class
class LibraryM {
    int bookID = 101;
    String bookName = "Java Programming";
    boolean issued = false;
    int availableBooks = 1;

    void issueBook(int id)
            throws BookNotFoundException,
                   BookAlreadyIssuedException,
                   BookNotAvailableException,
                   InvalidBookIDException {

        if (id <= 0) {
            throw new InvalidBookIDException("Invalid Book ID!");
        }

        if (id != bookID) {
            throw new BookNotFoundException("Book Not Found!");
        }

        if (issued) {
            throw new BookAlreadyIssuedException("Book Already Issued!");
        }

        if (availableBooks == 0) {
            throw new BookNotAvailableException("Book Not Available!");
        }
        issued = true;
        availableBooks--;
        System.out.println("Book Issued Successfully!");
        System.out.println("Book Name: " + bookName);
    }
}
// Main Class
public class LM{

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        LibraryM lib = new LibraryM();

        System.out.println("===== LIBRARY MANAGEMENT SYSTEM =====");
        System.out.println("Book ID: 101");
        System.out.println("Book Name: Java Programming");

        System.out.print("Enter Book ID to issue: ");
        int id = sc.nextInt();

        try {
            lib.issueBook(id);
        }
        catch (InvalidBookIDException e) {
            System.out.println(e.getMessage());
        }
        catch (BookNotFoundException e) {
            System.out.println(e.getMessage());
        }
        catch (BookAlreadyIssuedException e) {
            System.out.println(e.getMessage());
        }
        catch (BookNotAvailableException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}

