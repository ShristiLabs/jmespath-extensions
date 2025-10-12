package com.shristilabs.jmespath;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FilterFunctionsTest {
    
    private JmesPathExtensions jmespath;
    private ObjectMapper objectMapper;
    
    @BeforeEach
    public void setUp() {
        jmespath = new JmesPathExtensions();
        objectMapper = new ObjectMapper();
    }
    
    @Test
    public void testFilterNotNull() throws Exception {
        String json = "{\"values\": [1, null, 2, null, 3]}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("filter_not_null(values)", input);
        
        assertTrue(result.isArray());
        assertEquals(3, result.size());
        assertEquals(1, result.get(0).asInt());
        assertEquals(2, result.get(1).asInt());
        assertEquals(3, result.get(2).asInt());
    }
    
    @Test
    public void testFilterNotNullAllNull() throws Exception {
        String json = "{\"values\": [null, null, null]}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("filter_not_null(values)", input);
        
        assertTrue(result.isArray());
        assertEquals(0, result.size());
    }
    
    @Test
    public void testFilterNotNullNoNulls() throws Exception {
        String json = "{\"values\": [1, 2, 3]}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("filter_not_null(values)", input);
        
        assertTrue(result.isArray());
        assertEquals(3, result.size());
    }
    
    @Test
    public void testFilterEmpty() throws Exception {
        String json = "{\"values\": [\"hello\", \"\", \"world\", null, [], {}]}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("filter_empty(values)", input);
        
        assertTrue(result.isArray());
        assertEquals(2, result.size());
        assertEquals("hello", result.get(0).asText());
        assertEquals("world", result.get(1).asText());
    }
    
    @Test
    public void testFilterEmptyWithObjects() throws Exception {
        String json = "{\"values\": [{\"a\": 1}, {}, {\"b\": 2}]}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("filter_empty(values)", input);
        
        assertTrue(result.isArray());
        assertEquals(2, result.size());
        assertTrue(result.get(0).has("a"));
        assertTrue(result.get(1).has("b"));
    }
    
    @Test
    public void testTake() throws Exception {
        String json = "{\"values\": [1, 2, 3, 4, 5]}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("take(values, `3`)", input);
        
        assertTrue(result.isArray());
        assertEquals(3, result.size());
        assertEquals(1, result.get(0).asInt());
        assertEquals(2, result.get(1).asInt());
        assertEquals(3, result.get(2).asInt());
    }
    
    @Test
    public void testTakeMoreThanAvailable() throws Exception {
        String json = "{\"values\": [1, 2, 3]}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("take(values, `10`)", input);
        
        assertTrue(result.isArray());
        assertEquals(3, result.size());
    }
    
    @Test
    public void testTakeZero() throws Exception {
        String json = "{\"values\": [1, 2, 3]}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("take(values, `0`)", input);
        
        assertTrue(result.isArray());
        assertEquals(0, result.size());
    }
    
    @Test
    public void testSkip() throws Exception {
        String json = "{\"values\": [1, 2, 3, 4, 5]}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("skip(values, `2`)", input);
        
        assertTrue(result.isArray());
        assertEquals(3, result.size());
        assertEquals(3, result.get(0).asInt());
        assertEquals(4, result.get(1).asInt());
        assertEquals(5, result.get(2).asInt());
    }
    
    @Test
    public void testSkipMoreThanAvailable() throws Exception {
        String json = "{\"values\": [1, 2, 3]}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("skip(values, `10`)", input);
        
        assertTrue(result.isArray());
        assertEquals(0, result.size());
    }
    
    @Test
    public void testSkipZero() throws Exception {
        String json = "{\"values\": [1, 2, 3]}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("skip(values, `0`)", input);
        
        assertTrue(result.isArray());
        assertEquals(3, result.size());
    }
    
    @Test
    public void testTakeAndSkipCombined() throws Exception {
        String json = "{\"values\": [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("take(skip(values, `3`), `4`)", input);
        
        assertTrue(result.isArray());
        assertEquals(4, result.size());
        assertEquals(4, result.get(0).asInt());
        assertEquals(5, result.get(1).asInt());
        assertEquals(6, result.get(2).asInt());
        assertEquals(7, result.get(3).asInt());
    }
}
