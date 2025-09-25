package com.gridnine.testing;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.service.FlightBuilder;
import com.gridnine.testing.service.FlightFilter;

import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Flight> listFlights = FlightBuilder.createFlights();

        System.out.println("--- Тестовый набора перелётов до фильтрации ---");
        for (Flight flights : listFlights) {
            System.out.println(flights);
        }
        System.out.println();

        FlightFilter.checkOutRules(listFlights);
    }
}