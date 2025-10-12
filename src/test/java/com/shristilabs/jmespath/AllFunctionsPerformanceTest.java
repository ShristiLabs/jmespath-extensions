package com.shristilabs.jmespath;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Comprehensive performance tests for all custom JMESPath functions.
 */
public class AllFunctionsPerformanceTest {
    
    private JmesPathExtensions jmespath;
    private ObjectMapper objectMapper;
    private JsonNode stringData;
    private JsonNode mathData;
    private JsonNode groupData;
    private JsonNode filterData;
    
    @BeforeEach
    public void setUp() throws Exception {
        jmespath = new JmesPathExtensions();
        objectMapper = new ObjectMapper();
        
        // String test data
        stringData = objectMapper.readTree(
            "{\"text\": \"  Hello World  \", \"name\": \"john doe\"}"
        );
        
        // Math test data
        mathData = objectMapper.readTree(
            "{\"value\": -42.7, \"base\": 2, \"exp\": 10}"
        );
        
        // Group test data
        groupData = objectMapper.readTree(
            "{\"users\": [" +
            "{\"name\": \"Alice\", \"role\": \"admin\", \"age\": 30}," +
            "{\"name\": \"Bob\", \"role\": \"user\", \"age\": 25}," +
            "{\"name\": \"Charlie\", \"role\": \"admin\", \"age\": 35}," +
            "{\"name\": \"David\", \"role\": \"user\", \"age\": 28}," +
            "{\"name\": \"Eve\", \"role\": \"admin\", \"age\": 32}," +
            "{\"name\": \"Frank\", \"role\": \"user\", \"age\": 27}," +
            "{\"name\": \"Grace\", \"role\": \"admin\", \"age\": 29}," +
            "{\"name\": \"Henry\", \"role\": \"user\", \"age\": 26}" +
            "]}"
        );
        
        // Filter test data
        filterData = objectMapper.readTree(
            "{\"values\": [1, null, 2, \"\", 3, null, 4, \"\", 5, 6, 7, 8, 9, 10]}"
        );
    }
    
    // ==================== STRING FUNCTIONS ====================
    
    @Test
    public void benchmarkToUpper() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("to_upper(name)", stringData);
        }
        
        printResults("to_upper()", iterations, startTime);
    }
    
    @Test
    public void benchmarkToLower() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("to_lower(text)", stringData);
        }
        
        printResults("to_lower()", iterations, startTime);
    }
    
    @Test
    public void benchmarkTrim() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("trim(text)", stringData);
        }
        
        printResults("trim()", iterations, startTime);
    }
    
    @Test
    public void benchmarkReplace() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("replace(text, 'World', 'Universe')", stringData);
        }
        
        printResults("replace()", iterations, startTime);
    }
    
    @Test
    public void benchmarkSubstring() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("substring(text, `0`, `5`)", stringData);
        }
        
        printResults("substring()", iterations, startTime);
    }
    
    @Test
    public void benchmarkIsEmpty() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("is_empty(text)", stringData);
        }
        
        printResults("is_empty()", iterations, startTime);
    }
    
    @Test
    public void benchmarkIsBlank() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("is_blank(text)", stringData);
        }
        
        printResults("is_blank()", iterations, startTime);
    }
    
    @Test
    public void benchmarkChainedStringOps() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("to_upper(trim(text))", stringData);
        }
        
        printResults("Chained String Ops (to_upper + trim)", iterations, startTime);
    }
    
    // ==================== MATH FUNCTIONS ====================
    
    @Test
    public void benchmarkToFixed() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("to_fixed(value, `2`)", mathData);
        }
        
        printResults("to_fixed()", iterations, startTime);
    }
    
    @Test
    public void benchmarkMultiply() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("multiply(base, exp)", mathData);
        }
        
        printResults("multiply()", iterations, startTime);
    }
    
    @Test
    public void benchmarkDivide() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("divide(exp, base)", mathData);
        }
        
        printResults("divide()", iterations, startTime);
    }
    
    @Test
    public void benchmarkModulo() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("modulo(exp, base)", mathData);
        }
        
        printResults("modulo()", iterations, startTime);
    }
    
    @Test
    public void benchmarkSqrt() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("sqrt(exp)", mathData);
        }
        
        printResults("sqrt()", iterations, startTime);
    }
    
    @Test
    public void benchmarkPow() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("pow(base, exp)", mathData);
        }
        
        printResults("pow()", iterations, startTime);
    }
    
    @Test
    public void benchmarkChainedMathOps() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("to_fixed(divide(exp, base), `2`)", mathData);
        }
        
        printResults("Chained Math Ops (to_fixed + divide)", iterations, startTime);
    }
    
    // ==================== GROUP FUNCTIONS ====================
    
    @Test
    public void benchmarkGroupBy() {
        int iterations = 5000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("group_by(users, 'role')", groupData);
        }
        
        printResults("group_by()", iterations, startTime);
    }
    
    @Test
    public void benchmarkCountBy() {
        int iterations = 5000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("count_by(users, 'role')", groupData);
        }
        
        printResults("count_by()", iterations, startTime);
    }
    
    @Test
    public void benchmarkUniqueBy() {
        int iterations = 5000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("unique_by(users, 'role')", groupData);
        }
        
        printResults("unique_by()", iterations, startTime);
    }
    
    // ==================== FILTER FUNCTIONS ====================
    
    @Test
    public void benchmarkFilterNotNull() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("filter_not_null(values)", filterData);
        }
        
        printResults("filter_not_null()", iterations, startTime);
    }
    
    @Test
    public void benchmarkFilterEmpty() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("filter_empty(values)", filterData);
        }
        
        printResults("filter_empty()", iterations, startTime);
    }
    
    @Test
    public void benchmarkTake() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("take(values, `5`)", filterData);
        }
        
        printResults("take()", iterations, startTime);
    }
    
    @Test
    public void benchmarkSkip() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("skip(values, `5`)", filterData);
        }
        
        printResults("skip()", iterations, startTime);
    }
    
    @Test
    public void benchmarkChainedFilterOps() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("take(filter_not_null(values), `5`)", filterData);
        }
        
        printResults("Chained Filter Ops (take + filter_not_null)", iterations, startTime);
    }
    
    // ==================== COMPLEX SCENARIOS ====================
    
    @Test
    public void benchmarkComplexGroupAndFilter() {
        int iterations = 2000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("take(unique_by(users, 'role'), `3`)", groupData);
        }
        
        printResults("Complex: unique_by + take", iterations, startTime);
    }
    
    @Test
    public void benchmarkComplexMultiFunction() {
        int iterations = 2000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search(
                "users[*].{name: to_upper(name), role: role, age: age}", 
                groupData
            );
        }
        
        printResults("Complex: Array projection with multiple functions", iterations, startTime);
    }
    
    // ==================== HELPER METHOD ====================
    
    private void printResults(String functionName, int iterations, long startTime) {
        long endTime = System.nanoTime();
        long duration = endTime - startTime;
        double avgTimeMs = duration / 1_000_000.0 / iterations;
        double throughput = iterations / (duration / 1_000_000_000.0);
        
        System.out.println(String.format("\n=== %s Performance ===", functionName));
        System.out.println("Iterations: " + iterations);
        System.out.println("Total time: " + String.format("%.3f", duration / 1_000_000.0) + " ms");
        System.out.println("Average time per operation: " + String.format("%.6f", avgTimeMs) + " ms");
        System.out.println("Throughput: " + String.format("%.2f", throughput) + " ops/sec");
    }
}
