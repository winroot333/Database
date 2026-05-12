package io.github.winroot33.database.repository;

import io.github.winroot33.database.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author Mikhail Vasiliev (winroot123@gmail.com)
 */
public interface TicketRepository extends JpaRepository<Ticket, String> {
}
