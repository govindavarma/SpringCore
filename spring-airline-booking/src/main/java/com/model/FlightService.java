package com.model;

import java.util.*;

public class FlightService {

    private Map<String, Integer> flightSeatAvailability = new HashMap<>();

    public FlightService() {
        // Add some sample flight data
        flightSeatAvailability.put("FL123", 2);
        flightSeatAvailability.put("FL456", 0);
    }

    public boolean isSeatAvailable(String flightNumber) {
        Integer seats = flightSeatAvailability.get(flightNumber);
        return seats != null && seats > 0;
    }

    public void reduceSeat(String flightNumber) {
        flightSeatAvailability.put(flightNumber, flightSeatAvailability.get(flightNumber) - 1);
    }
}
