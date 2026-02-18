package com.movie;

import com.movie.MovieDAO;
import com.movie.Movie;
import com.movie.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovieDAOImpl implements MovieDAO {

    public boolean addMovie(Movie movie) {
        try (Connection con = DBUtil.getConnection()) {
            String sql = "INSERT INTO movies(title, genre, rating, release_year) VALUES (?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, movie.getTitle());
            ps.setString(2, movie.getGenre());
            ps.setDouble(3, movie.getRating());
            ps.setInt(4, movie.getReleaseYear());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateMovie(Movie movie) {
        try (Connection con = DBUtil.getConnection()) {
            String sql = "UPDATE movies SET title=?, genre=?, rating=?, release_year=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, movie.getTitle());
            ps.setString(2, movie.getGenre());
            ps.setDouble(3, movie.getRating());
            ps.setInt(4, movie.getReleaseYear());
            ps.setInt(5, movie.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteMovie(int id) {
        try (Connection con = DBUtil.getConnection()) {
            String sql = "DELETE FROM movies WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public Movie getMovieById(int id) {
        try (Connection con = DBUtil.getConnection()) {
            String sql = "SELECT * FROM movies WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Movie(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getDouble("rating"),
                        rs.getInt("release_year")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Movie> getAllMovies() {
        List<Movie> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM movies");
            while (rs.next()) {
                list.add(new Movie(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getDouble("rating"),
                        rs.getInt("release_year")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
