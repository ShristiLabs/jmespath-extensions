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
 * JMH Benchmark for all custom JMESPath functions.
 * 
 * Run with: mvn clean test-compile exec:java -Dexec.classpathScope=test -Dexec.mainClass=com.example.jmespath.benchmark.AllFunctionsBenchmark
 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@State(Scope.Benchmark)
@Fork(value = 1, warmups = 1)
@Warmup(iterations = 3, time = 1)
@Measurement(iterations = 5, time = 1)
public class AllFunctionsBenchmark {
    
    private JmesPathExtensions jmespath;
    private ObjectMapper objectMapper;
    private JsonNode stringData;
    private JsonNode mathData;
    private JsonNode groupData;
    private JsonNode filterData;
    private JsonNode regexData;
    private JsonNode dateData;
    
    @Setup
    public void setup() throws Exception {
        jmespath = new JmesPathExtensions();
        objectMapper = new ObjectMapper();
        
        stringData = objectMapper.readTree(
            "{\"text\": \"  Hello World  \", \"name\": \"john doe\"}"
        );
        
        mathData = objectMapper.readTree(
            "{\"value\": -42.7, \"base\": 2, \"exp\": 10}"
        );
        
        groupData = objectMapper.readTree(
            "{\"users\": [" +
            "{\"name\": \"Alice\", \"role\": \"admin\", \"score\": 85}," +
            "{\"name\": \"Bob\", \"role\": \"user\", \"score\": 92}," +
            "{\"name\": \"Charlie\", \"role\": \"admin\", \"score\": 78}," +
            "{\"name\": \"David\", \"role\": \"user\", \"score\": 88}," +
            "{\"name\": \"Eve\", \"role\": \"admin\", \"score\": 95}" +
            "]}"
        );
        
        filterData = objectMapper.readTree(
            "{\"values\": [1, null, 2, \"\", 3, null, 4, 5]}"
        );
        
        regexData = objectMapper.readTree(
            "{\"email\": \"test@example.com\", \"text\": \"Price: $100, Discount: $20\"}"
        );
        
        dateData = objectMapper.readTree(
            "{\"date1\": \"2021-01-15T00:00:00Z\", \"date2\": \"2021-01-01T00:00:00Z\", " +
            "\"timestamp\": 1609459200, \"start\": \"2021-01-01T00:00:00Z\", \"end\": \"2021-01-31T00:00:00Z\"}"
        );
    }
    
    // String Functions
    @Benchmark
    public JsonNode benchmarkToUpper() {
        return jmespath.search("to_upper(name)", stringData);
    }
    
    @Benchmark
    public JsonNode benchmarkToLower() {
        return jmespath.search("to_lower(text)", stringData);
    }
    
    @Benchmark
    public JsonNode benchmarkTrim() {
        return jmespath.search("trim(text)", stringData);
    }
    
    @Benchmark
    public JsonNode benchmarkReplace() {
        return jmespath.search("replace(text, 'World', 'Universe')", stringData);
    }
    
    @Benchmark
    public JsonNode benchmarkSubstring() {
        return jmespath.search("substring(text, `0`, `5`)", stringData);
    }
    
    @Benchmark
    public JsonNode benchmarkIsEmpty() {
        return jmespath.search("is_empty(text)", stringData);
    }
    
    @Benchmark
    public JsonNode benchmarkIsBlank() {
        return jmespath.search("is_blank(text)", stringData);
    }
    
    @Benchmark
    public JsonNode benchmarkSplit() {
        return jmespath.search("split(text, ' ')", stringData);
    }
    
    @Benchmark
    public JsonNode benchmarkTrimLeft() {
        return jmespath.search("trim_left(text)", stringData);
    }
    
    @Benchmark
    public JsonNode benchmarkTrimRight() {
        return jmespath.search("trim_right(text)", stringData);
    }
    
    @Benchmark
    public JsonNode benchmarkPadLeft() {
        return jmespath.search("pad_left(name, `20`, ' ')", stringData);
    }
    
    @Benchmark
    public JsonNode benchmarkPadRight() {
        return jmespath.search("pad_right(name, `20`, ' ')", stringData);
    }
    
    // Math Functions
    @Benchmark
    public JsonNode benchmarkToFixed() {
        return jmespath.search("to_fixed(value, `2`)", mathData);
    }
    
    @Benchmark
    public JsonNode benchmarkMultiply() {
        return jmespath.search("multiply(base, exp)", mathData);
    }
    
    @Benchmark
    public JsonNode benchmarkDivide() {
        return jmespath.search("divide(exp, base)", mathData);
    }
    
    @Benchmark
    public JsonNode benchmarkModulo() {
        return jmespath.search("modulo(exp, base)", mathData);
    }
    
    @Benchmark
    public JsonNode benchmarkSqrt() {
        return jmespath.search("sqrt(exp)", mathData);
    }
    
    @Benchmark
    public JsonNode benchmarkPow() {
        return jmespath.search("pow(base, exp)", mathData);
    }
    
    // Group Functions
    @Benchmark
    public JsonNode benchmarkGroupBy() {
        return jmespath.search("group_by(users, 'role')", groupData);
    }
    
    @Benchmark
    public JsonNode benchmarkCountBy() {
        return jmespath.search("count_by(users, 'role')", groupData);
    }
    
    @Benchmark
    public JsonNode benchmarkUniqueBy() {
        return jmespath.search("unique_by(users, 'role')", groupData);
    }
    
    @Benchmark
    public JsonNode benchmarkSortBy() {
        return jmespath.search("sort_by(users, 'score')", groupData);
    }
    
    // Filter Functions
    @Benchmark
    public JsonNode benchmarkFilterNotNull() {
        return jmespath.search("filter_not_null(values)", filterData);
    }
    
    @Benchmark
    public JsonNode benchmarkFilterEmpty() {
        return jmespath.search("filter_empty(values)", filterData);
    }
    
    @Benchmark
    public JsonNode benchmarkTake() {
        return jmespath.search("take(values, `3`)", filterData);
    }
    
    @Benchmark
    public JsonNode benchmarkSkip() {
        return jmespath.search("skip(values, `2`)", filterData);
    }
    
    // Complex Operations
    @Benchmark
    public JsonNode benchmarkChainedStringOps() {
        return jmespath.search("to_upper(trim(text))", stringData);
    }
    
    @Benchmark
    public JsonNode benchmarkChainedMathOps() {
        return jmespath.search("to_fixed(divide(exp, base), `2`)", mathData);
    }
    
    @Benchmark
    public JsonNode benchmarkChainedFilterOps() {
        return jmespath.search("take(filter_not_null(values), `3`)", filterData);
    }
    
    @Benchmark
    public JsonNode benchmarkComplexMultiFunction() {
        return jmespath.search("users[*].{name: to_upper(name), role: role}", groupData);
    }
    
    // Regex Functions
    @Benchmark
    public JsonNode benchmarkRegexMatch() {
        return jmespath.search("regex_match(email, '[a-z]+@[a-z]+\\\\.[a-z]+')", regexData);
    }
    
    @Benchmark
    public JsonNode benchmarkRegexReplace() {
        return jmespath.search("regex_replace(text, '\\\\$\\\\d+', 'X')", regexData);
    }
    
    @Benchmark
    public JsonNode benchmarkRegexExtract() {
        return jmespath.search("regex_extract(text, '\\\\$\\\\d+')", regexData);
    }
    
    // Date Functions
    @Benchmark
    public JsonNode benchmarkDateFormat() {
        return jmespath.search("date_format(timestamp, 'yyyy-MM-dd')", dateData);
    }
    
    @Benchmark
    public JsonNode benchmarkIsAfter() {
        return jmespath.search("is_after(date1, date2)", dateData);
    }
    
    @Benchmark
    public JsonNode benchmarkIsBefore() {
        return jmespath.search("is_before(date2, date1)", dateData);
    }
    
    @Benchmark
    public JsonNode benchmarkIsBetween() {
        return jmespath.search("is_between(date1, start, end)", dateData);
    }
    
    /**
     * Main method to run benchmarks.
     */
    public static void main(String[] args) throws RunnerException {
        Options opt = new OptionsBuilder()
            .include(AllFunctionsBenchmark.class.getSimpleName())
            .forks(1)
            .build();
        
        new Runner(opt).run();
    }
}
