package com.modernjava.http;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

import static java.net.http.HttpRequest.newBuilder;

public class MoviesClient {

    public static final String ALL_MOVIES_URL = "http://127.0.0.1:8000/explore-latest-java-features/src/main/resources/movies.json";
    public static final String MOVIE_BY_ID_URL = "http://127.0.0.1:8000/explore-latest-java-features/src/main/resources/movie_by_id.json";

    private final HttpClient client;
    private final ObjectMapper objectMapper;

    public MoviesClient() {
        this.client = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    public List<Movie> getAllMovies() throws IOException, InterruptedException {
        String responseBody = sendGetRequest(ALL_MOVIES_URL);
        return readMovies(responseBody);
    }

    public Movie getMovieById(int id) throws IOException, InterruptedException {
        String responseBody = sendGetRequest(MOVIE_BY_ID_URL);
        return readMovie(responseBody);
    }

    private String sendGetRequest(String url) throws IOException, InterruptedException {
        HttpRequest request = buildGetRequest(url);
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        ensureSuccessOrThrow(response.statusCode(), url);
        return response.body();
    }

    public CompletableFuture<Movie> getMovieByIdAsync(int id) {
        return sendGetRequestAsync(MOVIE_BY_ID_URL)
                .thenApply(this::readMovieUnchecked);
    }

    public CompletableFuture<List<Movie>> getAllMoviesAsync() {
        return sendGetRequestAsync(ALL_MOVIES_URL)
                .thenApply(this::readMoviesUnchecked);
    }

    private HttpRequest buildGetRequest(String url) {
        return newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(5))
                .GET()
                .build();
    }

    private CompletableFuture<String> sendGetRequestAsync(String url) {
        HttpRequest request = buildGetRequest(url);
        return client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(response -> {
                    try {
                        ensureSuccessOrThrow(response.statusCode(), url);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    return response.body();
                });
    }

    private void ensureSuccessOrThrow(int statusCode, String url) throws IOException {
        if (statusCode < 200 || statusCode >= 300) {
            throw new IOException("Request failed for " + url + " with status " + statusCode);
        }
    }

    private Movie readMovie(String responseBody) throws IOException {
        return objectMapper.readValue(responseBody, Movie.class);
    }

    private List<Movie> readMovies(String responseBody) throws IOException {
        return objectMapper.readValue(responseBody, new TypeReference<>() {
        });
    }

    private Movie readMovieUnchecked(String responseBody) {
        try {
            return readMovie(responseBody);
        } catch (IOException e) {
            throw new CompletionException(new UncheckedIOException(e));
        }
    }

    private List<Movie> readMoviesUnchecked(String responseBody) {
        try {
            return readMovies(responseBody);
        } catch (IOException e) {
            throw new CompletionException(new UncheckedIOException(e));
        }
    }

}
