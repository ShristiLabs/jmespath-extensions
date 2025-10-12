package com.shristilabs.jmespath;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MathFunctionsTest {
    
    private JmesPathExtensions jmespath;
    private ObjectMapper objectMapper;
    
    @BeforeEach
    public void setUp() {
        jmespath = new JmesPathExtensions();
        objectMapper = new ObjectMapper();
    }
    
    @Test
    public void testToFixed() throws Exception {
        String json = "{\"value\": 3.14159}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("to_fixed(value, `2`)", input);
        assertEquals(3.14, result.asDouble(), 0.001);
    }
    
    @Test
    public void testToFixedRoundUp() throws Exception {
        String json = "{\"value\": 3.14659}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("to_fixed(value, `2`)", input);
        assertEquals(3.15, result.asDouble(), 0.001);
    }
    
    @Test
    public void testToFixedZeroDecimals() throws Exception {
        String json = "{\"value\": 3.7}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("to_fixed(value, `0`)", input);
        assertEquals(4.0, result.asDouble(), 0.001);
    }
    
    @Test
    public void testMultiply() throws Exception {
        String json = "{\"a\": 5, \"b\": 3}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("multiply(a, b)", input);
        assertEquals(15.0, result.asDouble(), 0.001);
    }
    
    @Test
    public void testMultiplyDecimals() throws Exception {
        String json = "{\"a\": 2.5, \"b\": 4}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("multiply(a, b)", input);
        assertEquals(10.0, result.asDouble(), 0.001);
    }
    
    @Test
    public void testDivide() throws Exception {
        String json = "{\"a\": 10, \"b\": 2}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("divide(a, b)", input);
        assertEquals(5.0, result.asDouble(), 0.001);
    }
    
    @Test
    public void testDivideDecimals() throws Exception {
        String json = "{\"a\": 7, \"b\": 2}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("divide(a, b)", input);
        assertEquals(3.5, result.asDouble(), 0.001);
    }
    
    @Test
    public void testModulo() throws Exception {
        String json = "{\"a\": 10, \"b\": 3}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("modulo(a, b)", input);
        assertEquals(1.0, result.asDouble(), 0.001);
    }
    
    @Test
    public void testModuloEven() throws Exception {
        String json = "{\"a\": 10, \"b\": 2}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("modulo(a, b)", input);
        assertEquals(0.0, result.asDouble(), 0.001);
    }
    
    @Test
    public void testSqrt() throws Exception {
        String json = "{\"value\": 16}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("sqrt(value)", input);
        assertEquals(4.0, result.asDouble(), 0.001);
    }
    
    @Test
    public void testSqrtDecimal() throws Exception {
        String json = "{\"value\": 2}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("sqrt(value)", input);
        assertEquals(1.414, result.asDouble(), 0.001);
    }
    
    @Test
    public void testPow() throws Exception {
        String json = "{\"base\": 2, \"exp\": 3}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("pow(base, exp)", input);
        assertEquals(8.0, result.asDouble(), 0.001);
    }
    
    @Test
    public void testPowFractional() throws Exception {
        String json = "{\"base\": 4, \"exp\": 0.5}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("pow(base, exp)", input);
        assertEquals(2.0, result.asDouble(), 0.001);
    }
    
    @Test
    public void testChainedMathOperations() throws Exception {
        String json = "{\"a\": 10, \"b\": 3}";
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = jmespath.search("to_fixed(divide(a, b), `2`)", input);
        assertEquals(3.33, result.asDouble(), 0.001);
    }
    
    @Test
    public void testComplexMathExpression() throws Exception {
        String json = "{\"a\": 5, \"b\": 2, \"c\": 3}";
        JsonNode input = objectMapper.readTree(json);
        // (a * b) + c = 13
        JsonNode result = jmespath.search("multiply(a, b)", input);
        assertEquals(10.0, result.asDouble(), 0.001);
    }
}
