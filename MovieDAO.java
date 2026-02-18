package com.movie;

import com.movie.Movie;
import java.util.List;

public interface MovieDAO {
    boolean addMovie(Movie movie);
    boolean updateMovie(Movie movie);
    boolean deleteMovie(int id);
    Movie getMovieById(int id);
    List<Movie> getAllMovies();
}
