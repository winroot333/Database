package io.github.winroot33.database.entity.converters;

import io.github.winroot33.database.entity.enums.FlightStatus;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;


/**
 * Конвертер для статусов полетов с нужными строками в БД
 *
 * @author Mikhail Vasiliev (winroot123@gmail.com)
 */
@Converter
public class FlightStatusConverter implements AttributeConverter<FlightStatus, String> {

    @Override
    public String convertToDatabaseColumn(FlightStatus status) {
        if (status == null) return null;
        return switch (status) {
            case SCHEDULED -> "Scheduled";
            case ON_TIME -> "On Time";
            case DELAYED -> "Delayed";
            case DEPARTED -> "Departed";
            case ARRIVED -> "Arrived";
            case CANCELLED -> "Cancelled";
            default -> throw new IllegalArgumentException("Unsupported flight status");
        };
    }

    @Override
    public FlightStatus convertToEntityAttribute(String dbData) {
        if (dbData == null) return null;
        return switch (dbData) {
            case "Scheduled" -> FlightStatus.SCHEDULED;
            case "On Time" -> FlightStatus.ON_TIME;
            case "Delayed" -> FlightStatus.DELAYED;
            case "Departed" -> FlightStatus.DEPARTED;
            case "Arrived" -> FlightStatus.ARRIVED;
            case "Cancelled" -> FlightStatus.CANCELLED;
            default -> throw new IllegalArgumentException("Unknown flight status: " + dbData);
        };
    }
}
