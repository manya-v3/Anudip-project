package com.movie;

import com.movie.MovieDAO;
import com.movie.MovieDAOImpl;
import com.movie.Movie;

import java.util.List;

public class MovieService {

    MovieDAO dao = new MovieDAOImpl();

    public void addMovie(Movie movie) {
        System.out.println(dao.addMovie(movie)
                ? "Movie added successfully!"
                : "Failed to add movie");
    }

    public void updateMovie(Movie movie) {
        System.out.println(dao.updateMovie(movie)
                ? "Movie updated successfully!"
                : "Movie not found");
    }

    public void deleteMovie(int id) {
        System.out.println(dao.deleteMovie(id)
                ? "Movie deleted successfully!"
                : "Movie not found");
    }

    public void viewMovieById(int id) {
        Movie m = dao.getMovieById(id);
        if (m != null) {
            System.out.println(m.getId() + " | " + m.getTitle() + " | " +
                    m.getGenre() + " | " + m.getRating() + " | " + m.getReleaseYear());
        } else {
            System.out.println("Movie not found");
        }
    }

    public void viewAllMovies() {
        List<Movie> movies = dao.getAllMovies();
        System.out.println("\nID | TITLE | GENRE | RATING | YEAR");
        for (Movie m : movies) {
            System.out.println(m.getId() + " | " + m.getTitle() + " | " +
                    m.getGenre() + " | " + m.getRating() + " | " + m.getReleaseYear());
        }
    }
}
