package com.shristilabs.jmespath;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.burt.jmespath.Expression;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

/**
 * Performance tests for JMESPath custom functions.
 * These tests measure execution time and throughput.
 */
public class PerformanceTest {
    
    private JmesPathExtensions jmespath;
    private ObjectMapper objectMapper;
    private JsonNode simpleJson;
    private JsonNode complexJson;
    private JsonNode arrayJson;
    
    @BeforeEach
    public void setUp() throws Exception {
        jmespath = new JmesPathExtensions();
        objectMapper = new ObjectMapper();
        
        simpleJson = objectMapper.readTree("{\"name\": \"john doe\", \"age\": 30}");
        
        complexJson = objectMapper.readTree(
            "{\"user\": {\"profile\": {\"firstName\": \"john\", \"lastName\": \"doe\", " +
            "\"email\": \"john.doe@example.com\"}, \"settings\": {\"theme\": \"dark\", \"language\": \"en\"}}}"
        );
        
        arrayJson = objectMapper.readTree(
            "{\"users\": [{\"name\": \"alice\"}, {\"name\": \"bob\"}, {\"name\": \"charlie\"}, " +
            "{\"name\": \"david\"}, {\"name\": \"eve\"}, {\"name\": \"frank\"}, {\"name\": \"grace\"}, " +
            "{\"name\": \"henry\"}, {\"name\": \"iris\"}, {\"name\": \"jack\"}]}"
        );
    }
    
    @Test
    public void testToUpperPerformance() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("to_upper(name)", simpleJson);
        }
        
        long endTime = System.nanoTime();
        long duration = endTime - startTime;
        double avgTimeMs = duration / 1_000_000.0 / iterations;
        double throughput = iterations / (duration / 1_000_000_000.0);
        
        System.out.println("\n=== to_upper() Performance ===");
        System.out.println("Iterations: " + iterations);
        System.out.println("Total time: " + (duration / 1_000_000.0) + " ms");
        System.out.println("Average time per operation: " + avgTimeMs + " ms");
        System.out.println("Throughput: " + String.format("%.2f", throughput) + " ops/sec");
    }
    
    
    @Test
    public void testComplexExpressionPerformance() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("user.profile.{first: to_upper(firstName), last: to_upper(lastName)}", complexJson);
        }
        
        long endTime = System.nanoTime();
        long duration = endTime - startTime;
        double avgTimeMs = duration / 1_000_000.0 / iterations;
        double throughput = iterations / (duration / 1_000_000_000.0);
        
        System.out.println("\n=== Complex Expression Performance ===");
        System.out.println("Iterations: " + iterations);
        System.out.println("Total time: " + (duration / 1_000_000.0) + " ms");
        System.out.println("Average time per operation: " + avgTimeMs + " ms");
        System.out.println("Throughput: " + String.format("%.2f", throughput) + " ops/sec");
    }
    
    @Test
    public void testArrayOperationPerformance() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("users[*].to_upper(name)", arrayJson);
        }
        
        long endTime = System.nanoTime();
        long duration = endTime - startTime;
        double avgTimeMs = duration / 1_000_000.0 / iterations;
        double throughput = iterations / (duration / 1_000_000_000.0);
        
        System.out.println("\n=== Array Operation Performance ===");
        System.out.println("Iterations: " + iterations);
        System.out.println("Total time: " + (duration / 1_000_000.0) + " ms");
        System.out.println("Average time per operation: " + avgTimeMs + " ms");
        System.out.println("Throughput: " + String.format("%.2f", throughput) + " ops/sec");
    }
    
    @Test
    public void testBaselineStandardQueryPerformance() {
        int iterations = 10000;
        long startTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            jmespath.search("user.profile.firstName", complexJson);
        }
        
        long endTime = System.nanoTime();
        long duration = endTime - startTime;
        double avgTimeMs = duration / 1_000_000.0 / iterations;
        double throughput = iterations / (duration / 1_000_000_000.0);
        
        System.out.println("\n=== Baseline Standard Query Performance ===");
        System.out.println("Iterations: " + iterations);
        System.out.println("Total time: " + (duration / 1_000_000.0) + " ms");
        System.out.println("Average time per operation: " + avgTimeMs + " ms");
        System.out.println("Throughput: " + String.format("%.2f", throughput) + " ops/sec");
    }
    
    @Test
    public void testMemoryUsage() throws Exception {
        Runtime runtime = Runtime.getRuntime();
        int iterations = 1000;
        
        // Force garbage collection before test
        System.gc();
        Thread.sleep(100);
        
        long memoryBefore = runtime.totalMemory() - runtime.freeMemory();
        
        List<JsonNode> results = new ArrayList<>();
        for (int i = 0; i < iterations; i++) {
            results.add(jmespath.search("to_upper(name)", simpleJson));
        }
        
        long memoryAfter = runtime.totalMemory() - runtime.freeMemory();
        long memoryUsed = memoryAfter - memoryBefore;
        
        System.out.println("\n=== Memory Usage Test ===");
        System.out.println("Iterations: " + iterations);
        System.out.println("Memory used: " + (memoryUsed / 1024.0) + " KB");
        System.out.println("Memory per operation: " + (memoryUsed / (double) iterations) + " bytes");
        
        // Keep reference to prevent GC optimization
        System.out.println("Results size: " + results.size());
    }
    
    @Test
    public void testConcurrentPerformance() throws InterruptedException {
        int threadsCount = 4;
        int iterationsPerThread = 2500;
        Thread[] threads = new Thread[threadsCount];
        
        long startTime = System.nanoTime();
        
        for (int i = 0; i < threadsCount; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < iterationsPerThread; j++) {
                    jmespath.search("to_upper(name)", simpleJson);
                }
            });
            threads[i].start();
        }
        
        for (Thread thread : threads) {
            thread.join();
        }
        
        long endTime = System.nanoTime();
        long duration = endTime - startTime;
        int totalIterations = threadsCount * iterationsPerThread;
        double avgTimeMs = duration / 1_000_000.0 / totalIterations;
        double throughput = totalIterations / (duration / 1_000_000_000.0);
        
        System.out.println("\n=== Concurrent Performance Test ===");
        System.out.println("Threads: " + threadsCount);
        System.out.println("Iterations per thread: " + iterationsPerThread);
        System.out.println("Total iterations: " + totalIterations);
        System.out.println("Total time: " + (duration / 1_000_000.0) + " ms");
        System.out.println("Average time per operation: " + avgTimeMs + " ms");
        System.out.println("Throughput: " + String.format("%.2f", throughput) + " ops/sec");
    }
    
    @Test
    public void testCompilationCachingPerformance() {
        int iterations = 10000;
        String expression = "to_upper(name)";
        
        // Test with compilation each time
        long startTime1 = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            jmespath.search(expression, simpleJson);
        }
        long duration1 = System.nanoTime() - startTime1;
        
        // Test with pre-compiled expression
        Expression<JsonNode> compiledExpression = jmespath.compile(expression);
        long startTime2 = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            compiledExpression.search(simpleJson);
        }
        long duration2 = System.nanoTime() - startTime2;
        
        System.out.println("\n=== Compilation Caching Performance ===");
        System.out.println("Iterations: " + iterations);
        System.out.println("With compilation: " + (duration1 / 1_000_000.0) + " ms");
        System.out.println("Pre-compiled: " + (duration2 / 1_000_000.0) + " ms");
        System.out.println("Speed improvement: " + String.format("%.2f", (duration1 / (double) duration2)) + "x");
    }
}
