package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class MovieController {

    Booking booking = new Booking();

    @GetMapping("/movies")
    public List<Movie> getMovies() {
        return booking.getTheatre().getMovies();
    }

    @PostMapping("/book")
    public String book(@RequestParam String movie,
                       @RequestParam int index,
                       @RequestParam int seat) {

        return booking.bookSeatByIndex(movie, index, seat);
    }

    @PostMapping("/cancel")
    public String cancel(@RequestParam String movie,
                         @RequestParam int index,
                         @RequestParam int seat) {

        return booking.cancelSeatByIndex(movie, index, seat);
    }
}