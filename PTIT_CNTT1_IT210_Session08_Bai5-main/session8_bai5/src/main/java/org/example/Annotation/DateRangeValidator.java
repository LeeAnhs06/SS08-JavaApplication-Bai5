package org.example.Annotation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.dto.TourDto;

public class DateRangeValidator implements ConstraintValidator<DateRange, TourDto> {
    @Override
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {
        if (dto.getStartDate() == null || dto.getEndDate() == null) return true;
        return dto.getEndDate().isAfter(dto.getStartDate());
    }
}
