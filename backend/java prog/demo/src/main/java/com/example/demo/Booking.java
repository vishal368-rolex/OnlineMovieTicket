package com.example.demo;

public class Booking {

    private Theatre theatre = new Theatre();

    public String bookSeatByIndex(String movieName, int index, int seatNo) {

        Movie movie = theatre.findMovie(movieName);
        if (movie == null) return "Movie not found";

        if (index < 0 || index >= movie.getShows().size()) {
            return "Invalid show index";
        }

        Show show = movie.getShows().get(index);

        Seat seat = show.getSeat(seatNo);
        if (seat == null) return "Invalid seat";

        if (seat.isBooked()) return "Seat already booked";

        seat.book();
        return "Booking successful";
    }

    public String cancelSeatByIndex(String movieName, int index, int seatNo) {

        Movie movie = theatre.findMovie(movieName);
        if (movie == null) return "Movie not found";

        if (index < 0 || index >= movie.getShows().size()) {
            return "Invalid show index";
        }

        Show show = movie.getShows().get(index);

        Seat seat = show.getSeat(seatNo);
        if (seat == null) return "Invalid seat";

        if (!seat.isBooked()) return "Seat already free";

        seat.cancel();
        return "Cancellation successful";
    }

    public Theatre getTheatre() {
        return theatre;
    }
}