package com.gridnine.testing.service;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.service.rules.RuleForFilter;
import com.gridnine.testing.service.rules.impl.RuleWhenArrivalBeforeDepartureImpl;
import com.gridnine.testing.service.rules.impl.RuleWhenDepartureBeforeCurrentTimeImpl;
import com.gridnine.testing.service.rules.impl.RuleWhenTotalTimeSpendGroundMoreTwoHoursImpl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FlightFilter {

    /**
     * Метод, проверяющий требования правил для заданного набора полетов и исключающий удовлетворяющие им полеты из общего списка.
     *
     * @param allFlights    - общий набор всех полетов.
     */
    public static void checkOutRules(List<Flight> allFlights) {
        List<Flight> flightsByRule;
        List<Flight> flightsAfterDelete;

        // Находим полеты, удовлетворяющие первому правилу
        RuleForFilter firstRuleForFilter = new RuleWhenDepartureBeforeCurrentTimeImpl(LocalDateTime.now());
        flightsByRule = firstRuleForFilter.find(allFlights);
        // Исключаем их из набора всех полетов
        if (!flightsByRule.isEmpty()) {
            printFlights(flightsByRule, "--- Полеты, удовлетворяющие первому правилу: вылеты до текущего момента времени ---");
            flightsAfterDelete = deleteFlightsFromList(allFlights, flightsByRule);
            printFlights(flightsAfterDelete, "--- Набор полетов после фильтрации по первому правилу ---");
        } else {
            System.out.println("Нет полетов удовлетворяющих первому правилу: вылеты до текущего момента времени");
        }

        // Находим полеты, удовлетворяющие второму правилу
        RuleForFilter secondRuleForFilter = new RuleWhenArrivalBeforeDepartureImpl();
        flightsByRule = secondRuleForFilter.find(allFlights);
        // Исключаем их из набора всех полетов
        if (!flightsByRule.isEmpty()) {
            printFlights(flightsByRule, "--- Полеты, удовлетворяющие второму правилу: сегменты с датой прилёта раньше даты вылета ---");
            flightsAfterDelete = deleteFlightsFromList(allFlights, flightsByRule);
            printFlights(flightsAfterDelete, "--- Набор полетов после фильтрации по второму правилу ---");
        } else {
            System.out.println("Нет полетов удовлетворяющих второе правилу: сегменты с датой прилёта раньше даты вылета");
        }

        // Находим полеты, удовлетворяющие третьему правилу
        RuleForFilter thirdRuleForFilter = new RuleWhenTotalTimeSpendGroundMoreTwoHoursImpl();
        flightsByRule = thirdRuleForFilter.find(allFlights);
        // Исключаем их из набора всех полетов
        if (!flightsByRule.isEmpty()) {
            printFlights(flightsByRule, "--- Полеты, удовлетворяющие третьему правилу: перелеты, где общее время, проведённое на земле, превышает два часа ---");
            flightsAfterDelete = deleteFlightsFromList(allFlights, flightsByRule);
            printFlights(flightsAfterDelete, "--- Набор полетов после фильтрации по третьему правилу ---");
        } else {
            System.out.println("Нет полетов удовлетворяющих третьему правилу: перелеты, где общее время, проведённое на земле, превышает два часа");
        }
    }

    /**
     * Внутренний метод, исключающий из общего набора полетов сегменты полетов, удовлетворяющие правилам.
     *
     * @param allFlights    - общий набор всех полетов.
     * @param flightsByRule - набор полетов, удовлетворяющих заданному правилу.
     * @return новый набор полетов.
     */
    private static List<Flight> deleteFlightsFromList(List<Flight> allFlights, List<Flight> flightsByRule) {
        List<Flight> flightsAfterDelete = new ArrayList<>(allFlights);
        flightsAfterDelete.removeAll(flightsByRule);
        return flightsAfterDelete;
    }

    /**
     * Внутренний метод вывода в консоль набора полетов.
     *
     * @param flightsForPrint - лист набора полетов.
     * @param text            - информационное сообщение.
     */
    private static void printFlights(List<Flight> flightsForPrint, String text) {
        System.out.println(text);
        for (Flight flights : flightsForPrint) {
            System.out.println(flights);
        }
        System.out.println();
    }
}
