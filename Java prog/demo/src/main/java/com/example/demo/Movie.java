package com.example.demo;

import java.util.*;

public class Movie {

    private String name;
    private List<Show> shows;

    public Movie(String name) {
        this.name = name;
        shows = new ArrayList<>();

        shows.add(new Show("9:00 AM"));
        shows.add(new Show("12:30 PM"));
        shows.add(new Show("4:00 PM"));
        shows.add(new Show("7:30 PM"));
        shows.add(new Show("11:00 PM"));
    }

    public String getName() {
        return name;
    }

    public List<Show> getShows() {
        return shows;
    }

    public Show getShow(String time) {
        for (Show s : shows) {
            if (s.getTime().equalsIgnoreCase(time)) {
                return s;
            }
        }
        return null;
    }
}