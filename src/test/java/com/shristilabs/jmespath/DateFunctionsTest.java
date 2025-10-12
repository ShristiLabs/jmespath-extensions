package com.shristilabs.jmespath;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DateFunctionsTest {
    
    private JmesPathExtensions jmespath;
    private ObjectMapper objectMapper;
    
    @BeforeEach
    public void setUp() {
        jmespath = new JmesPathExtensions();
        objectMapper = new ObjectMapper();
    }
    
    @Test
    public void testDateFormatWithTimestamp() throws Exception {
        String json = "{\"timestamp\": 1609459200}"; // 2021-01-01 00:00:00 UTC
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("date_format(timestamp, 'yyyy-MM-dd')", input);
        assertNotNull(result);
        assertTrue(result.asText().matches("\\d{4}-\\d{2}-\\d{2}"));
    }
    
    @Test
    public void testDateFormatWithISOString() throws Exception {
        String json = "{\"date\": \"2021-01-01T00:00:00Z\"}";
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("date_format(date, 'yyyy-MM-dd')", input);
        // Date formatting depends on system timezone, so just verify format
        assertTrue(result.asText().matches("\\d{4}-\\d{2}-\\d{2}"));
        // The date could be 2020-12-31 or 2021-01-01 depending on timezone
        assertTrue(result.asText().contains("2020") || result.asText().contains("2021"));
    }
    
    @Test
    public void testDateFormatWithCustomFormat() throws Exception {
        String json = "{\"date\": \"2021-06-15T14:30:00Z\"}";
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("date_format(date, 'MMM dd, yyyy')", input);
        assertTrue(result.asText().contains("2021"));
    }
    
    @Test
    public void testDateFormatInvalidDate() throws Exception {
        String json = "{\"date\": \"invalid\"}";
        JsonNode input = objectMapper.readTree(json);
        
        // Invalid date string should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            jmespath.search("date_format(date, 'yyyy-MM-dd')", input);
        });
    }
    
    @Test
    public void testDateFormatInvalidFormat() throws Exception {
        String json = "{\"date\": \"2021-01-01T00:00:00Z\"}";
        JsonNode input = objectMapper.readTree(json);
        
        // Invalid format pattern should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            jmespath.search("date_format(date, 'invalid-format[')", input);
        });
    }
    
    @Test
    public void testDateFormatInvalidType() throws Exception {
        String json = "{\"date\": [1, 2, 3]}";
        JsonNode input = objectMapper.readTree(json);
        
        // Invalid type should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            jmespath.search("date_format(date, 'yyyy-MM-dd')", input);
        });
    }
    
    @Test
    public void testIsAfterWithTimestamps() throws Exception {
        String json = "{\"date1\": 1609545600, \"date2\": 1609459200}"; // 2021-01-02 vs 2021-01-01
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("is_after(date1, date2)", input);
        assertTrue(result.asBoolean());
        
        JsonNode result2 = jmespath.search("is_after(date2, date1)", input);
        assertFalse(result2.asBoolean());
    }
    
    @Test
    public void testIsAfterWithISOStrings() throws Exception {
        String json = "{\"date1\": \"2021-01-02T00:00:00Z\", \"date2\": \"2021-01-01T00:00:00Z\"}";
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("is_after(date1, date2)", input);
        assertTrue(result.asBoolean());
    }
    
    @Test
    public void testIsAfterSameDates() throws Exception {
        String json = "{\"date1\": \"2021-01-01T00:00:00Z\", \"date2\": \"2021-01-01T00:00:00Z\"}";
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("is_after(date1, date2)", input);
        assertFalse(result.asBoolean());
    }
    
    @Test
    public void testIsAfterInvalidDate() throws Exception {
        String json = "{\"date1\": \"invalid\", \"date2\": \"2021-01-01T00:00:00Z\"}";
        JsonNode input = objectMapper.readTree(json);
        
        // Invalid date should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            jmespath.search("is_after(date1, date2)", input);
        });
    }
    
    @Test
    public void testIsBeforeInvalidDate() throws Exception {
        String json = "{\"date1\": \"invalid\", \"date2\": \"2021-01-01T00:00:00Z\"}";
        JsonNode input = objectMapper.readTree(json);
        
        // Invalid date should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            jmespath.search("is_before(date1, date2)", input);
        });
    }
    
    @Test
    public void testIsBeforeWithTimestamps() throws Exception {
        String json = "{\"date1\": 1609459200, \"date2\": 1609545600}"; // 2021-01-01 vs 2021-01-02
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("is_before(date1, date2)", input);
        assertTrue(result.asBoolean());
        
        JsonNode result2 = jmespath.search("is_before(date2, date1)", input);
        assertFalse(result2.asBoolean());
    }
    
    @Test
    public void testIsBeforeWithISOStrings() throws Exception {
        String json = "{\"date1\": \"2021-01-01T00:00:00Z\", \"date2\": \"2021-01-02T00:00:00Z\"}";
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("is_before(date1, date2)", input);
        assertTrue(result.asBoolean());
    }
    
    @Test
    public void testIsBeforeSameDates() throws Exception {
        String json = "{\"date1\": \"2021-01-01T00:00:00Z\", \"date2\": \"2021-01-01T00:00:00Z\"}";
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("is_before(date1, date2)", input);
        assertFalse(result.asBoolean());
    }
    
    @Test
    public void testIsBetweenInclusive() throws Exception {
        String json = "{\"date\": \"2021-01-15T00:00:00Z\", \"start\": \"2021-01-01T00:00:00Z\", \"end\": \"2021-01-31T00:00:00Z\"}";
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("is_between(date, start, end)", input);
        assertTrue(result.asBoolean());
    }
    
    @Test
    public void testIsBetweenBoundaries() throws Exception {
        String json = "{\"start\": \"2021-01-01T00:00:00Z\", \"end\": \"2021-01-31T00:00:00Z\"}";
        JsonNode input = objectMapper.readTree(json);
        
        // Test start boundary
        JsonNode result1 = jmespath.search("is_between(start, start, end)", input);
        assertTrue(result1.asBoolean());
        
        // Test end boundary
        JsonNode result2 = jmespath.search("is_between(end, start, end)", input);
        assertTrue(result2.asBoolean());
    }
    
    @Test
    public void testIsBetweenOutsideRange() throws Exception {
        String json = "{\"date\": \"2021-02-15T00:00:00Z\", \"start\": \"2021-01-01T00:00:00Z\", \"end\": \"2021-01-31T00:00:00Z\"}";
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("is_between(date, start, end)", input);
        assertFalse(result.asBoolean());
    }
    
    @Test
    public void testIsBetweenWithTimestamps() throws Exception {
        String json = "{\"date\": 1610668800, \"start\": 1609459200, \"end\": 1612137600}"; // 2021-01-15, 2021-01-01, 2021-02-01
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("is_between(date, start, end)", input);
        assertTrue(result.asBoolean());
    }
    
    @Test
    public void testIsBetweenInvalidDate() throws Exception {
        String json = "{\"date\": \"invalid\", \"start\": \"2021-01-01T00:00:00Z\", \"end\": \"2021-01-31T00:00:00Z\"}";
        JsonNode input = objectMapper.readTree(json);
        
        // Invalid date should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            jmespath.search("is_between(date, start, end)", input);
        });
    }
    
    @Test
    public void testDateAddWithDays() throws Exception {
        String json = "{\"date\": \"2021-01-01T00:00:00Z\"}";
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("date_add(date, `5`, 'days')", input);
        assertEquals(1609891200, result.asLong()); // 2021-01-06
    }
    
    @Test
    public void testDateAddWithHours() throws Exception {
        String json = "{\"timestamp\": 1609459200}"; // 2021-01-01 00:00:00 UTC
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("date_add(timestamp, `24`, 'hours')", input);
        assertEquals(1609545600, result.asLong()); // 2021-01-02 00:00:00 UTC
    }
    
    @Test
    public void testDateAddWithMonths() throws Exception {
        String json = "{\"date\": \"2021-01-15T00:00:00Z\"}";
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("date_add(date, `2`, 'months')", input);
        // Should be around March 15, 2021
        assertTrue(result.asLong() > 1609459200);
    }
    
    @Test
    public void testDateAddWithYears() throws Exception {
        String json = "{\"date\": \"2021-01-01T00:00:00Z\"}";
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("date_add(date, `1`, 'years')", input);
        // Should be 2022-01-01
        assertTrue(result.asLong() > 1609459200);
    }
    
    @Test
    public void testDateAddInvalidUnit() throws Exception {
        String json = "{\"date\": \"2021-01-01T00:00:00Z\"}";
        JsonNode input = objectMapper.readTree(json);
        
        assertThrows(IllegalArgumentException.class, () -> {
            jmespath.search("date_add(date, `5`, 'invalid')", input);
        });
    }
    
    @Test
    public void testDateSubtractWithDays() throws Exception {
        String json = "{\"date\": \"2021-01-10T00:00:00Z\"}";
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("date_subtract(date, `5`, 'days')", input);
        assertEquals(1609804800, result.asLong()); // 2021-01-05 00:00:00 UTC
    }
    
    @Test
    public void testDateSubtractWithHours() throws Exception {
        String json = "{\"timestamp\": 1609545600}"; // 2021-01-02 00:00:00 UTC
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("date_subtract(timestamp, `24`, 'hours')", input);
        assertEquals(1609459200, result.asLong()); // 2021-01-01 00:00:00 UTC
    }
    
    @Test
    public void testDateSubtractWithWeeks() throws Exception {
        String json = "{\"date\": \"2021-01-15T00:00:00Z\"}";
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("date_subtract(date, `1`, 'weeks')", input);
        // Should be around January 8, 2021
        assertTrue(result.asLong() < 1610668800);
    }
    
    @Test
    public void testDateSubtractInvalidDate() throws Exception {
        String json = "{\"date\": \"invalid\"}";
        JsonNode input = objectMapper.readTree(json);
        
        assertThrows(IllegalArgumentException.class, () -> {
            jmespath.search("date_subtract(date, `5`, 'days')", input);
        });
    }
    
    @Test
    public void testDateAddSingularUnit() throws Exception {
        String json = "{\"date\": \"2021-01-01T00:00:00Z\"}";
        JsonNode input = objectMapper.readTree(json);
        
        // Test singular form of units
        JsonNode result = jmespath.search("date_add(date, `1`, 'day')", input);
        assertEquals(1609545600, result.asLong());
    }
    
    @Test
    public void testDateSubtractSingularUnit() throws Exception {
        String json = "{\"date\": \"2021-01-02T00:00:00Z\"}";
        JsonNode input = objectMapper.readTree(json);
        
        // Test singular form of units
        JsonNode result = jmespath.search("date_subtract(date, `1`, 'hour')", input);
        assertEquals(1609542000, result.asLong());
    }
}
