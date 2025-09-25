package com.gridnine.testing.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * Bean that represents a flight segment.
 */
public class Segment {

    private final LocalDateTime departureDate; // дата вылета

    private final LocalDateTime arrivalDate; // дата прилета

    public Segment(final LocalDateTime dep, final LocalDateTime arr) {
        departureDate = Objects.requireNonNull(dep);
        arrivalDate = Objects.requireNonNull(arr);
    }

    public LocalDateTime getDepartureDate() {
        return departureDate;
    }

    public LocalDateTime getArrivalDate() {
        return arrivalDate;
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt =
                DateTimeFormatter.ofPattern("yyyy-MM-dd' time 'HH:mm");
        return '[' + " дата вылета " + departureDate.format(fmt) + " " + '|' + " дата прилета " + arrivalDate.format(fmt) + ']';
    }
}
