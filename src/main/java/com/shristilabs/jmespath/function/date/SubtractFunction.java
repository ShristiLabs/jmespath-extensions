package com.shristilabs.jmespath.function.date;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.List;

import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that subtracts a duration from a date.
 * Usage: date_subtract(date, amount, unit)
 * 
 * Supported units: 'seconds', 'minutes', 'hours', 'days', 'weeks', 'months', 'years'
 * Accepts timestamps (numbers) or ISO date strings.
 * Returns Unix timestamp (seconds).
 * 
 * Throws IllegalArgumentException for invalid date values or units.
 */
public class SubtractFunction extends JmesPathFunction {
    
    public SubtractFunction() {
        super("date_subtract", 
              anyValue(),
              typeOf(JmesPathType.NUMBER),
              typeOf(JmesPathType.STRING));
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        checkType(runtime, JmesPathType.NUMBER, arguments.get(1), 1);
        checkType(runtime, JmesPathType.STRING, arguments.get(2), 2);
        
        Instant instant = parseInstant(runtime, arguments.get(0).value());
        long amount = runtime.toNumber(arguments.get(1).value()).longValue();
        String unit = runtime.toString(arguments.get(2).value()).toLowerCase();
        
        ChronoUnit chronoUnit = parseUnit(unit);
        
        // Use ZonedDateTime for week/month/year operations, Instant for others
        Instant result;
        if (chronoUnit == ChronoUnit.WEEKS || chronoUnit == ChronoUnit.MONTHS || chronoUnit == ChronoUnit.YEARS) {
            ZonedDateTime zdt = instant.atZone(ZoneOffset.UTC);
            result = zdt.minus(amount, chronoUnit).toInstant();
        } else {
            result = instant.minus(amount, chronoUnit);
        }
        
        return runtime.createNumber(result.getEpochSecond());
    }
    
    private <T> Instant parseInstant(Adapter<T> runtime, T value) {
        if (runtime.typeOf(value) == JmesPathType.NUMBER) {
            try {
                long timestamp = runtime.toNumber(value).longValue();
                return Instant.ofEpochSecond(timestamp);
            } catch (Exception e) {
                throw new IllegalArgumentException(
                    "Invalid timestamp value: " + runtime.toNumber(value), e);
            }
        } else if (runtime.typeOf(value) == JmesPathType.STRING) {
            String dateStr = runtime.toString(value);
            try {
                return Instant.parse(dateStr);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException(
                    "Invalid ISO date string: '" + dateStr + "'. Expected format: ISO-8601 (e.g., '2023-01-15T10:30:00Z')", e);
            }
        } else {
            throw new IllegalArgumentException(
                "Invalid date type: expected number (timestamp) or string (ISO date), got " + runtime.typeOf(value));
        }
    }
    
    private ChronoUnit parseUnit(String unit) {
        switch (unit) {
            case "seconds":
            case "second":
                return ChronoUnit.SECONDS;
            case "minutes":
            case "minute":
                return ChronoUnit.MINUTES;
            case "hours":
            case "hour":
                return ChronoUnit.HOURS;
            case "days":
            case "day":
                return ChronoUnit.DAYS;
            case "weeks":
            case "week":
                return ChronoUnit.WEEKS;
            case "months":
            case "month":
                return ChronoUnit.MONTHS;
            case "years":
            case "year":
                return ChronoUnit.YEARS;
            default:
                throw new IllegalArgumentException(
                    "Invalid time unit: '" + unit + "'. Supported units: seconds, minutes, hours, days, weeks, months, years");
        }
    }
}
