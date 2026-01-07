package booking;

import java.util.ArrayList;
import java.util.Scanner;

public class BookingManager {

    private ArrayList<Booking> bookings;
    private Scanner scanner;

    public BookingManager() {
        bookings = FileHandler.readBookings();
        scanner = new Scanner(System.in);
    }

    // Add booking
    public void addBooking() {
        try {
            System.out.print("Enter Booking ID: ");
            int bookingId = scanner.nextInt();

            System.out.print("Enter User ID: ");
            int userId = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Booking Date (YYYY-MM-DD): ");
            String date = scanner.nextLine();

            System.out.print("Enter Status (CONFIRMED/CANCELLED): ");
            String status = scanner.nextLine();

            bookings.add(new Booking(bookingId, userId, date, status));
            FileHandler.writeBookings(bookings);

            System.out.println("Booking added successfully.");
        } catch (Exception e) {
            System.out.println("Invalid input. Please try again.");
            scanner.nextLine();
        }
    }

    // View booking
    public void viewBooking() {
        System.out.print("Enter Booking ID to view: ");
        int id = scanner.nextInt();

        for (Booking booking : bookings) {
            if (booking.getBookingId() == id) {
                System.out.println("Booking ID: " + booking.getBookingId());
                System.out.println("User ID: " + booking.getUserId());
                System.out.println("Date: " + booking.getDate());
                System.out.println("Status: " + booking.getStatus());
                return;
            }
        }
        System.out.println("Booking not found.");
    }

    // Update booking
    public void updateBooking() {
        System.out.print("Enter Booking ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (Booking booking : bookings) {
            if (booking.getBookingId() == id) {
                System.out.print("Enter new date: ");
                booking.setDate(scanner.nextLine());

                System.out.print("Enter new status: ");
                booking.setStatus(scanner.nextLine());

                FileHandler.writeBookings(bookings);
                System.out.println("Booking updated successfully.");
                return;
            }
        }
        System.out.println("Booking not found.");
    }

    // Delete booking
    public void deleteBooking() {
        System.out.print("Enter Booking ID to delete: ");
        int id = scanner.nextInt();

        bookings.removeIf(b -> b.getBookingId() == id);
        FileHandler.writeBookings(bookings);

        System.out.println("Booking deleted successfully.");
    }

    // Evaluate bookings
    public void evaluateBookings() {
        for (Booking booking : bookings) {
            if (booking.getStatus().equalsIgnoreCase("CONFIRMED")) {
                System.out.println("Booking " + booking.getBookingId() + ": Reward applied.");
            } else {
                System.out.println("Booking " + booking.getBookingId() + ": Penalty applied.");
            }
        }
    }
}
