package com.gridnine.testing.service.rules;

import com.gridnine.testing.model.Flight;

import java.util.List;

public interface RuleForFilter {

    List<Flight> find(List<Flight> allFlights);
}
