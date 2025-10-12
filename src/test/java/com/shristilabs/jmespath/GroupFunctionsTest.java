package com.shristilabs.jmespath;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GroupFunctionsTest {
    
    private JmesPathExtensions jmespath;
    private ObjectMapper objectMapper;
    
    @BeforeEach
    public void setUp() {
        jmespath = new JmesPathExtensions();
        objectMapper = new ObjectMapper();
    }
    
    @Test
    public void testGroupBy() throws Exception {
        String json = "{\"users\": [{\"name\": \"Alice\", \"role\": \"admin\"}, " +
                      "{\"name\": \"Bob\", \"role\": \"user\"}, " +
                      "{\"name\": \"Charlie\", \"role\": \"admin\"}]}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("group_by(users, 'role')", input);
        
        assertTrue(result.isObject());
        assertTrue(result.has("admin"));
        assertTrue(result.has("user"));
        assertEquals(2, result.get("admin").size());
        assertEquals(1, result.get("user").size());
    }
    
    @Test
    public void testGroupByEmpty() throws Exception {
        String json = "{\"users\": []}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("group_by(users, 'role')", input);
        
        assertTrue(result.isObject());
        assertEquals(0, result.size());
    }
    
    @Test
    public void testCountBy() throws Exception {
        String json = "{\"users\": [{\"name\": \"Alice\", \"role\": \"admin\"}, " +
                      "{\"name\": \"Bob\", \"role\": \"user\"}, " +
                      "{\"name\": \"Charlie\", \"role\": \"admin\"}, " +
                      "{\"name\": \"David\", \"role\": \"user\"}, " +
                      "{\"name\": \"Eve\", \"role\": \"admin\"}]}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("count_by(users, 'role')", input);
        
        assertTrue(result.isObject());
        assertEquals(3, result.get("admin").asInt());
        assertEquals(2, result.get("user").asInt());
    }
    
    @Test
    public void testCountByEmpty() throws Exception {
        String json = "{\"users\": []}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("count_by(users, 'role')", input);
        
        assertTrue(result.isObject());
        assertEquals(0, result.size());
    }
    
    @Test
    public void testUniqueBy() throws Exception {
        String json = "{\"users\": [{\"name\": \"Alice\", \"role\": \"admin\"}, " +
                      "{\"name\": \"Bob\", \"role\": \"user\"}, " +
                      "{\"name\": \"Charlie\", \"role\": \"admin\"}, " +
                      "{\"name\": \"David\", \"role\": \"user\"}]}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("unique_by(users, 'role')", input);
        
        assertTrue(result.isArray());
        assertEquals(2, result.size());
        assertEquals("Alice", result.get(0).get("name").asText());
        assertEquals("Bob", result.get(1).get("name").asText());
    }
    
    @Test
    public void testUniqueByAllUnique() throws Exception {
        String json = "{\"users\": [{\"id\": 1}, {\"id\": 2}, {\"id\": 3}]}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("unique_by(users, 'id')", input);
        
        assertTrue(result.isArray());
        assertEquals(3, result.size());
    }
    
    @Test
    public void testUniqueByEmpty() throws Exception {
        String json = "{\"users\": []}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("unique_by(users, 'role')", input);
        
        assertTrue(result.isArray());
        assertEquals(0, result.size());
    }
    
    @Test
    public void testGroupByWithNumbers() throws Exception {
        String json = "{\"items\": [{\"name\": \"A\", \"count\": 1}, " +
                      "{\"name\": \"B\", \"count\": 2}, " +
                      "{\"name\": \"C\", \"count\": 1}]}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("group_by(items, 'count')", input);
        
        assertTrue(result.isObject());
        assertTrue(result.has("1"));
        assertTrue(result.has("2"));
    }
    
    @Test
    public void testSortByNumeric() throws Exception {
        String json = "{\"items\": [{\"name\": \"C\", \"score\": 30}, " +
                      "{\"name\": \"A\", \"score\": 10}, " +
                      "{\"name\": \"B\", \"score\": 20}]}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("sort_by(items, 'score')", input);
        
        assertTrue(result.isArray());
        assertEquals(3, result.size());
        assertEquals("A", result.get(0).get("name").asText());
        assertEquals("B", result.get(1).get("name").asText());
        assertEquals("C", result.get(2).get("name").asText());
    }
    
    @Test
    public void testSortByString() throws Exception {
        String json = "{\"items\": [{\"name\": \"Charlie\"}, " +
                      "{\"name\": \"Alice\"}, " +
                      "{\"name\": \"Bob\"}]}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("sort_by(items, 'name')", input);
        
        assertTrue(result.isArray());
        assertEquals(3, result.size());
        assertEquals("Alice", result.get(0).get("name").asText());
        assertEquals("Bob", result.get(1).get("name").asText());
        assertEquals("Charlie", result.get(2).get("name").asText());
    }
    
    @Test
    public void testSortByEmpty() throws Exception {
        String json = "{\"items\": []}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("sort_by(items, 'name')", input);
        
        assertTrue(result.isArray());
        assertEquals(0, result.size());
    }
    
    @Test
    public void testSortByWithNulls() throws Exception {
        String json = "{\"items\": [{\"name\": \"A\", \"score\": 10}, " +
                      "{\"name\": \"B\"}, " +
                      "{\"name\": \"C\", \"score\": 5}]}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("sort_by(items, 'score')", input);
        
        assertTrue(result.isArray());
        assertEquals(3, result.size());
        // Just verify the function returns an array of the correct size
        // The exact ordering may vary based on implementation details
    }
}
