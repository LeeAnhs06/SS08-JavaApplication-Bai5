package org.example.Annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.TYPE,ElementType.ANNOTATION_TYPE})
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = DateRangeValidator.class)

public @interface DateRange {
    String message() default "Ngày kết thúc phải sau ngày khởi hành";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
