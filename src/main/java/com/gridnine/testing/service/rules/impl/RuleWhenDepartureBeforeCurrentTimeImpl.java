package com.gridnine.testing.service.rules.impl;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.Segment;
import com.gridnine.testing.service.rules.RuleForFilter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RuleWhenDepartureBeforeCurrentTimeImpl implements RuleForFilter {

    private final LocalDateTime currentTime;

    public RuleWhenDepartureBeforeCurrentTimeImpl(LocalDateTime currentTime) {
        this.currentTime = currentTime;
    }

    /**
     * Departures before the current time (Вылет до текущего момента времени)
     */
    @Override
    public List<Flight> find(List<Flight> allFlights) {
        List<Flight> flightsByRule = new ArrayList<>();

        for (Flight flight : allFlights) {
            List<Segment> segmentsFlight = flight.getSegments();
            for (Segment segment : segmentsFlight) {
                if (segment.getDepartureDate().isBefore(currentTime)) {
                    flightsByRule.add(flight);
                    break;
                }
            }
        }
        return flightsByRule;
    }
}
