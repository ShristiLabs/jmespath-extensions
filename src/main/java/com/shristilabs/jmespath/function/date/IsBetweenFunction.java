package com.shristilabs.jmespath.function.date;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.util.List;

import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that checks if a date is between two other dates.
 * Usage: is_between(date, start, end)
 * Accepts timestamps (numbers) or ISO date strings.
 * Returns true if date is between start and end (inclusive).
 * 
 * Throws IllegalArgumentException for invalid date values.
 */
public class IsBetweenFunction extends JmesPathFunction {
    
    public IsBetweenFunction() {
        super("is_between", 
              anyValue(),
              anyValue(),
              anyValue());
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        Instant date = parseInstant(runtime, arguments.get(0).value(), "date");
        Instant start = parseInstant(runtime, arguments.get(1).value(), "start");
        Instant end = parseInstant(runtime, arguments.get(2).value(), "end");
        
        boolean isBetween = !date.isBefore(start) && !date.isAfter(end);
        return runtime.createBoolean(isBetween);
    }
    
    private <T> Instant parseInstant(Adapter<T> runtime, T value, String paramName) {
        if (runtime.typeOf(value) == JmesPathType.NUMBER) {
            try {
                long timestamp = runtime.toNumber(value).longValue();
                return Instant.ofEpochSecond(timestamp);
            } catch (Exception e) {
                throw new IllegalArgumentException(
                    "Invalid timestamp for " + paramName + " argument: " + runtime.toNumber(value), e);
            }
        } else if (runtime.typeOf(value) == JmesPathType.STRING) {
            String dateStr = runtime.toString(value);
            try {
                return Instant.parse(dateStr);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException(
                    "Invalid ISO date string for " + paramName + " argument: '" + dateStr + "'. Expected format: ISO-8601 (e.g., '2023-01-15T10:30:00Z')", e);
            }
        } else {
            throw new IllegalArgumentException(
                "Invalid date type for " + paramName + " argument: expected number (timestamp) or string (ISO date), got " + runtime.typeOf(value));
        }
    }
}
