# JMESPath Extensions for Java

[![Java 8+](https://img.shields.io/badge/Java-8%2B-blue.svg)](https://www.oracle.com/java/)
[![Maven Central](https://img.shields.io/maven-central/v/com.shristilabs.jmespath/jmespath-extensions.svg)](https://search.maven.org/artifact/com.shristilabs.jmespath/jmespath-extensions)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

This library extends the [JMESPath](https://jmespath.org/) implementation for Java with custom functions.

### Note
These are custom functions that are not part of the [JMESPath](https://jmespath.org/) specification and are provided for convenience.

## Requirements

- **Java 8 or higher** - The library is compiled with Java 8 target for maximum compatibility
- Works on Java 8, 11, 17, 21, 25 and all versions in between


## Installation

Add the following dependency to your `pom.xml`:

```xml
<dependency>
    <groupId>com.shristilabs.jmespath</groupId>
    <artifactId>jmespath-extensions</artifactId>
    <version>1.0.0</version>
</dependency>
```

## Usage

```java
import com.shristilabs.jmespath.JmesPathExtensions;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Example {
    public static void main(String[] args) throws Exception {
        JmesPathExtensions jmespath = new JmesPathExtensions();
        String json = "{\"name\": \"john doe\"}";

        // Using string input/output
        String result = jmespath.search("to_upper(name)", json);
        System.out.println(result); // "JOHN DOE"

        // Using JsonNode
        ObjectMapper mapper = new ObjectMapper();
        JsonNode input = mapper.readTree(json);
        JsonNode nodeResult = jmespath.search("to_upper(name)", input);
        System.out.println(nodeResult.asText()); // JOHN DOE
    }
}
```

## Available Functions

This library provides **35 custom functions** across 6 categories:

### String Functions (12)
- `to_upper(string)` - Convert to uppercase
- `to_lower(string)` - Convert to lowercase
- `trim(string)` - Remove whitespace from both ends
- `trim_left(string)` - Remove whitespace from left
- `trim_right(string)` - Remove whitespace from right
- `replace(string, search, replacement)` - Replace substrings
- `substring(string, start, length)` - Extract substring
- `is_empty(string)` - Check if empty
- `is_blank(string)` - Check if blank
- `split(string, delimiter)` - Split string into array
- `pad_left(string, length, padChar)` - Pad string on left
- `pad_right(string, length, padChar)` - Pad string on right

### Math Functions (6)
- `pow(base, exponent)` - Raise to power
- `to_fixed(number, decimals)` - Format decimal places
- `multiply(a, b)` - Multiply numbers
- `divide(a, b)` - Divide numbers
- `modulo(a, b)` - Modulo operation
- `sqrt(number)` - Square root

### Group Functions (4)
- `group_by(array, key)` - Group by property
- `count_by(array, key)` - Count by property
- `unique_by(array, key)` - Get unique by property
- `sort_by(array, key)` - Sort by property

### Filter Functions (4)
- `filter_not_null(array)` - Remove nulls
- `filter_empty(array)` - Remove empty values
- `take(array, count)` - Take first N elements
- `skip(array, count)` - Skip first N elements

### Regex Functions (3)
- `regex_match(string, pattern)` - Test regex match
- `regex_replace(string, pattern, replacement)` - Replace with regex
- `regex_extract(string, pattern)` - Extract regex matches

### Date Functions (6)
- `date_format(date, format)` - Format date/timestamp
- `is_after(date1, date2)` - Check if after
- `is_before(date1, date2)` - Check if before
- `is_between(date, start, end)` - Check if in range
- `date_add(date, amount, unit)` - Add duration to date
- `date_subtract(date, amount, unit)` - Subtract duration from date

For detailed documentation, examples, and performance metrics, see [FUNCTIONS_SUMMARY.md](FUNCTIONS_SUMMARY.md).

## Error Handling

Functions throw `IllegalArgumentException` with descriptive messages for invalid inputs:

**Regex Functions:**
- Invalid regex patterns throw exceptions with pattern syntax details
- Pattern caching improves performance for repeated patterns (up to 100 cached)

**Date Functions:**
- Invalid date strings throw exceptions with expected format (ISO-8601)
- Invalid format patterns throw exceptions with pattern details
- Invalid date types throw exceptions indicating expected types

**Example:**
```java
try {
    jmespath.search("regex_match(text, '[')", input);
} catch (IllegalArgumentException e) {
    // "Invalid regex pattern: '['. Unclosed character class..."
}
```

## Performance

The library includes comprehensive performance benchmarks. See [BENCHMARK_RESULTS.md](BENCHMARK_RESULTS.md) for detailed metrics.

**Key Performance Highlights:**
- ✅ **800K+ ops/sec** for basic operations
- ✅ **400K+ ops/sec** with 4 concurrent threads
- ✅ **12-22x faster** with expression caching
- ✅ **~3.6KB** memory per operation
- ✅ **Production-ready** for high-throughput applications

## Testing

Run all tests including performance benchmarks:
```bash
mvn clean test
```

Run JMH benchmarks for detailed performance analysis:
```bash
mvn clean test-compile exec:java \
  -Dexec.classpathScope=test \
  -Dexec.mainClass=benchmark.com.shristilabs.jmespath.JmesPathBenchmark
```

## Compatibility

- **Java Version**: Java 8+ (compiled with Java 8 target)
- **Bytecode Level**: Java 8 (class file version 52.0)
- **Tested On**: Java 8, 11, 17, 21, 25
- **Thread Safety**: All functions are thread-safe

## Contributing

Please read [CONTRIBUTING.md](CONTRIBUTING.md) for details on our code of conduct, and the process for submitting pull requests.

### Building from Source

```bash
# Clone the repository
git clone https://github.com/YOUR_USERNAME/jmespath-extensions.git
cd jmespath-extensions

# Build with Maven
mvn clean install

# Run tests
mvn test
```





## License

MIT License - See [LICENSE](LICENSE) for more information.
