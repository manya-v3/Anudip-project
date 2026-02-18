package com.movie;

import com.movie.Movie;
import com.movie.MovieService;

import java.util.Scanner;

public class MovieApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MovieService service = new MovieService();

        while (true) {
            System.out.println("\n==== MOVIE LIBRARY ====");
            System.out.println("1. Add Movie");
            System.out.println("2. Update Movie");
            System.out.println("3. Delete Movie");
            System.out.println("4. View All Movies");
            System.out.println("5. View Movie By ID");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Genre: ");
                    String genre = sc.nextLine();
                    System.out.print("Rating: ");
                    double rating = sc.nextDouble();
                    System.out.print("Release Year: ");
                    int year = sc.nextInt();
                    service.addMovie(new Movie(title, genre, rating, year));
                    break;

                case 2:
                    System.out.print("Movie ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Title: ");
                    String utitle = sc.nextLine();
                    System.out.print("New Genre: ");
                    String ugenre = sc.nextLine();
                    System.out.print("New Rating: ");
                    double urating = sc.nextDouble();
                    System.out.print("New Release Year: ");
                    int uyear = sc.nextInt();
                    service.updateMovie(new Movie(uid, utitle, ugenre, urating, uyear));
                    break;

                case 3:
                    System.out.print("Movie ID: ");
                    service.deleteMovie(sc.nextInt());
                    break;

                case 4:
                    service.viewAllMovies();
                    break;

                case 5:
                    System.out.print("Movie ID: ");
                    service.viewMovieById(sc.nextInt());
                    break;

                case 6:
                    System.out.println("Goodbye 🎬");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
