package io.github.winroot33.database.controller;

import io.github.winroot33.database.repository.AircraftRepository;
import io.github.winroot33.database.repository.FlightRepository;
import io.github.winroot33.database.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Mikhail Vasiliev (winroot123@gmail.com)
 */
@RequiredArgsConstructor
@RestController
public class TestController {

    private final AircraftRepository aircraftRepository;
    private final FlightRepository flightRepository;
    private final TicketRepository ticketRepository;

    @GetMapping("/test")
    void test() {
        aircraftRepository.findAll().forEach(aircraft -> System.out.println(aircraft.getModel()));
        System.out.println(flightRepository.findById(272).get().getStatus());
        var map = ticketRepository.findById("0005432000991").get().getContactData();
        map.forEach((k, v) ->
                System.out.println("key: " + k + "\nvalue: " + v));
    }
}
