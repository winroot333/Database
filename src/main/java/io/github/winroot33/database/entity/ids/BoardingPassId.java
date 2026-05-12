package io.github.winroot33.database.entity.ids;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

/**
 * @author Mikhail Vasiliev (winroot123@gmail.com)
 */
@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class BoardingPassId implements Serializable {
    private String ticketNo;
    private Integer flightId;

}
