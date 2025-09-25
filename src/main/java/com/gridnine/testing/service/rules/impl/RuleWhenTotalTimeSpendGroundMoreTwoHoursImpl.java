package com.gridnine.testing.service.rules.impl;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.Segment;
import com.gridnine.testing.service.rules.RuleForFilter;

import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class RuleWhenTotalTimeSpendGroundMoreTwoHoursImpl implements RuleForFilter {

    /**
     * Flights where the total time spent on the ground exceeds two hours. (Перелеты, где общее время, проведённое на земле, превышает два часа)
     */
    @Override
    public List<Flight> find(List<Flight> allFlights) {
        List<Flight> flightsByRule = new ArrayList<>();

        for (Flight flight : allFlights) {
            List<Segment> segmentsFlight = flight.getSegments();
            if (segmentsFlight.size() >= 2) {
                long sumTime = 0;
                for (int i = 0; i < segmentsFlight.size() - 1; i++) {
                    sumTime = sumTime + ChronoUnit.HOURS.between(segmentsFlight.get(i).getArrivalDate(), segmentsFlight.get(i + 1).getDepartureDate());
                }
                if (sumTime > 2)
                    flightsByRule.add(flight);
            }
        }
        return flightsByRule;
    }
}
