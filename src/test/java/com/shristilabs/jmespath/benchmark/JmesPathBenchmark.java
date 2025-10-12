package com.shristilabs.jmespath.benchmark;

import com.shristilabs.jmespath.JmesPathExtensions;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

import java.util.concurrent.TimeUnit;

/**
 * JMH Benchmark for JMESPath custom functions.
 * 
 * Run with: mvn clean test-compile exec:java -Dexec.classpathScope=test -Dexec.mainClass=com.example.jmespath.benchmark.JmesPathBenchmark
 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@State(Scope.Benchmark)
@Fork(value = 1, warmups = 1)
@Warmup(iterations = 3, time = 1)
@Measurement(iterations = 5, time = 1)
public class JmesPathBenchmark {
    
    private JmesPathExtensions jmespath;
    private ObjectMapper objectMapper;
    private JsonNode simpleJson;
    private JsonNode complexJson;
    private JsonNode arrayJson;
    
    @Setup
    public void setup() throws Exception {
        jmespath = new JmesPathExtensions();
        objectMapper = new ObjectMapper();
        
        // Simple JSON for basic operations
        simpleJson = objectMapper.readTree("{\"name\": \"john doe\", \"age\": 30}");
        
        // Complex nested JSON
        complexJson = objectMapper.readTree(
            "{\"user\": {\"profile\": {\"firstName\": \"john\", \"lastName\": \"doe\", " +
            "\"email\": \"john.doe@example.com\"}, \"settings\": {\"theme\": \"dark\", \"language\": \"en\"}}}"
        );
        
        // Array JSON for testing with multiple items
        arrayJson = objectMapper.readTree(
            "{\"users\": [{\"name\": \"alice\"}, {\"name\": \"bob\"}, {\"name\": \"charlie\"}, " +
            "{\"name\": \"david\"}, {\"name\": \"eve\"}]}"
        );
    }
    
    @Benchmark
    public JsonNode benchmarkToUpperSimple() {
        return jmespath.search("to_upper(name)", simpleJson);
    }
    
    @Benchmark
    public JsonNode benchmarkToUpperNested() {
        return jmespath.search("to_upper(user.profile.firstName)", complexJson);
    }
    
    @Benchmark
    public JsonNode benchmarkToUpperWithLocale() {
        return jmespath.search("to_upper(name, 'en-US')", simpleJson);
    }
    
    @Benchmark
    public JsonNode benchmarkToUpperOnArray() {
        return jmespath.search("users[*].to_upper(name)", arrayJson);
    }
    
    @Benchmark
    public JsonNode benchmarkComplexExpression() {
        return jmespath.search("user.profile.{first: to_upper(firstName), last: to_upper(lastName)}", complexJson);
    }
    
    @Benchmark
    public JsonNode benchmarkStandardJmesPathQuery() {
        // Baseline: standard JMESPath without custom functions
        return jmespath.search("user.profile.firstName", complexJson);
    }
    
    @Benchmark
    public JsonNode benchmarkArrayProjection() {
        // Baseline: standard array projection
        return jmespath.search("users[*].name", arrayJson);
    }
    
    @Benchmark
    public String benchmarkToUpperWithStringInput() throws Exception {
        return jmespath.search("to_upper(name)", "{\"name\": \"john doe\"}");
    }
    
    @Benchmark
    public JsonNode benchmarkMultipleToUpperCalls() {
        return jmespath.search(
            "{first: to_upper(user.profile.firstName), last: to_upper(user.profile.lastName), " +
            "email: to_upper(user.profile.email)}", 
            complexJson
        );
    }
    
    @Benchmark
    public JsonNode benchmarkChainedOperations() {
        return jmespath.search("to_upper(user.profile.firstName) || to_upper(user.profile.lastName)", complexJson);
    }
    
    /**
     * Main method to run benchmarks.
     */
    public static void main(String[] args) throws RunnerException {
        Options opt = new OptionsBuilder()
            .include(JmesPathBenchmark.class.getSimpleName())
            .forks(1)
            .build();
        
        new Runner(opt).run();
    }
}
