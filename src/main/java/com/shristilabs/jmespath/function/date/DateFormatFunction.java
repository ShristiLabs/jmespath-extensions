package com.shristilabs.jmespath.function.date;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that formats a timestamp or ISO date string.
 * Usage: date_format(timestamp, format)
 * Accepts either a number (Unix timestamp in seconds) or ISO date string.
 * Returns the formatted date string.
 * 
 * Throws IllegalArgumentException for invalid dates or format patterns.
 */
public class DateFormatFunction extends JmesPathFunction {
    
    public DateFormatFunction() {
        super("date_format", 
              anyValue(),
              typeOf(JmesPathType.STRING));
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        checkType(runtime, JmesPathType.STRING, arguments.get(1), 1);
        
        T dateValue = arguments.get(0).value();
        String format = runtime.toString(arguments.get(1).value());
        
        Instant instant;
        
        if (runtime.typeOf(dateValue) == JmesPathType.NUMBER) {
            // Unix timestamp in seconds
            try {
                long timestamp = runtime.toNumber(dateValue).longValue();
                instant = Instant.ofEpochSecond(timestamp);
            } catch (Exception e) {
                throw new IllegalArgumentException(
                    "Invalid timestamp value: " + runtime.toNumber(dateValue), e);
            }
        } else if (runtime.typeOf(dateValue) == JmesPathType.STRING) {
            // ISO date string
            String dateStr = runtime.toString(dateValue);
            try {
                instant = Instant.parse(dateStr);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException(
                    "Invalid ISO date string: '" + dateStr + "'. Expected format: ISO-8601 (e.g., '2023-01-15T10:30:00Z')", e);
            }
        } else {
            throw new IllegalArgumentException(
                "Invalid date type: expected number (timestamp) or string (ISO date), got " + runtime.typeOf(dateValue));
        }
        
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format)
                .withZone(ZoneId.systemDefault());
            String result = formatter.format(instant);
            return runtime.createString(result);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                "Invalid date format pattern: '" + format + "'. " + e.getMessage(), e);
        }
    }
}
