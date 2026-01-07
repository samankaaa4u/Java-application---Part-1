package booking;

public class Booking {

    private int bookingId;
    private int userId;
    private String date;
    private String status;

    public Booking(int bookingId, int userId, String date, String status) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.date = date;
        this.status = status;
    }

    public int getBookingId() {
        return bookingId;
    }

    public int getUserId() {
        return userId;
    }

    public String getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return bookingId + "," + userId + "," + date + "," + status;
    }
}
