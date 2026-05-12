package io.github.winroot33.database.entity;

import io.github.winroot33.database.entity.ids.BoardingPassId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * @author Mikhail Vasiliev (winroot123@gmail.com)
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "boarding_passes", schema = "bookings")
public class BoardingPass {

    @EmbeddedId
    private BoardingPassId boardingPassId;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("ticketNo")
    @JoinColumn(name = "ticket_no", nullable = false, columnDefinition = "bpchar")
    private Ticket ticketNo;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("flightId")
    @JoinColumn(name = "flight_id", nullable = false)
    private Flight flight;

    @Column(name = "boarding_no", nullable = false)
    private Integer boardingNumber;

    @Column(name = "seat_no", nullable = false, length = 4)
    private String seatNumber;
}
