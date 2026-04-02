package com.example.demo;

import java.util.*;

public class Theatre {

    private List<Movie> movies;

    public Theatre() {
        movies = new ArrayList<>();

        movies.add(new Movie("Vikram"));
        movies.add(new Movie("Leo"));
        movies.add(new Movie("Retro"));
        movies.add(new Movie("Coolie"));
    }

    public List<Movie> getMovies() {
        return movies;
    }

    public Movie findMovie(String name) {
        for (Movie m : movies) {
            if (m.getName().equalsIgnoreCase(name)) {
                return m;
            }
        }
        return null;
    }
}