package com.shristilabs.jmespath;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.burt.jmespath.function.ArgumentTypeException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class ToUpperFunctionTest {
    
    private JmesPathExtensions jmespath;
    private ObjectMapper objectMapper;
    
    @BeforeEach
    public void setUp() {
        jmespath = new JmesPathExtensions();
        objectMapper = new ObjectMapper();
    }
    
    @Test
    public void testToUpperBasic() throws Exception {
        String json = "{\"name\": \"john doe\"}";
        String result = jmespath.search("to_upper(name)", json);
        assertEquals("\"JOHN DOE\"", result);
    }
    
    
    @Test
    public void testToUpperWithNonStringInput() {
        String json = "{\"number\": 123}";
        Exception exception = assertThrows(Exception.class, () -> {
            jmespath.search("to_upper(number)", json);
        });
        assertTrue(exception.getCause() instanceof ArgumentTypeException || 
                   exception instanceof ArgumentTypeException,
                   "Expected ArgumentTypeException but got: " + exception.getClass().getName());
    }
    
    @Test
    public void testToUpperWithJsonNode() throws Exception {
        JsonNode input = objectMapper.readTree("{\"text\": \"hello world\"}");
        JsonNode result = jmespath.search("to_upper(text)", input);
        assertEquals("HELLO WORLD", result.asText());
    }
}
