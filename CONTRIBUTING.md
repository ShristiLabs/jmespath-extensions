# Contributing to JMESPath Extensions

Thank you for your interest in contributing to JMESPath Extensions! This document provides guidelines and instructions for contributing to the project.

## Table of Contents

- [Code of Conduct](#code-of-conduct)
- [Getting Started](#getting-started)
- [How to Contribute](#how-to-contribute)
- [Reporting Issues](#reporting-issues)
- [Submitting Pull Requests](#submitting-pull-requests)
- [Development Guidelines](#development-guidelines)
- [Testing](#testing)
- [Documentation](#documentation)

## Code of Conduct

By participating in this project, you agree to maintain a respectful and inclusive environment for all contributors.

### Our Standards

- **Be respectful**: Treat everyone with respect and consideration
- **Be collaborative**: Work together and help each other
- **Be professional**: Keep discussions focused and constructive
- **Be inclusive**: Welcome contributors of all backgrounds and experience levels

## Getting Started

### Prerequisites

- Java 8 or higher
- Maven 3.6 or higher
- Git

### Setting Up Your Development Environment

1. **Fork the repository** on GitHub
2. **Clone your fork** locally:
   ```bash
   git clone https://github.com/YOUR_USERNAME/jmespath-extensions.git
   cd jmespath-extensions
   ```
3. **Add the upstream repository**:
   ```bash
   git remote add upstream https://github.com/ORIGINAL_OWNER/jmespath-extensions.git
   ```
4. **Build the project**:
   ```bash
   mvn clean install
   ```
5. **Run the tests**:
   ```bash
   mvn test
   ```

## How to Contribute

### Types of Contributions

We welcome various types of contributions:

- **Bug fixes**: Fix issues in existing code
- **New features**: Add new custom JMESPath functions
- **Documentation**: Improve or add documentation
- **Tests**: Add or improve test coverage
- **Performance**: Optimize existing functions
- **Examples**: Provide usage examples

## Reporting Issues

Before creating an issue, please:

1. **Search existing issues** to avoid duplicates
2. **Check the documentation** to ensure it's not a usage question
3. **Verify the issue** with the latest version

### Creating an Issue

Use the appropriate issue template:

- **Bug Report**: For reporting bugs or unexpected behavior
- **Feature Request**: For suggesting new features or improvements
- **Documentation**: For documentation improvements

### Bug Report Guidelines

Include:
- Clear, descriptive title
- Steps to reproduce the issue
- Expected behavior
- Actual behavior
- Environment details (Java version, OS, etc.)
- Code samples or test cases
- Error messages or stack traces

### Feature Request Guidelines

Include:
- Clear description of the feature
- Use case and motivation
- Proposed API or usage example
- Alternative solutions considered

## Submitting Pull Requests

### Before You Start

1. **Create an issue** first to discuss major changes
2. **Check existing PRs** to avoid duplicate work
3. **Ensure your fork is up to date**:
   ```bash
   git fetch upstream
   git checkout main
   git merge upstream/main
   ```

### Creating a Pull Request

1. **Create a feature branch**:
   ```bash
   git checkout -b feature/your-feature-name
   ```
   or
   ```bash
   git checkout -b fix/issue-number-description
   ```

2. **Make your changes** following the [Development Guidelines](#development-guidelines)

3. **Commit your changes** with clear, descriptive messages:
   ```bash
   git commit -m "Add feature: description of what you added"
   ```
   
   Commit message format:
   - Use present tense ("Add feature" not "Added feature")
   - Use imperative mood ("Move cursor to..." not "Moves cursor to...")
   - Limit first line to 72 characters
   - Reference issues and PRs liberally

4. **Push to your fork**:
   ```bash
   git push origin feature/your-feature-name
   ```

5. **Open a Pull Request** on GitHub using the PR template

### Pull Request Guidelines

Your PR should:

- **Have a clear title** describing the change
- **Reference related issues** (e.g., "Fixes #123")
- **Include tests** for new functionality
- **Update documentation** if needed
- **Pass all CI checks**
- **Follow code style** guidelines
- **Be focused**: One feature/fix per PR

### PR Review Process

1. Automated checks will run (tests, code quality)
2. Maintainers will review your code
3. Address any feedback or requested changes
4. Once approved, a maintainer will merge your PR

## Development Guidelines

### Code Style

- Follow Java naming conventions
- Use meaningful variable and method names
- Keep methods focused and concise
- Add JavaDoc comments for public APIs
- Maintain consistent formatting (use IDE auto-format)

### Function Implementation

When adding a new custom function:

1. **Create the function class** in the appropriate package:
   - `com.shristilabs.jmespath.function.string` for string functions
   - `com.shristilabs.jmespath.function.math` for math functions
   - `com.shristilabs.jmespath.function.date` for date functions
   - etc.

2. **Extend `JmesPathFunction`**:
   ```java
   public class YourFunction extends JmesPathFunction {
       public YourFunction() {
           super("function_name", /* argument constraints */);
       }
       
       @Override
       protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
           // Implementation
       }
   }
   ```

3. **Register the function** in `JmesPathFunctionRegistry.java`

4. **Add comprehensive tests** in the appropriate test class

5. **Add benchmarks** in `AllFunctionsBenchmark.java`

6. **Update documentation**:
   - Add to `FUNCTIONS_SUMMARY.md`
   - Update `README.md`
   - Include usage examples

### Error Handling

- Throw `IllegalArgumentException` for invalid inputs
- Provide descriptive error messages
- Include expected format/values in error messages
- Example:
  ```java
  throw new IllegalArgumentException(
      "Invalid date string: '" + dateStr + "'. Expected format: ISO-8601 (e.g., '2023-01-15T10:30:00Z')"
  );
  ```

### Performance Considerations

- Optimize for common use cases
- Use caching where appropriate (e.g., regex patterns)
- Avoid unnecessary object creation
- Consider thread safety for shared resources

## Testing

### Test Requirements

All contributions must include tests:

- **Unit tests**: Test individual functions
- **Integration tests**: Test function combinations
- **Edge cases**: Test boundary conditions and error cases
- **Performance tests**: Add benchmarks for new functions

### Running Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=YourTestClass

# Run with coverage
mvn clean test jacoco:report
```

### Writing Tests

Example test structure:

```java
@Test
public void testYourFunction() throws Exception {
    String json = "{\"input\": \"value\"}";
    JsonNode input = objectMapper.readTree(json);
    
    JsonNode result = jmespath.search("your_function(input)", input);
    
    assertEquals("expected", result.asText());
}

@Test
public void testYourFunctionInvalidInput() throws Exception {
    String json = "{\"input\": \"invalid\"}";
    JsonNode input = objectMapper.readTree(json);
    
    assertThrows(IllegalArgumentException.class, () -> {
        jmespath.search("your_function(input)", input);
    });
}
```

### Test Coverage

- Aim for 80%+ code coverage
- Test all public APIs
- Test error conditions
- Test edge cases

## Documentation

### Documentation Requirements

When adding features, update:

1. **README.md**: Add function to the appropriate category
2. **FUNCTIONS_SUMMARY.md**: Add detailed documentation with:
   - Function signature
   - Description
   - Parameters
   - Return type
   - Usage examples
   - Error handling
   - Performance metrics
3. **JavaDoc**: Add comprehensive JavaDoc comments
4. **Code comments**: Explain complex logic

### Documentation Style

- Use clear, concise language
- Provide practical examples
- Include code snippets
- Document edge cases and limitations
- Keep formatting consistent

## Questions?

If you have questions:

- Check the [README.md](README.md) and [FUNCTIONS_SUMMARY.md](FUNCTIONS_SUMMARY.md)
- Search [existing issues](https://github.com/OWNER/jmespath-extensions/issues)
- Open a new issue with the "question" label

## License

By contributing, you agree that your contributions will be licensed under the MIT License.

---

Thank you for contributing to JMESPath Extensions! 🎉
