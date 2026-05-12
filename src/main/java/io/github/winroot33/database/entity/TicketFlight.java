package io.github.winroot33.database.entity;

import io.github.winroot33.database.entity.converters.FareConditionConverter;
import io.github.winroot33.database.entity.enums.FareCondition;
import io.github.winroot33.database.entity.ids.TicketFlightId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * @author Mikhail Vasiliev (winroot123@gmail.com)
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ticket_flights", schema = "bookings")
public class TicketFlight {

    @EmbeddedId
    private TicketFlightId ticketFlightId;

    @Convert(converter = FareConditionConverter.class)
    @Column(name = "fare_conditions", nullable = false, columnDefinition = "bpchar")
    private FareCondition fareCondition;

    @Column(name = "amount", precision = 10, scale = 2, nullable = false)
    private BigDecimal amount;

    @ManyToOne
    @MapsId("ticketNo")
    @JoinColumn(name = "ticket_no", nullable = false, columnDefinition = "bpchar")
    private Ticket ticket;

    @ManyToOne
    @MapsId("flightId")
    @JoinColumn(name = "flight_id", nullable = false)
    private Flight flight;

}
