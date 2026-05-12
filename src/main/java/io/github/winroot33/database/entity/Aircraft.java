package io.github.winroot33.database.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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
@Table(name = "aircrafts", schema = "bookings")
public class Aircraft {

    @Id
    @Column(name = "aircraft_code", columnDefinition = "bpchar(3)")
    private String aircraftCode;

    @Column(nullable = false)
    private String model;

    @Column(nullable = false)
    private Integer range;
}
