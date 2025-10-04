package entity;

import java.util.List;

public class Booking {

    int bookingID;
    int userId;
    int showID;
    List<String> seatBooked;
    double totalPrice;

    public Booking(int bookingID, int userId, int showID, List<String> seatBooked, double totalPrice) {
        this.bookingID = bookingID;
        this.userId = userId;
        this.showID = showID;
        this.seatBooked = seatBooked;
        this.totalPrice = totalPrice;
    }

    public int getBookingID() {
        return bookingID;
    }

    public void setBookingID(int bookingID) {
        this.bookingID = bookingID;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getShowID() {
        return showID;
    }

    public void setShowID(int showID) {
        this.showID = showID;
    }

    public List<String> getSeatBooked() {
        return seatBooked;
    }

    public void setSeatBooked(List<String> seatBooked) {
        this.seatBooked = seatBooked;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
}
