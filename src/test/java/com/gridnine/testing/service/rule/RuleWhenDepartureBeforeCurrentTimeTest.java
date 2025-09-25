package com.gridnine.testing.service.rule;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.service.FlightBuilder;
import com.gridnine.testing.service.rules.RuleForFilter;
import com.gridnine.testing.service.rules.impl.RuleWhenDepartureBeforeCurrentTimeImpl;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RuleWhenDepartureBeforeCurrentTimeTest {

    public final static LocalDateTime NOW = LocalDateTime.now();

    @Test
    void shouldReturnResultOfFindTrue() {
        Flight flightWithDepartureBeforeCurrentTime = FlightBuilder.createFlight(NOW.minusHours(1), NOW.plusHours(2));
        Flight flightWithDepartureAfterCurrentTime = FlightBuilder.createFlight(NOW.plusHours(2), NOW.plusHours(6));
        List<Flight> allFlights = new ArrayList<>(List.of(flightWithDepartureBeforeCurrentTime, flightWithDepartureAfterCurrentTime));

        RuleForFilter rule = new RuleWhenDepartureBeforeCurrentTimeImpl(NOW);
        List<Flight> result = new ArrayList<>(rule.find(allFlights));

        assertEquals(new ArrayList<>(List.of(flightWithDepartureBeforeCurrentTime)), result);
    }

    @Test
    void shouldReturnResultOfFindEmptyList() {
        Flight flightWithDepartureAfterCurrentTime1 = FlightBuilder.createFlight(NOW.plusDays(1), NOW.plusDays(1).plusHours(10));
        Flight flightWithDepartureAfterCurrentTime2 = FlightBuilder.createFlight(NOW.plusHours(2), NOW.plusHours(6));
        List<Flight> allFlights = new ArrayList<>(List.of(flightWithDepartureAfterCurrentTime1, flightWithDepartureAfterCurrentTime2));

        RuleForFilter rule = new RuleWhenDepartureBeforeCurrentTimeImpl(NOW);
        List<Flight> result = new ArrayList<>(rule.find(allFlights));

        assertEquals(0, result.size());
    }
}
