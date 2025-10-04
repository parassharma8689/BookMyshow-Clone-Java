package service;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import service.BookMyMovieSys;


public class BookMyMovieApp {

    public static void main(String[]args){

        BookMyMovieSys mbs = new BookMyMovieSys();
        Scanner sc =new Scanner(System.in);

        System.out.println("Enter city:");
        String city = sc.next();
        mbs.displayTheaters(city);

        System.out.println("Enter Theater Id and Movie Id:");
        int theatreId = sc.nextInt();
        int movieId =sc.nextInt();
        mbs.displayShows(movieId,theatreId);

        System.out.println("Enter show Id and Number of seats");
        int showId=sc.nextInt();
        List<String> ss = Arrays.asList("A1","A2");
        mbs.bookTicket(1,showId,ss);
    }
}