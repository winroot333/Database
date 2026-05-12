package io.github.winroot33.database.entity.converters;

import io.github.winroot33.database.entity.enums.FareCondition;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Конвертер для FareCondition с нужными названиями в БД
 *
 * @author Mikhail Vasiliev (winroot123@gmail.com)
 */
@Converter
public class FareConditionConverter implements AttributeConverter<FareCondition, String> {

    @Override
    public String convertToDatabaseColumn(FareCondition condition) {
        if (condition == null) return null;
        return switch (condition) {
            case ECONOMY -> "Economy";
            case COMFORT -> "Comfort";
            case BUSINESS -> "Business";
            default -> throw new IllegalArgumentException("Unknown fare condition: " + condition);
        };
    }

    @Override
    public FareCondition convertToEntityAttribute(String dbData) {
        if (dbData == null) return null;
        return switch (dbData) {
            case "Economy" -> FareCondition.ECONOMY;
            case "Comfort" -> FareCondition.COMFORT;
            case "Business" -> FareCondition.BUSINESS;
            default -> throw new IllegalArgumentException("Unknown database value: " + dbData);
        };
    }
}
