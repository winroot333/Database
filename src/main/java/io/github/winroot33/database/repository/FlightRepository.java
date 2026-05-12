package io.github.winroot33.database.repository;

import io.github.winroot33.database.entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Mikhail Vasiliev (winroot123@gmail.com)
 */
@Repository
public interface FlightRepository extends JpaRepository<Flight, Integer> {
}
