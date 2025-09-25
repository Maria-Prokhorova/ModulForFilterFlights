package com.gridnine.testing.service.rules.impl;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.Segment;
import com.gridnine.testing.service.rules.RuleForFilter;

import java.util.ArrayList;
import java.util.List;

public class RuleWhenArrivalBeforeDepartureImpl implements RuleForFilter {

    /**
     * Segments with an arrival date before the departure date. (Сегменты с датой прилёта раньше даты вылета.)
     */
    @Override
    public List<Flight> find(List<Flight> allFlights) {
        List<Flight> flightsByRule = new ArrayList<>();

        for (Flight flight : allFlights) {
            List<Segment> segmentsFlight = flight.getSegments();
            for (Segment segment : segmentsFlight) {
                if (segment.getArrivalDate().isBefore(segment.getDepartureDate())) {
                    flightsByRule.add(flight);
                    break;
                }
            }
        }
        return flightsByRule;
    }
}
