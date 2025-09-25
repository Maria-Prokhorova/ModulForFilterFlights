package com.gridnine.testing.service.rule;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.service.FlightBuilder;
import com.gridnine.testing.service.rules.RuleForFilter;
import com.gridnine.testing.service.rules.impl.RuleWhenTotalTimeSpendGroundMoreTwoHoursImpl;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RuleWhenTotalTimeSpendGroundMoreTwoHoursTest {

    private final static LocalDateTime NOW = LocalDateTime.now();

    @Test
    void shouldReturnResultOfFindTrue() {
        Flight flightMoreTwoHoursGroundTime = FlightBuilder.createFlight(
                NOW,
                NOW.plusHours(2),
                NOW.plusHours(6),
                NOW.plusHours(7));
        Flight flightLessTwoHoursGroundTime = FlightBuilder.createFlight(
                NOW,
                NOW.plusHours(2),
                NOW.plusHours(3),
                NOW.plusHours(5));
        List<Flight> allFlights = new ArrayList<>(List.of(flightMoreTwoHoursGroundTime, flightLessTwoHoursGroundTime));

        RuleForFilter rule = new RuleWhenTotalTimeSpendGroundMoreTwoHoursImpl();
        List<Flight> result = new ArrayList<>(rule.find(allFlights));

        assertEquals(new ArrayList<>(List.of(flightMoreTwoHoursGroundTime)), result);
    }

    @Test
    void shouldReturnResultOfFindEmptyList() {
        Flight flightLessTwoHoursGroundTime1 = FlightBuilder.createFlight(
                NOW,
                NOW.plusHours(2),
                NOW.plusHours(5),
                NOW.plusHours(8));
        Flight flightLessTwoHoursGroundTime2 = FlightBuilder.createFlight(
                NOW,
                NOW.plusHours(2),
                NOW.plusHours(9),
                NOW.plusHours(10));
        List<Flight> allFlights = new ArrayList<>(List.of(flightLessTwoHoursGroundTime1, flightLessTwoHoursGroundTime2));

        RuleForFilter rule = new RuleWhenTotalTimeSpendGroundMoreTwoHoursImpl();
        List<Flight> result = new ArrayList<>(rule.find(allFlights));

        assertEquals(0, result.size());
    }
}
