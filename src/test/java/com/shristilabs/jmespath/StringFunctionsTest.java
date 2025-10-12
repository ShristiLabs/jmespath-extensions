package com.shristilabs.jmespath;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StringFunctionsTest {
    
    private JmesPathExtensions jmespath;
    private ObjectMapper objectMapper;
    
    @BeforeEach
    public void setUp() {
        jmespath = new JmesPathExtensions();
        objectMapper = new ObjectMapper();
    }
    
    @Test
    public void testToUpper() throws Exception {
        String json = "{\"name\": \"john doe\"}";
        String result = jmespath.search("to_upper(name)", json);
        assertEquals("\"JOHN DOE\"", result);
    }
    
    @Test
    public void testToLower() throws Exception {
        String json = "{\"name\": \"JOHN DOE\"}";
        String result = jmespath.search("to_lower(name)", json);
        assertEquals("\"john doe\"", result);
    }
    
    @Test
    public void testTrim() throws Exception {
        String json = "{\"text\": \"  hello world  \"}";
        String result = jmespath.search("trim(text)", json);
        assertEquals("\"hello world\"", result);
    }
    
    @Test
    public void testTrimNoWhitespace() throws Exception {
        String json = "{\"text\": \"hello\"}";
        String result = jmespath.search("trim(text)", json);
        assertEquals("\"hello\"", result);
    }
    
    @Test
    public void testReplace() throws Exception {
        String json = "{\"text\": \"hello world\"}";
        String result = jmespath.search("replace(text, 'world', 'universe')", json);
        assertEquals("\"hello universe\"", result);
    }
    
    @Test
    public void testReplaceMultiple() throws Exception {
        String json = "{\"text\": \"foo bar foo\"}";
        String result = jmespath.search("replace(text, 'foo', 'baz')", json);
        assertEquals("\"baz bar baz\"", result);
    }
    
    @Test
    public void testSubstring() throws Exception {
        String json = "{\"text\": \"hello world\"}";
        String result = jmespath.search("substring(text, `0`, `5`)", json);
        assertEquals("\"hello\"", result);
    }
    
    @Test
    public void testSubstringMiddle() throws Exception {
        String json = "{\"text\": \"hello world\"}";
        String result = jmespath.search("substring(text, `6`, `5`)", json);
        assertEquals("\"world\"", result);
    }
    
    @Test
    public void testSubstringNegativeStart() throws Exception {
        String json = "{\"text\": \"hello world\"}";
        String result = jmespath.search("substring(text, `-5`, `5`)", json);
        assertEquals("\"world\"", result);
    }
    
    @Test
    public void testSubstringBeyondLength() throws Exception {
        String json = "{\"text\": \"hello\"}";
        String result = jmespath.search("substring(text, `0`, `100`)", json);
        assertEquals("\"hello\"", result);
    }
    
    @Test
    public void testChainedStringOperations() throws Exception {
        String json = "{\"text\": \"  HELLO WORLD  \"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("to_lower(trim(text))", input);
        assertEquals("hello world", result.asText());
    }
    
    @Test
    public void testIsEmptyTrue() throws Exception {
        String json = "{\"text\": \"\"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("is_empty(text)", input);
        assertTrue(result.asBoolean());
    }
    
    @Test
    public void testIsEmptyFalse() throws Exception {
        String json = "{\"text\": \"hello\"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("is_empty(text)", input);
        assertFalse(result.asBoolean());
    }
    
    @Test
    public void testIsEmptyWithWhitespace() throws Exception {
        String json = "{\"text\": \"   \"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("is_empty(text)", input);
        assertFalse(result.asBoolean()); // Not empty, contains whitespace
    }
    
    @Test
    public void testIsBlankTrue() throws Exception {
        String json = "{\"text\": \"\"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("is_blank(text)", input);
        assertTrue(result.asBoolean());
    }
    
    @Test
    public void testIsBlankWithWhitespace() throws Exception {
        String json = "{\"text\": \"   \"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("is_blank(text)", input);
        assertTrue(result.asBoolean()); // Blank because only whitespace
    }
    
    @Test
    public void testIsBlankFalse() throws Exception {
        String json = "{\"text\": \"hello\"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("is_blank(text)", input);
        assertFalse(result.asBoolean());
    }
    
    @Test
    public void testIsBlankWithMixedWhitespace() throws Exception {
        String json = "{\"text\": \"  \\t\\n  \"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("is_blank(text)", input);
        assertTrue(result.asBoolean());
    }
    
    // New string functions tests
    
    @Test
    public void testSplit() throws Exception {
        String json = "{\"text\": \"hello,world,test\"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("split(text, ',')", input);
        
        assertTrue(result.isArray());
        assertEquals(3, result.size());
        assertEquals("hello", result.get(0).asText());
        assertEquals("world", result.get(1).asText());
        assertEquals("test", result.get(2).asText());
    }
    
    @Test
    public void testSplitWithSpace() throws Exception {
        String json = "{\"text\": \"hello world test\"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("split(text, ' ')", input);
        
        assertTrue(result.isArray());
        assertEquals(3, result.size());
        assertEquals("hello", result.get(0).asText());
        assertEquals("world", result.get(1).asText());
        assertEquals("test", result.get(2).asText());
    }
    
    @Test
    public void testSplitNoDelimiter() throws Exception {
        String json = "{\"text\": \"hello\"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("split(text, ',')", input);
        
        assertTrue(result.isArray());
        assertEquals(1, result.size());
        assertEquals("hello", result.get(0).asText());
    }
    
    @Test
    public void testSplitEmptyParts() throws Exception {
        String json = "{\"text\": \"hello,,world\"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("split(text, ',')", input);
        
        assertTrue(result.isArray());
        assertEquals(3, result.size());
        assertEquals("hello", result.get(0).asText());
        assertEquals("", result.get(1).asText());
        assertEquals("world", result.get(2).asText());
    }
    
    @Test
    public void testTrimLeft() throws Exception {
        String json = "{\"text\": \"  hello world  \"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("trim_left(text)", input);
        assertEquals("hello world  ", result.asText());
    }
    
    @Test
    public void testTrimLeftNoWhitespace() throws Exception {
        String json = "{\"text\": \"hello\"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("trim_left(text)", input);
        assertEquals("hello", result.asText());
    }
    
    @Test
    public void testTrimRight() throws Exception {
        String json = "{\"text\": \"  hello world  \"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("trim_right(text)", input);
        assertEquals("  hello world", result.asText());
    }
    
    @Test
    public void testTrimRightNoWhitespace() throws Exception {
        String json = "{\"text\": \"hello\"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("trim_right(text)", input);
        assertEquals("hello", result.asText());
    }
    
    @Test
    public void testPadLeft() throws Exception {
        String json = "{\"text\": \"hello\"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("pad_left(text, `10`, '0')", input);
        assertEquals("00000hello", result.asText());
    }
    
    @Test
    public void testPadLeftWithSpace() throws Exception {
        String json = "{\"text\": \"hello\"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("pad_left(text, `10`, ' ')", input);
        assertEquals("     hello", result.asText());
    }
    
    @Test
    public void testPadLeftNoChange() throws Exception {
        String json = "{\"text\": \"hello world\"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("pad_left(text, `5`, '0')", input);
        assertEquals("hello world", result.asText());
    }
    
    @Test
    public void testPadRight() throws Exception {
        String json = "{\"text\": \"hello\"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("pad_right(text, `10`, '0')", input);
        assertEquals("hello00000", result.asText());
    }
    
    @Test
    public void testPadRightWithSpace() throws Exception {
        String json = "{\"text\": \"hello\"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("pad_right(text, `10`, ' ')", input);
        assertEquals("hello     ", result.asText());
    }
    
    @Test
    public void testPadRightNoChange() throws Exception {
        String json = "{\"text\": \"hello world\"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("pad_right(text, `5`, '0')", input);
        assertEquals("hello world", result.asText());
    }
    
    @Test
    public void testPadLeftMultiChar() throws Exception {
        String json = "{\"text\": \"hi\"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("pad_left(text, `8`, 'ab')", input);
        assertEquals("abababhi", result.asText());
    }
    
    @Test
    public void testPadRightMultiChar() throws Exception {
        String json = "{\"text\": \"hi\"}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("pad_right(text, `8`, 'ab')", input);
        assertEquals("hiababab", result.asText());
    }
}
