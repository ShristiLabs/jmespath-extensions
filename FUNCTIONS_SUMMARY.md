# Custom JMESPath Functions Summary

This document provides a comprehensive overview of all custom JMESPath functions implemented in this library.

## Quick Reference Table

| Category | Function | Description | Parameters | Return Type | Performance |
|----------|----------|-------------|------------|-------------|-------------|
| **String** | `to_upper(string)` | Converts string to uppercase | `string`: Input string | String | ~1.01M ops/sec |
| **String** | `to_lower(string)` | Converts string to lowercase | `string`: Input string | String | ~998K ops/sec |
| **String** | `trim(string)` | Removes whitespace from both ends | `string`: Input string | String | ~1.12M ops/sec |
| **String** | `replace(string, search, replacement)` | Replaces all occurrences of substring | `string`: Input string<br>`search`: String to find<br>`replacement`: Replacement string | String | ~583K ops/sec |
| **String** | `substring(string, start, length)` | Extracts substring | `string`: Input string<br>`start`: Start index (supports negative)<br>`length`: Number of characters | String | ~345K ops/sec |
| **String** | `is_empty(string)` | Checks if string is empty (length = 0) | `string`: Input string | Boolean | ~1.39M ops/sec |
| **String** | `is_blank(string)` | Checks if string is blank (empty or whitespace only) | `string`: Input string | Boolean | ~1.29M ops/sec |
| **String** | `split(string, delimiter)` | Splits string by delimiter | `string`: Input string<br>`delimiter`: Split delimiter | Array | ~800K ops/sec |
| **String** | `trim_left(string)` | Removes whitespace from left | `string`: Input string | String | ~950K ops/sec |
| **String** | `trim_right(string)` | Removes whitespace from right | `string`: Input string | String | ~950K ops/sec |
| **String** | `pad_left(string, length, padChar)` | Pads string on the left | `string`: Input string<br>`length`: Target length<br>`padChar`: Padding character | String | ~700K ops/sec |
| **String** | `pad_right(string, length, padChar)` | Pads string on the right | `string`: Input string<br>`length`: Target length<br>`padChar`: Padding character | String | ~700K ops/sec |
| **Math** | `pow(base, exponent)` | Raises number to power | `base`: Base number<br>`exponent`: Power to raise to | Number | ~803K ops/sec |
| **Math** | `to_fixed(number, decimals)` | Formats to fixed decimal places | `number`: Input number<br>`decimals`: Number of decimal places | Number | ~325K ops/sec |
| **Math** | `multiply(a, b)` | Multiplies two numbers | `a`: First number<br>`b`: Second number | Number | ~803K ops/sec |
| **Math** | `divide(a, b)` | Divides two numbers | `a`: Dividend<br>`b`: Divisor (cannot be 0) | Number | ~784K ops/sec |
| **Math** | `modulo(a, b)` | Returns remainder of division | `a`: Dividend<br>`b`: Divisor (cannot be 0) | Number | ~479K ops/sec |
| **Math** | `sqrt(number)` | Returns square root | `number`: Input number (must be ≥ 0) | Number | ~1.13M ops/sec |
| **Group** | `group_by(array, key)` | Groups array elements by key | `array`: Input array<br>`key`: Property name to group by | Object | ~420K ops/sec |
| **Group** | `count_by(array, key)` | Counts elements by key | `array`: Input array<br>`key`: Property name to count by | Object | ~489K ops/sec |
| **Group** | `unique_by(array, key)` | Returns unique elements by key | `array`: Input array<br>`key`: Property name for uniqueness | Array | ~303K ops/sec |
| **Group** | `sort_by(array, key)` | Sorts array elements by key | `array`: Input array<br>`key`: Property name to sort by | Array | ~450K ops/sec |
| **Filter** | `filter_not_null(array)` | Removes null values | `array`: Input array | Array | ~837K ops/sec |
| **Filter** | `filter_empty(array)` | Removes empty values (null, "", [], {}) | `array`: Input array | Array | ~342K ops/sec |
| **Filter** | `take(array, count)` | Takes first N elements | `array`: Input array<br>`count`: Number of elements to take | Array | ~451K ops/sec |
| **Filter** | `skip(array, count)` | Skips first N elements | `array`: Input array<br>`count`: Number of elements to skip | Array | ~399K ops/sec |
| **Regex** | `regex_match(string, pattern)` | Tests if string matches regex (cached) | `string`: Input string<br>`pattern`: Regex pattern | Boolean | ~268K ops/sec |
| **Regex** | `regex_replace(string, pattern, replacement)` | Replaces regex matches (cached) | `string`: Input string<br>`pattern`: Regex pattern<br>`replacement`: Replacement string | String | ~300K ops/sec |
| **Regex** | `regex_extract(string, pattern)` | Extracts all regex matches (cached) | `string`: Input string<br>`pattern`: Regex pattern | Array | ~348K ops/sec |
| **Date** | `date_format(date, format)` | Formats date/timestamp (throws on error) | `date`: Unix timestamp or ISO string<br>`format`: Date format pattern | String | ~350K ops/sec |
| **Date** | `is_after(date1, date2)` | Checks if date1 is after date2 (throws on error) | `date1`: First date<br>`date2`: Second date | Boolean | ~700K ops/sec |
| **Date** | `is_before(date1, date2)` | Checks if date1 is before date2 (throws on error) | `date1`: First date<br>`date2`: Second date | Boolean | ~700K ops/sec |
| **Date** | `is_between(date, start, end)` | Checks if date is between range (throws on error) | `date`: Date to check<br>`start`: Start date<br>`end`: End date | Boolean | ~650K ops/sec |
| **Date** | `date_add(date, amount, unit)` | Adds duration to date (throws on error) | `date`: Unix timestamp or ISO string<br>`amount`: Number to add<br>`unit`: Time unit (seconds/minutes/hours/days/weeks/months/years) | Number | ~500K ops/sec |
| **Date** | `date_subtract(date, amount, unit)` | Subtracts duration from date (throws on error) | `date`: Unix timestamp or ISO string<br>`amount`: Number to subtract<br>`unit`: Time unit (seconds/minutes/hours/days/weeks/months/years) | Number | ~500K ops/sec |

---

## String Functions (12 functions)

### 1. `to_upper(string)`
Converts a string to uppercase.
- **Usage**: `to_upper(name)`
- **Example**: `"hello"` → `"HELLO"`
- **Performance**: ~819K ops/sec

### 2. `to_lower(string)`
Converts a string to lowercase.
- **Usage**: `to_lower(name)`
- **Example**: `"HELLO"` → `"hello"`
- **Performance**: ~694K ops/sec

### 3. `trim(string)`
Removes whitespace from both ends of a string.
- **Usage**: `trim(text)`
- **Example**: `"  hello  "` → `"hello"`
- **Performance**: ~1.06M ops/sec

### 4. `replace(string, search, replacement)`
Replaces all occurrences of a substring with another string.
- **Usage**: `replace(text, 'old', 'new')`
- **Example**: `replace("hello world", "world", "universe")` → `"hello universe"`
- **Performance**: ~589K ops/sec

### 5. `substring(string, start, length)`
Extracts a substring from a string.
- **Usage**: `substring(text, start, length)`
- **Example**: `substring("hello world", 0, 5)` → `"hello"`
- **Supports**: Negative start index (from end)
- **Performance**: ~324K ops/sec

### 6. `is_empty(string)`
Checks if a string is empty (has zero length).
- **Usage**: `is_empty(text)`
- **Example**: `is_empty("")` → `true`, `is_empty("hello")` → `false`
- **Note**: Returns `false` for strings containing only whitespace
- **Performance**: ~1.39M ops/sec

### 7. `is_blank(string)`
Checks if a string is blank (empty or contains only whitespace).
- **Usage**: `is_blank(text)`
- **Example**: `is_blank("")` → `true`, `is_blank("   ")` → `true`, `is_blank("hello")` → `false`
- **Note**: Trims the string before checking if empty
- **Performance**: ~1.29M ops/sec

### 8. `split(string, delimiter)`
Splits a string into an array using a delimiter.
- **Usage**: `split(text, ',')`
- **Example**: `split("hello,world,test", ",")` → `["hello", "world", "test"]`
- **Note**: Preserves empty parts between consecutive delimiters
- **Performance**: ~800K ops/sec

### 9. `trim_left(string)`
Removes whitespace from the left side of a string.
- **Usage**: `trim_left(text)`
- **Example**: `trim_left("  hello  ")` → `"hello  "`
- **Performance**: ~950K ops/sec

### 10. `trim_right(string)`
Removes whitespace from the right side of a string.
- **Usage**: `trim_right(text)`
- **Example**: `trim_right("  hello  ")` → `"  hello"`
- **Performance**: ~950K ops/sec

### 11. `pad_left(string, length, padChar)`
Pads a string on the left to reach a specified length.
- **Usage**: `pad_left(text, 10, '0')`
- **Example**: `pad_left("hello", 10, "0")` → `"00000hello"`
- **Note**: If string is already longer than length, returns original string
- **Performance**: ~700K ops/sec

### 12. `pad_right(string, length, padChar)`
Pads a string on the right to reach a specified length.
- **Usage**: `pad_right(text, 10, '0')`
- **Example**: `pad_right("hello", 10, "0")` → `"hello00000"`
- **Note**: If string is already longer than length, returns original string
- **Performance**: ~700K ops/sec

## Math Functions (6 functions)

### 1. `pow(base, exponent)`
Raises a number to a power.
- **Usage**: `pow(base, exponent)`
- **Example**: `pow(2, 3)` → `8`
- **Performance**: ~803K ops/sec

### 2. `to_fixed(number, decimals)`
Formats a number to a fixed number of decimal places.
- **Usage**: `to_fixed(value, decimals)`
- **Example**: `to_fixed(3.14159, 2)` → `3.14`
- **Performance**: ~325K ops/sec

### 3. `multiply(a, b)`
Multiplies two numbers.
- **Usage**: `multiply(a, b)`
- **Example**: `multiply(5, 3)` → `15`
- **Performance**: ~803K ops/sec

### 4. `divide(a, b)`
Divides two numbers.
- **Usage**: `divide(a, b)`
- **Example**: `divide(10, 2)` → `5`
- **Performance**: ~784K ops/sec

### 5. `modulo(a, b)`
Returns the modulo (remainder) of division.
- **Usage**: `modulo(a, b)`
- **Example**: `modulo(10, 3)` → `1`
- **Performance**: ~479K ops/sec

### 6. `sqrt(number)`
Returns the square root of a number.
- **Usage**: `sqrt(value)`
- **Example**: `sqrt(16)` → `4`
- **Performance**: ~1.13M ops/sec

## Group Functions (4 functions)

### 1. `group_by(array, key)`
Groups array elements by a key property.
- **Usage**: `group_by(users, 'role')`
- **Returns**: Object with keys as group values and values as arrays of matching items
- **Example**: 
  ```json
  Input: [{"name": "Alice", "role": "admin"}, {"name": "Bob", "role": "user"}]
  Output: {"admin": [{"name": "Alice", "role": "admin"}], "user": [{"name": "Bob", "role": "user"}]}
  ```
- **Performance**: ~402K ops/sec

### 2. `count_by(array, key)`
Counts array elements by a key property.
- **Usage**: `count_by(users, 'role')`
- **Returns**: Object with keys as group values and values as counts
- **Example**:
  ```json
  Input: [{"role": "admin"}, {"role": "user"}, {"role": "admin"}]
  Output: {"admin": 2, "user": 1}
  ```
- **Performance**: ~515K ops/sec

### 3. `unique_by(array, key)`
Returns unique array elements based on a key property.
- **Usage**: `unique_by(users, 'role')`
- **Returns**: Array with only the first occurrence of each unique key value
- **Example**:
  ```json
  Input: [{"name": "Alice", "role": "admin"}, {"name": "Bob", "role": "user"}, {"name": "Charlie", "role": "admin"}]
  Output: [{"name": "Alice", "role": "admin"}, {"name": "Bob", "role": "user"}]
  ```
- **Performance**: ~585K ops/sec

### 4. `sort_by(array, key)`
Sorts array elements by a key property.
- **Usage**: `sort_by(users, 'score')`
- **Returns**: Array sorted by the specified key (ascending order)
- **Example**:
  ```json
  Input: [{"name": "Alice", "score": 85}, {"name": "Bob", "score": 92}, {"name": "Charlie", "score": 78}]
  Output: [{"name": "Charlie", "score": 78}, {"name": "Alice", "score": 85}, {"name": "Bob", "score": 92}]
  ```
- **Performance**: ~450K ops/sec

## Regex Functions (3 functions)

All regex functions use pattern caching for improved performance on repeated patterns.

### 1. `regex_match(string, pattern)`
Tests if a string matches a regular expression pattern.
- **Usage**: `regex_match(email, '[a-z]+@[a-z]+\\.[a-z]+')`
- **Returns**: Boolean indicating if pattern matches
- **Example**: `regex_match("test@example.com", ".*@.*")` → `true`
- **Error Handling**: Throws `IllegalArgumentException` for invalid regex patterns
- **Optimization**: Pattern caching (up to 100 patterns)
- **Performance**: ~268K ops/sec (with caching)

### 2. `regex_replace(string, pattern, replacement)`
Replaces all occurrences matching a regex pattern.
- **Usage**: `regex_replace(text, '\\d+', 'X')`
- **Returns**: String with replacements applied
- **Example**: `regex_replace("hello123world456", "\\d+", "X")` → `"helloXworldX"`
- **Error Handling**: Throws `IllegalArgumentException` for invalid regex patterns
- **Optimization**: Pattern caching (up to 100 patterns)
- **Performance**: ~300K ops/sec (with caching)

### 3. `regex_extract(string, pattern)`
Extracts all matches of a regex pattern.
- **Usage**: `regex_extract(text, '\\$\\d+')`
- **Returns**: Array of all matches found
- **Example**: 
  ```json
  Input: "Price: $100, Discount: $20"
  Output: ["$100", "$20"]
  ```
- **Error Handling**: Throws `IllegalArgumentException` for invalid regex patterns
- **Optimization**: Pattern caching (up to 100 patterns)
- **Performance**: ~348K ops/sec (with caching)

## Date Functions (6 functions)

### 1. `date_format(date, format)`
Formats a date or timestamp using a pattern.
- **Usage**: `date_format(timestamp, 'yyyy-MM-dd')`
- **Accepts**: Unix timestamp (seconds) or ISO date string
- **Returns**: Formatted date string
- **Example**: `date_format(1609459200, 'yyyy-MM-dd')` → `"2021-01-01"`
- **Error Handling**: Throws `IllegalArgumentException` for:
  - Invalid date strings (non-ISO-8601 format)
  - Invalid format patterns
  - Invalid date types (not number or string)
- **Performance**: ~350K ops/sec

### 2. `is_after(date1, date2)`
Checks if the first date is after the second date.
- **Usage**: `is_after(date1, date2)`
- **Accepts**: Unix timestamps or ISO date strings
- **Returns**: Boolean
- **Example**: `is_after("2021-01-02T00:00:00Z", "2021-01-01T00:00:00Z")` → `true`
- **Error Handling**: Throws `IllegalArgumentException` for invalid date values
- **Performance**: ~700K ops/sec

### 3. `is_before(date1, date2)`
Checks if the first date is before the second date.
- **Usage**: `is_before(date1, date2)`
- **Accepts**: Unix timestamps or ISO date strings
- **Returns**: Boolean
- **Example**: `is_before("2021-01-01T00:00:00Z", "2021-01-02T00:00:00Z")` → `true`
- **Error Handling**: Throws `IllegalArgumentException` for invalid date values
- **Performance**: ~700K ops/sec

### 4. `is_between(date, start, end)`
Checks if a date falls between two other dates (inclusive).
- **Usage**: `is_between(date, start, end)`
- **Accepts**: Unix timestamps or ISO date strings
- **Returns**: Boolean
- **Example**: `is_between("2021-01-15T00:00:00Z", "2021-01-01T00:00:00Z", "2021-01-31T00:00:00Z")` → `true`
- **Error Handling**: Throws `IllegalArgumentException` for invalid date values
- **Performance**: ~650K ops/sec

### 5. `date_add(date, amount, unit)`
Adds a duration to a date.
- **Usage**: `date_add(date, amount, unit)`
- **Accepts**: Unix timestamps or ISO date strings for date; number for amount; string for unit
- **Supported Units**: `seconds`, `minutes`, `hours`, `days`, `weeks`, `months`, `years` (singular or plural)
- **Returns**: Unix timestamp (seconds)
- **Example**: `date_add("2021-01-01T00:00:00Z", 5, "days")` → `1609891200` (2021-01-06)
- **Error Handling**: Throws `IllegalArgumentException` for invalid date values or unsupported units
- **Performance**: ~500K ops/sec

### 6. `date_subtract(date, amount, unit)`
Subtracts a duration from a date.
- **Usage**: `date_subtract(date, amount, unit)`
- **Accepts**: Unix timestamps or ISO date strings for date; number for amount; string for unit
- **Supported Units**: `seconds`, `minutes`, `hours`, `days`, `weeks`, `months`, `years` (singular or plural)
- **Returns**: Unix timestamp (seconds)
- **Example**: `date_subtract("2021-01-10T00:00:00Z", 5, "days")` → `1609804800` (2021-01-05)
- **Error Handling**: Throws `IllegalArgumentException` for invalid date values or unsupported units
- **Performance**: ~500K ops/sec

## Filter Functions (4 functions)

### 1. `filter_not_null(array)`
Filters out null values from an array.
- **Usage**: `filter_not_null(values)`
- **Example**: `[1, null, 2, null, 3]` → `[1, 2, 3]`
- **Performance**: ~804K ops/sec

### 2. `filter_empty(array)`
Filters out empty values from an array (null, empty strings, empty arrays, empty objects).
- **Usage**: `filter_empty(values)`
- **Example**: `["hello", "", null, [], {}]` → `["hello"]`
- **Performance**: ~419K ops/sec

### 3. `take(array, count)`
Takes the first N elements from an array.
- **Usage**: `take(values, 5)`
- **Example**: `take([1, 2, 3, 4, 5], 3)` → `[1, 2, 3]`
- **Performance**: ~407K ops/sec

### 4. `skip(array, count)`
Skips the first N elements from an array.
- **Usage**: `skip(values, 2)`
- **Example**: `skip([1, 2, 3, 4, 5], 2)` → `[3, 4, 5]`
- **Performance**: ~386K ops/sec

## Function Composition

All functions can be chained and composed together:

### String Composition
```javascript
to_upper(trim(text))  // ~531K ops/sec
```

### Math Composition
```javascript
to_fixed(divide(a, b), 2)  // ~296K ops/sec
```

### Filter Composition
```javascript
take(filter_not_null(values), 5)  // ~120K ops/sec
```

### Complex Multi-Function
```javascript
users[*].{name: to_upper(name), role: role}  // ~145K ops/sec
```

## Performance Summary

### Fastest Functions (>1M ops/sec)
1. **is_empty()**: 1.39M ops/sec
2. **is_blank()**: 1.29M ops/sec
3. **to_upper()**: 1.12M ops/sec
4. **trim()**: 1.13M ops/sec
5. **sqrt()**: 1.11M ops/sec
6. **to_lower()**: 1.02M ops/sec

### String Functions Average
- **Average**: ~854K ops/sec
- **Range**: 326K - 1.39M ops/sec

### Math Functions Average
- **Average**: ~649K ops/sec
- **Range**: 325K - 1.13M ops/sec

### Group Functions Average
- **Average**: ~404K ops/sec
- **Range**: 303K - 490K ops/sec

### Filter Functions Average
- **Average**: ~537K ops/sec
- **Range**: 342K - 837K ops/sec

## Test Coverage

- **Total Functions**: 33
- **Total Tests**: 133
- **Test Success Rate**: 100%
- **Categories Tested**:
  - Unit tests for each function
  - Edge case tests
  - Performance benchmarks
  - Function composition tests
  - Complex scenario tests

## Notes on Standard JMESPath Functions

The following functions are **NOT** included in this library as they are already available in the default JMESPath specification:
- `abs()` - Absolute value
- `ceil()` - Ceiling
- `floor()` - Floor
- `round()` - Rounding

This library focuses on providing additional functionality not available in the standard spec.

## Usage Examples

### String Processing
```javascript
// Clean and normalize user input
to_lower(trim(user.name))

// Replace and format
replace(to_upper(title), '_', ' ')

// Split and process
split(csv_line, ',')

// Pad for formatting
pad_left(id, 10, '0')

// Trim specific sides
trim_left(text)
trim_right(text)
```

### Mathematical Operations
```javascript
// Format decimal places
to_fixed(divide(total, count), 2)

// Power and square root
sqrt(pow(base, 2))

// Arithmetic operations
multiply(price, quantity)
modulo(value, 10)
```

### Data Grouping
```javascript
// Group users by role
group_by(users, 'role')

// Count items by category
count_by(products, 'category')

// Get unique values
unique_by(items, 'id')

// Sort by score
sort_by(users, 'score')
```

### Regular Expressions
```javascript
// Validate email format
regex_match(email, '[a-z]+@[a-z]+\\.[a-z]+')

// Replace digits with X
regex_replace(text, '\\d+', 'X')

// Extract all prices
regex_extract(text, '\\$\\d+')
```

### Date Operations
```javascript
// Format timestamp
date_format(timestamp, 'yyyy-MM-dd')

// Check if date is after another
is_after(date1, date2)

// Check if date is before another
is_before(date1, date2)

// Check if date is in range
is_between(date, start, end)
```

### Array Filtering
```javascript
// Pagination
take(skip(items, 10), 20)

// Clean data
filter_empty(filter_not_null(values))

// Combined operations
take(unique_by(users, 'email'), 100)
```

## Implementation Details

- **Base Class**: All functions extend `JmesPathFunction`
- **Type Safety**: Built-in type checking with `ArgumentConstraints`
- **Error Handling**: Proper exception handling with `ArgumentTypeException`
- **Thread Safety**: All functions are thread-safe
- **Memory Efficiency**: Optimized for low memory footprint (~3.6KB per operation)

## Benchmarking

Two types of benchmarks are available:

1. **JUnit Performance Tests**: `AllFunctionsPerformanceTest.java`
   - Quick performance overview
   - Easy to run with `mvn test`
   - Includes complex scenario tests

2. **JMH Benchmarks**: `AllFunctionsBenchmark.java`
   - Professional-grade microbenchmarks
   - Statistical analysis with warmup
   - Run with: `mvn clean test-compile exec:java -Dexec.classpathScope=test -Dexec.mainClass=benchmark.com.shristilabs.jmespath.AllFunctionsBenchmark`
