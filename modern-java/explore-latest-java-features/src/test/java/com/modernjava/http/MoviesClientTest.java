package com.modernjava.http;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

//@Disabled
public class MoviesClientTest {

    MoviesClient moviesClient = new MoviesClient();
    @Test
    void getMovieById() throws Exception {
        var movie = moviesClient.getMovieById(1);
        assertNotNull(movie);
        assertEquals(1, movie.movie_id());
        assertEquals("Batman Begins", movie.name());
    }
    @Test
    void getAllMovies() throws Exception {
        var movies = moviesClient.getAllMovies();
        assertNotNull(movies);
        assertEquals(10, movies.size());
    }
    @Test
    void getAllMoviesAsync() throws Exception {
        var moviesFuture = moviesClient.getAllMoviesAsync();
        var movies = moviesFuture.get();
        assertNotNull(movies);
        assertEquals(10, movies.size());
    }
    @Test
    void getMovieByIdAsync() throws Exception {
        var movieFuture = moviesClient.getMovieByIdAsync(1);
        var movie = movieFuture.get();
        assertNotNull(movie);
        assertEquals(1, movie.movie_id());
        assertEquals("Batman Begins", movie.name());
    }
}
