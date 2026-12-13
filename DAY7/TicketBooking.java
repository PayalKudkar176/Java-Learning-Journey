package DAY7;
import java.util.Scanner;

class TicketBookingSystem {
    boolean seats[] = new boolean[5];
    synchronized void bookTicket(String name, int seat) {
    int count = 0;
// Count booked seats
    for (int i = 0; i < 5; i++) {
        if (seats[i] == true) {
             count++;
        }
    }
// Check whether all tickets are booked
    if (count == 5) {
        System.out.println("Sorry " + name + ", all tickets are booked!");
    }
// Check valid seat number
    else if (seat < 1 || seat > 5) {
        System.out.println("Invalid seat number!");
     }
// Book available seat
    else if (seats[seat - 1] == false) {
        seats[seat - 1] = true;
        System.out.println(name + " booked seat " + seat + " successfully!");
    }
// If seat is already booked
    else {
        System.out.println("Seat " + seat + " is already booked!");
         System.out.println("Please try another seat.");
    }
  }
}

class Customer extends Thread {
    TicketBookingSystem booking;
    String name;
    int seat;
    Customer(TicketBookingSystem booking, String name, int seat) {
    this.booking = booking;
    this.name = name;
    this.seat = seat;
    }
    public void run() {
    booking.bookTicket(name, seat);
    }
}

public class TicketBooking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TicketBookingSystem booking = new TicketBookingSystem();
        System.out.println("===== TICKET BOOKING SYSTEM =====");
        System.out.print("Enter number of customers: ");
        int n = sc.nextInt();
        Customer customers[] = new Customer[n];
// Take customer details
        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter customer name: ");
            String name = sc.next();
            System.out.print("Enter seat number (1-5): ");
            int seat = sc.nextInt();
            customers[i] = new Customer(booking, name, seat);
        }
// Start customer threads
        for (int i = 0; i < n; i++) {
            customers[i].start();
        }
// Wait for all customers to finish
        for (int i = 0; i < n; i++) {
            try {
                customers[i].join();
            }
            catch (InterruptedException e) {
                System.out.println(e);
            }
        }
        System.out.println("\n===== BOOKING COMPLETED =====");
        sc.close();
    }
}
