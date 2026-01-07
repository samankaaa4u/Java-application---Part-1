package booking;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

public class FileHandler {

    private static final String FILE_NAME = "bookings.txt";

    // Read bookings from file
    public static ArrayList<Booking> readBookings() {
        ArrayList<Booking> bookings = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                int bookingId = Integer.parseInt(data[0]);
                int userId = Integer.parseInt(data[1]);
                String date = data[2];
                String status = data[3];

                bookings.add(new Booking(bookingId, userId, date, status));
            }

        } catch (Exception e) {
            System.out.println("File not found or error reading file.");
        }

        return bookings;
    }

    // Write bookings to file
    public static void writeBookings(ArrayList<Booking> bookings) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Booking b : bookings) {
                bw.write(b.toString());
                bw.newLine();
            }

        } catch (Exception e) {
            System.out.println("Error writing to file.");
        }
    }
}
