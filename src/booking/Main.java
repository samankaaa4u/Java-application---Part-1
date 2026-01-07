package booking;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        BookingManager manager = new BookingManager();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Booking Management System ---");
            System.out.println("1. Add Booking");
            System.out.println("2. View Booking");
            System.out.println("3. Update Booking");
            System.out.println("4. Delete Booking");
            System.out.println("5. Evaluate Bookings");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> manager.addBooking();
                case 2 -> manager.viewBooking();
                case 3 -> manager.updateBooking();
                case 4 -> manager.deleteBooking();
                case 5 -> manager.evaluateBookings();
                case 6 -> System.out.println("Exiting system...");
                default -> System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);

        scanner.close();
    }
}
