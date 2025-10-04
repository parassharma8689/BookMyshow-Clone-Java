package entity;

public class Show {

    int ShowID;
    int MovieID;
    int TheaterID;
    String Timing;
    int availableSeats;

    public Show(int showID, int movieID, int theaterID, String timing, int availableSeats) {
        ShowID = showID;
        MovieID = movieID;
        TheaterID = theaterID;
        Timing = timing;
        this.availableSeats = availableSeats;
    }

    public int getShowID() {
        return ShowID;
    }

    public void setShowID(int showID) {
        ShowID = showID;
    }

    public int getMovieID() {
        return MovieID;
    }

    public void setMovieID(int movieID) {
        MovieID = movieID;
    }

    public int getTheaterID() {
        return TheaterID;
    }

    public void setTheaterID(int theaterID) {
        TheaterID = theaterID;
    }

    public String getTiming() {
        return Timing;
    }

    public void setTiming(String timing) {
        Timing = timing;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
}
