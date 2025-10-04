package gui;

import service.BookMyMovieSys;

import javax.swing.*;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;


 class BookMyMovieApp extends JFrame {

    BookMyMovieSys service = new BookMyMovieSys();

    JTextArea outputTextArea;
    JTextField cityField, movieIdField, theaterIdField, showIdField, numSeatsField, seatsField;
    String isAvailable="";

     BookMyMovieApp() {
        setTitle("BookMyMovie System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Fullscreen

        BackgroundPanel bgPanel = new BackgroundPanel("D:\\mca\\java\\Bookmyshow-Clone\\src\\images\\background.jpeg");
        bgPanel.setLayout(null);
        setContentPane(bgPanel);

        // Movies Button
        JButton moviesButton = new JButton("Movies");
        moviesButton.setBounds(10, 10, 100, 40);
        bgPanel.add(moviesButton);
        moviesButton.addActionListener(e -> outputTextArea.setText(service.displayMovies()));


        JLabel cityLabel = createLabel("ENTER CITY:", 150, 200);
        cityField = createTextField(350, 200);

        JLabel movieIdLabel = createLabel("MOVIE ID:", 150, 250);
        movieIdField = createTextField(350, 250);

        JLabel theaterIdLabel = createLabel("THEATRE ID:", 750, 200);
        theaterIdField = createTextField(950, 200);

        JLabel showIdLabel = createLabel("SHOW ID:", 750, 250);
        showIdField = createTextField(950, 250);

        JLabel numSeatsLabel = createLabel("NUMBER OF SEATS:", 150, 300);
        numSeatsField = createTextField(350, 300);

        JLabel seatsLabel = createLabel("ENTER SEATS:", 750, 300);
        seatsField = createTextField(950, 300);

        // Add all to background panel
        for (Component comp : new Component[]{
                cityLabel, cityField, movieIdLabel, movieIdField,
                theaterIdLabel, theaterIdField, showIdLabel, showIdField,
                numSeatsLabel, numSeatsField, seatsLabel, seatsField
        }) {
            bgPanel.add(comp);
        }


        JButton showTheatersButton = new JButton("SHOW THEATRES");
        showTheatersButton.setBounds(400, 400, 150, 40);
        bgPanel.add(showTheatersButton);

        JButton showShowsButton = new JButton("SHOW SHOWS");
        showShowsButton.setBounds(600, 400, 150, 40);
        bgPanel.add(showShowsButton);

        JButton bookButton = new JButton("BOOK TICKET");
        bookButton.setBounds(800, 400, 150, 40);
        bgPanel.add(bookButton);

         JButton RefreshbookButton = new JButton("REFRESH");
         RefreshbookButton.setBounds(1000, 400, 150, 40);
         bgPanel.add(RefreshbookButton);


        outputTextArea = new JTextArea();
        outputTextArea.setFont(new Font("Monospaced", Font.PLAIN, 25));
        outputTextArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputTextArea);
        scrollPane.setBounds(150, 500, 1200, 300);
        bgPanel.add(scrollPane);


        showTheatersButton.addActionListener(e -> {
            String city = cityField.getText().trim();
            if (!city.isEmpty()) {
                outputTextArea.setText(service.displayTheaters(city));
            } else {
                JOptionPane.showMessageDialog(this, "Please enter a city.");
            }
        });

        showShowsButton.addActionListener(e -> {
            try {
                int movieId = Integer.parseInt(movieIdField.getText().trim());
                int theaterId = Integer.parseInt(theaterIdField.getText().trim());
                outputTextArea.setText(service.displayShows(movieId, theaterId));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid Movie ID or Theater ID.");
            }
        });

         bookButton.addActionListener(e -> {
             try {
                 String city = cityField.getText().trim();
                 int movieId = Integer.parseInt(movieIdField.getText().trim());
                 int theaterId = Integer.parseInt(theaterIdField.getText().trim());
                 int showId = Integer.parseInt(showIdField.getText().trim());
                 int numSeats = Integer.parseInt(numSeatsField.getText().trim());
                 List<String> selectedSeats = Arrays.asList(seatsField.getText().trim().split(","));
                 selectedSeats.replaceAll(String::trim);

                 isAvailable = service.bookTicket(1, showId, selectedSeats);
                 outputTextArea.setText(isAvailable);


                 String receipt = " 🎟Ticket Booking Receipt\n\n"
                         + "City: " + city + "\n"
                         + "Movie ID: " + movieId + "\n"
                         + "Theater ID: " + theaterId + "\n"
                         + "Show ID: " + showId + "\n"
                         + "Number of Seats: " + numSeats + "\n"
                         + "Selected Seats: " + String.join(", ", selectedSeats) + "\n\n"
                         + "Booking Status: " + isAvailable;

                 // Show receipt dialog
                 JOptionPane.showMessageDialog(this, receipt, "Booking Receipt", JOptionPane.INFORMATION_MESSAGE);

             } catch (NumberFormatException ex) {
                 JOptionPane.showMessageDialog(this, "Please enter valid numbers for Movie ID, Theater ID, Show ID, and Number of Seats.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
             }
         });



         RefreshbookButton.addActionListener(e -> {
             cityField.setText("");
             movieIdField.setText("");
             theaterIdField.setText("");
             showIdField.setText("");
             numSeatsField.setText("");
             seatsField.setText("");
             outputTextArea.setText("");

         });




         setVisible(true);
    }



    private JLabel createLabel(String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 250, 30);
        label.setFont(new Font("Serif", Font.BOLD, 18));
        label.setForeground(Color.WHITE);
        return label;
    }

    private JTextField createTextField(int x, int y) {
        JTextField field = new JTextField();
        field.setBounds(x, y, 250, 30);
        return field;
    }


    static class BackgroundPanel extends JPanel {
        private final Image backgroundImage;

        public BackgroundPanel(String imagePath) {
            Image tempImage = null;
            try {
                tempImage = ImageIO.read(new File(imagePath));
            } catch (IOException e) {
                System.err.println("Failed to load background image.");
            }
            backgroundImage = tempImage;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BookMyMovieApp::new);
    }
}
