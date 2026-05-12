package io.github.winroot33.database.entity;

import io.github.winroot33.database.entity.converters.FareConditionConverter;
import io.github.winroot33.database.entity.enums.FareCondition;
import io.github.winroot33.database.entity.ids.SeatId;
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
@Table(name = "seats", schema = "bookings")
public class Seat {
    @EmbeddedId
    private SeatId seatId;

    @ManyToOne
    @MapsId("aircraftCode")
    @JoinColumn(name = "aircraft_code", nullable = false, columnDefinition = "bpchar")
    private Aircraft aircraft;

    @Convert(converter = FareConditionConverter.class)
    @Column(name = "fare_conditions", nullable = false)
    private FareCondition fareCondition;

}
