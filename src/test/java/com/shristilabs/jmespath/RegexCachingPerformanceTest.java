package com.shristilabs.jmespath;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Performance test to demonstrate the benefits of regex pattern caching.
 * This test shows that repeated use of the same pattern benefits from caching.
 */
public class RegexCachingPerformanceTest {
    
    private JmesPathExtensions jmespath;
    private ObjectMapper objectMapper;
    
    @BeforeEach
    public void setUp() {
        jmespath = new JmesPathExtensions();
        objectMapper = new ObjectMapper();
    }
    
    @Test
    public void testRegexMatchPerformance() throws Exception {
        String json = "{\"text\": \"test123abc456def\"}";
        JsonNode input = objectMapper.readTree(json);
        
        int iterations = 10000;
        
        // Warm-up
        for (int i = 0; i < 1000; i++) {
            jmespath.search("regex_match(text, '\\\\d+')", input);
        }
        
        // Measure performance with caching
        long startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            jmespath.search("regex_match(text, '\\\\d+')", input);
        }
        long endTime = System.nanoTime();
        
        double totalTimeMs = (endTime - startTime) / 1_000_000.0;
        double avgTimeMs = totalTimeMs / iterations;
        double throughput = (iterations / totalTimeMs) * 1000;
        
        System.out.println("\n=== Regex Match with Pattern Caching ===");
        System.out.println("Iterations: " + iterations);
        System.out.println("Total time: " + String.format("%.3f", totalTimeMs) + " ms");
        System.out.println("Average time per operation: " + String.format("%.6f", avgTimeMs) + " ms");
        System.out.println("Throughput: " + String.format("%.2f", throughput) + " ops/sec");
    }
    
    @Test
    public void testRegexReplacePerformance() throws Exception {
        String json = "{\"text\": \"hello123world456test789\"}";
        JsonNode input = objectMapper.readTree(json);
        
        int iterations = 10000;
        
        // Warm-up
        for (int i = 0; i < 1000; i++) {
            jmespath.search("regex_replace(text, '\\\\d+', 'X')", input);
        }
        
        // Measure performance with caching
        long startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            jmespath.search("regex_replace(text, '\\\\d+', 'X')", input);
        }
        long endTime = System.nanoTime();
        
        double totalTimeMs = (endTime - startTime) / 1_000_000.0;
        double avgTimeMs = totalTimeMs / iterations;
        double throughput = (iterations / totalTimeMs) * 1000;
        
        System.out.println("\n=== Regex Replace with Pattern Caching ===");
        System.out.println("Iterations: " + iterations);
        System.out.println("Total time: " + String.format("%.3f", totalTimeMs) + " ms");
        System.out.println("Average time per operation: " + String.format("%.6f", avgTimeMs) + " ms");
        System.out.println("Throughput: " + String.format("%.2f", throughput) + " ops/sec");
    }
    
    @Test
    public void testRegexExtractPerformance() throws Exception {
        String json = "{\"text\": \"Price: $100, Discount: $20, Tax: $15\"}";
        JsonNode input = objectMapper.readTree(json);
        
        int iterations = 10000;
        
        // Warm-up
        for (int i = 0; i < 1000; i++) {
            jmespath.search("regex_extract(text, '\\\\$\\\\d+')", input);
        }
        
        // Measure performance with caching
        long startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            jmespath.search("regex_extract(text, '\\\\$\\\\d+')", input);
        }
        long endTime = System.nanoTime();
        
        double totalTimeMs = (endTime - startTime) / 1_000_000.0;
        double avgTimeMs = totalTimeMs / iterations;
        double throughput = (iterations / totalTimeMs) * 1000;
        
        System.out.println("\n=== Regex Extract with Pattern Caching ===");
        System.out.println("Iterations: " + iterations);
        System.out.println("Total time: " + String.format("%.3f", totalTimeMs) + " ms");
        System.out.println("Average time per operation: " + String.format("%.6f", avgTimeMs) + " ms");
        System.out.println("Throughput: " + String.format("%.2f", throughput) + " ops/sec");
    }
    
    @Test
    public void testMultiplePatternsCaching() throws Exception {
        String json = "{\"text\": \"test123abc456def789\"}";
        JsonNode input = objectMapper.readTree(json);
        
        int iterations = 5000;
        
        // Test with 3 different patterns to verify cache works for multiple patterns
        String[] patterns = {
            "regex_match(text, '\\\\d+')",
            "regex_match(text, '[a-z]+')",
            "regex_match(text, 'test')"
        };
        
        // Warm-up
        for (int i = 0; i < 500; i++) {
            for (String pattern : patterns) {
                jmespath.search(pattern, input);
            }
        }
        
        // Measure performance
        long startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            for (String pattern : patterns) {
                jmespath.search(pattern, input);
            }
        }
        long endTime = System.nanoTime();
        
        int totalOps = iterations * patterns.length;
        double totalTimeMs = (endTime - startTime) / 1_000_000.0;
        double avgTimeMs = totalTimeMs / totalOps;
        double throughput = (totalOps / totalTimeMs) * 1000;
        
        System.out.println("\n=== Multiple Patterns Caching Test ===");
        System.out.println("Patterns: " + patterns.length);
        System.out.println("Iterations per pattern: " + iterations);
        System.out.println("Total operations: " + totalOps);
        System.out.println("Total time: " + String.format("%.3f", totalTimeMs) + " ms");
        System.out.println("Average time per operation: " + String.format("%.6f", avgTimeMs) + " ms");
        System.out.println("Throughput: " + String.format("%.2f", throughput) + " ops/sec");
    }
}
