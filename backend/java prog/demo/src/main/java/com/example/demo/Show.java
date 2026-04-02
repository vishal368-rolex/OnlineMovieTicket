package com.example.demo;

import java.util.*;

public class Show {

    private String time;
    private List<Seat> seats;

    public Show(String time) {
        this.time = time;
        seats = new ArrayList<>();

        for (int i = 1; i <= 96; i++) {
            seats.add(new Seat(i));
        }
    }

    public String getTime() {
        return time;
    }

    public List<Seat> getSeats() {
        return seats;
    }

    public Seat getSeat(int seatNo) {
        if (seatNo < 1 || seatNo > 96) return null;
        return seats.get(seatNo - 1);
    }
}
