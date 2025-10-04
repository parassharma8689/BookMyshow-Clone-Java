package entity;

public class Seat {

    int seatID;
    int showID;
    String seatNumber;
    boolean isBooked;

    public Seat(int seatID, int showID, String seatNumber, boolean isBooked) {
        this.seatID = seatID;
        this.showID = showID;
        this.seatNumber = seatNumber;
        this.isBooked = isBooked;
    }

    public int getSeatID() {
        return seatID;
    }

    public void setSeatID(int seatID) {
        this.seatID = seatID;
    }

    public int getShowID() {
        return showID;
    }

    public void setShowID(int showID) {
        this.showID = showID;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setBooked(boolean booked) {
        isBooked = booked;
    }
}
