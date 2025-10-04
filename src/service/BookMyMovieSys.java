package service;

import config.DataBaseConfig;

import java.sql.*;
import java.util.List;
import java.util.Scanner;

public class BookMyMovieSys {

    Scanner sc = new Scanner(System.in);

    public String displayMovies() {
        StringBuilder result = new StringBuilder();
        try (Connection con = DataBaseConfig.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM moviess")) {

            System.out.println("--------------- Available Movies ---------------");
            while (rs.next()) {
                int movieId = rs.getInt("movie_id");
                String title = rs.getString("title");
                String genre = rs.getString("genre");
                String language = rs.getString("lang");

                result.append(movieId)
                        .append(" . ")
                        .append(title)
                        .append(" . ")
                        .append(genre)
                        .append(" . ")
                        .append(language)
                        .append("\n");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result.toString();
    }

    public String displayTheaters(String city) {
        String query = "SELECT * FROM theatres WHERE city = ?";
        StringBuilder result = new StringBuilder();

        try (Connection con = DataBaseConfig.getConnection();
             PreparedStatement pstmt = con.prepareStatement(query)) {

            pstmt.setString(1, city);
            ResultSet rs = pstmt.executeQuery();

            result.append("Theaters in ").append(city).append(":\n");
            while (rs.next()) {
                result.append(rs.getInt("theater_id"))
                        .append(". ")
                        .append(rs.getString("name"))
                        .append("\n");
            }

        } catch (SQLException e) {
            result.append("Error fetching theaters: ").append(e.getMessage());
        }

        return result.toString();
    }

    public String displayShows(int movieId, int theaterId) {
        String query = "SELECT * FROM shows WHERE movie_id = ? AND theater_id = ?";
        StringBuilder result = new StringBuilder();

        try (Connection con = DataBaseConfig.getConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setInt(1, movieId);
            stmt.setInt(2, theaterId);
            ResultSet rs = stmt.executeQuery();

            result.append("Available Shows:\n");
            boolean found = false;
            while (rs.next()) {
                found = true;
                result.append(rs.getInt("show_id"))
                        .append(". ")
                        .append(rs.getString("timing"))
                        .append(" - Seats Available: ")
                        .append(rs.getString("available_seat"))
                        .append("\n");
            }

            if (!found) {
                result.append("No shows found for this movie in the selected theater.\n");
            }

        } catch (SQLException e) {
            result.append("Error fetching shows: ").append(e.getMessage()).append("\n");
        }

        return result.toString();
    }


   public String bookTicket(int userId, int showId, List<String> selectedSeats) {
        String selectQuery = "SELECT * FROM seat WHERE seat_number = ? AND show_id = ?";
        String updateQuery = "UPDATE seat SET is_booked = TRUE WHERE seat_number = ? AND show_id = ?";
        String isAvailable="";

        try (Connection con = DataBaseConfig.getConnection()) {
            con.setAutoCommit(false); // Start transaction

            boolean alreadyBookedSeat = false;

            // Check if any seat is already booked
            for (String seat : selectedSeats) {
                try (PreparedStatement stmt = con.prepareStatement(selectQuery)) {
                    stmt.setString(1, seat);
                    stmt.setInt(2, showId);
                    try (ResultSet rs = stmt.executeQuery()) {
                        if (rs.next() && rs.getBoolean("is_booked")) {
                            alreadyBookedSeat = true;
                            System.out.println("Seat " + seat + " is already booked. Choose another seat.");
                            isAvailable="Seat " + seat + " is already booked. Choose another seat.";

                        }
                    }
                }
            }

            if (alreadyBookedSeat) {
                System.out.println("Booking Failed! Some seats are already booked.");
                con.rollback();
                return isAvailable ;
            }

            // Proceed with booking
            for (String seat : selectedSeats) {
                try (PreparedStatement stmt = con.prepareStatement(updateQuery)) {
                    stmt.setString(1, seat);
                    stmt.setInt(2, showId);
                    stmt.executeUpdate();
                }
            }

            con.commit(); // Commit transaction
            System.out.println("Booking Successful!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "Seat booked ";
    }

}