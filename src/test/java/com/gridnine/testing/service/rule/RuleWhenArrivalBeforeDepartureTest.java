package com.gridnine.testing.service.rule;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.service.FlightBuilder;
import com.gridnine.testing.service.rules.RuleForFilter;
import com.gridnine.testing.service.rules.impl.RuleWhenArrivalBeforeDepartureImpl;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RuleWhenArrivalBeforeDepartureTest {

    public final static LocalDateTime NOW = LocalDateTime.now();

    @Test
    void shouldReturnResultOfFindTrue() {
        Flight flightWithArrivalBeforeDeparture = FlightBuilder.createFlight(NOW, NOW.minusHours(1));
        Flight flightWithArrivalAfterDeparture = FlightBuilder.createFlight(NOW, NOW.plusHours(2));
        List<Flight> allFlights = new ArrayList<>(List.of(flightWithArrivalBeforeDeparture, flightWithArrivalAfterDeparture));

        RuleForFilter rule = new RuleWhenArrivalBeforeDepartureImpl();
        List<Flight> result = new ArrayList<>(rule.find(allFlights));

        assertEquals(new ArrayList<>(List.of(flightWithArrivalBeforeDeparture)), result);
    }

    @Test
    void shouldReturnResultOfFindEmptyList() {
        Flight flightWithArrivalAfterDeparture1 = FlightBuilder.createFlight(NOW, NOW.plusHours(2));
        Flight flightWithArrivalAfterDeparture2 = FlightBuilder.createFlight(NOW, NOW.plusHours(5));
        List<Flight> allFlights = new ArrayList<>(List.of(flightWithArrivalAfterDeparture1, flightWithArrivalAfterDeparture2));

        RuleForFilter rule = new RuleWhenArrivalBeforeDepartureImpl();
        List<Flight> result = new ArrayList<>(rule.find(allFlights));

        assertEquals(0, result.size());
    }
}
