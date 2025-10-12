package com.shristilabs.jmespath;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RegexFunctionsTest {
    
    private JmesPathExtensions jmespath;
    private ObjectMapper objectMapper;
    
    @BeforeEach
    public void setUp() {
        jmespath = new JmesPathExtensions();
        objectMapper = new ObjectMapper();
    }
    
    @Test
    public void testRegexMatch() throws Exception {
        String json = "{\"email\": \"test@example.com\", \"text\": \"hello123\"}";
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result1 = jmespath.search("regex_match(email, '[a-z]+@[a-z]+\\\\.[a-z]+')", input);
        assertTrue(result1.asBoolean());
        
        JsonNode result2 = jmespath.search("regex_match(text, '\\\\d+')", input);
        assertTrue(result2.asBoolean());
        
        JsonNode result3 = jmespath.search("regex_match(email, '^[0-9]+$')", input);
        assertFalse(result3.asBoolean());
    }
    
    @Test
    public void testRegexMatchInvalidPattern() throws Exception {
        String json = "{\"text\": \"hello\"}";
        JsonNode input = objectMapper.readTree(json);
        
        // Invalid regex pattern should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            jmespath.search("regex_match(text, '[')", input);
        });
    }
    
    @Test
    public void testRegexReplace() throws Exception {
        String json = "{\"text\": \"hello123world456\"}";
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("regex_replace(text, '\\\\d+', 'X')", input);
        assertEquals("helloXworldX", result.asText());
    }
    
    @Test
    public void testRegexReplaceNoMatch() throws Exception {
        String json = "{\"text\": \"hello world\"}";
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("regex_replace(text, '\\\\d+', 'X')", input);
        assertEquals("hello world", result.asText());
    }
    
    @Test
    public void testRegexReplaceInvalidPattern() throws Exception {
        String json = "{\"text\": \"hello\"}";
        JsonNode input = objectMapper.readTree(json);
        
        // Invalid regex pattern should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            jmespath.search("regex_replace(text, '[', 'X')", input);
        });
    }
    
    @Test
    public void testRegexExtract() throws Exception {
        String json = "{\"text\": \"Price: $100, Discount: $20\"}";
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("regex_extract(text, '\\\\$\\\\d+')", input);
        assertTrue(result.isArray());
        assertEquals(2, result.size());
        assertEquals("$100", result.get(0).asText());
        assertEquals("$20", result.get(1).asText());
    }
    
    @Test
    public void testRegexExtractNoMatches() throws Exception {
        String json = "{\"text\": \"hello world\"}";
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("regex_extract(text, '\\\\d+')", input);
        assertTrue(result.isArray());
        assertEquals(0, result.size());
    }
    
    @Test
    public void testRegexExtractInvalidPattern() throws Exception {
        String json = "{\"text\": \"hello\"}";
        JsonNode input = objectMapper.readTree(json);
        
        // Invalid regex pattern should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            jmespath.search("regex_extract(text, '[')", input);
        });
    }
    
    @Test
    public void testRegexExtractEmails() throws Exception {
        String json = "{\"text\": \"Contact: john@example.com or jane@test.org\"}";
        JsonNode input = objectMapper.readTree(json);
        
        JsonNode result = jmespath.search("regex_extract(text, '[a-z]+@[a-z]+\\\\.[a-z]+')", input);
        assertTrue(result.isArray());
        assertEquals(2, result.size());
        assertEquals("john@example.com", result.get(0).asText());
        assertEquals("jane@test.org", result.get(1).asText());
    }
    
    @Test
    public void testRegexMatchCaching() throws Exception {
        String json = "{\"text\": \"test123\"}";
        JsonNode input = objectMapper.readTree(json);
        
        // First call - pattern will be compiled and cached
        JsonNode result1 = jmespath.search("regex_match(text, '\\\\d+')", input);
        assertTrue(result1.asBoolean());
        
        // Second call - should use cached pattern
        JsonNode result2 = jmespath.search("regex_match(text, '\\\\d+')", input);
        assertTrue(result2.asBoolean());
    }
    
    @Test
    public void testRegexReplaceCaching() throws Exception {
        String json = "{\"text\": \"hello123world456\"}";
        JsonNode input = objectMapper.readTree(json);
        
        // First call - pattern will be compiled and cached
        JsonNode result1 = jmespath.search("regex_replace(text, '\\\\d+', 'X')", input);
        assertEquals("helloXworldX", result1.asText());
        
        // Second call - should use cached pattern
        JsonNode result2 = jmespath.search("regex_replace(text, '\\\\d+', 'Y')", input);
        assertEquals("helloYworldY", result2.asText());
    }
    
    @Test
    public void testRegexExtractCaching() throws Exception {
        String json = "{\"text\": \"Price: $100, Discount: $20\"}";
        JsonNode input = objectMapper.readTree(json);
        
        // First call - pattern will be compiled and cached
        JsonNode result1 = jmespath.search("regex_extract(text, '\\\\$\\\\d+')", input);
        assertEquals(2, result1.size());
        
        // Second call - should use cached pattern
        JsonNode result2 = jmespath.search("regex_extract(text, '\\\\$\\\\d+')", input);
        assertEquals(2, result2.size());
    }
}
