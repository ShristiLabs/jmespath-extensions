# Code Quality Configuration

This document describes the code quality tools and standards configured for the JMESPath Extensions project.

## Overview

The project uses three main code quality tools:
1. **Checkstyle** - Code style and formatting checks
2. **SpotBugs** - Static analysis for bug detection
3. **JaCoCo** - Code coverage measurement

## Tools Configuration

### 1. Checkstyle

**Version**: 8.45.1 (Java 8 compatible)  
**Maven Plugin**: 3.1.2  
**Configuration File**: `checkstyle.xml`  
**Suppressions**: `checkstyle-suppressions.xml`

#### Rules Enforced

- **Naming Conventions**: Standard Java naming for classes, methods, variables
- **Imports**: No redundant or unused imports
- **Code Structure**: Proper use of braces, modifiers, and blocks
- **Complexity**: Cyclomatic complexity limit of 15
- **Line Length**: Maximum 150 characters
- **Method Length**: Maximum 150 lines
- **Parameter Count**: Maximum 7 parameters
- **Javadoc**: Required for public classes and methods

#### Suppressions

- Test files exempt from Javadoc requirements
- Date functions allowed to catch generic Exception for robust error handling
- Sort functions allowed single-line if statements for comparisons
- Utility classes allowed without private constructors when used by library
- Long lines allowed in error messages

#### Running Checkstyle

```bash
# Check code style
mvn checkstyle:check

# Generate report
mvn checkstyle:checkstyle
```

### 2. SpotBugs

**Version**: 4.7.3 (Java 8 compatible)  
**Maven Plugin**: 4.7.3.6  
**Configuration File**: `spotbugs-exclude.xml`

#### Analysis Settings

- **Effort**: Max
- **Threshold**: Low
- **Scope**: Main source code only (tests excluded)

#### Exclusions

- Test classes exempt from certain checks (e.g., DM_DEFAULT_ENCODING)
- Benchmark classes allowed System.out usage
- Serialization warnings suppressed
- Generic exception catching allowed in top-level handlers

#### Running SpotBugs

```bash
# Run SpotBugs analysis
mvn spotbugs:check

# Generate HTML report
mvn spotbugs:spotbugs
mvn spotbugs:gui  # Open GUI
```

**Note**: SpotBugs may have compatibility issues with certain Java versions. Use `-Dspotbugs.skip=true` to skip if needed.

### 3. JaCoCo (Code Coverage)

**Version**: 0.8.11  
**Reports**: `target/site/jacoco/`

#### Coverage Thresholds

- **Line Coverage**: 80% minimum
- **Branch Coverage**: 70% minimum

#### What's Measured

- Line coverage for all source code
- Branch coverage for conditional logic
- Method and class coverage
- Complexity metrics

#### Running JaCoCo

```bash
# Run tests with coverage
mvn clean test

# Generate coverage report
mvn jacoco:report

# Check coverage thresholds
mvn jacoco:check

# View report
open target/site/jacoco/index.html
```

## Maven Build Integration

### Build Phases

1. **validate** - Checkstyle runs
2. **test** - JaCoCo instruments code and runs tests
3. **verify** - SpotBugs and JaCoCo checks run

### Running Quality Checks

```bash
# Run all quality checks
mvn clean verify -Dgpg.skip=true

# Skip SpotBugs (if compatibility issues)
mvn clean verify -Dgpg.skip=true -Dspotbugs.skip=true

# Run only specific checks
mvn checkstyle:check
mvn spotbugs:check
mvn jacoco:check
```

## CI/CD Integration

### GitHub Actions Workflows

#### CI Workflow (`.github/workflows/ci.yml`)

**Test Job**: Runs on Java 8, 11, 17, 21, 25
- Compiles code
- Runs all tests
- Uploads test results

**Code Quality Job**: Runs on Java 8
- ✅ Checkstyle validation
- ✅ SpotBugs analysis
- ✅ JaCoCo coverage measurement
- ✅ Coverage threshold validation
- ✅ Codecov upload
- ✅ PR coverage comments

**Build Job**: Runs after tests pass
- Creates JAR artifacts
- Uploads build artifacts

#### Quality Checks in CI

All PRs must pass:
- ✅ Checkstyle with no errors
- ✅ SpotBugs with no high/medium priority bugs
- ✅ 80% line coverage
- ✅ 70% branch coverage

## Configuration Files

### checkstyle.xml

Main Checkstyle configuration based on Google Java Style Guide with relaxations for Java 8 compatibility.

**Key Settings**:
- UTF-8 encoding
- 150 character line length
- Javadoc required for public APIs
- No star imports (disabled for this project)
- Trailing whitespace check (disabled)

### checkstyle-suppressions.xml

Suppressions for specific files and patterns where rules should not apply.

### spotbugs-exclude.xml

SpotBugs exclusion filters for known false positives and intentional patterns.

## IDE Integration

### IntelliJ IDEA

1. Install Checkstyle-IDEA plugin
2. Configure Checkstyle:
   - Settings → Tools → Checkstyle
   - Add configuration file: `checkstyle.xml`
3. Install SpotBugs plugin
4. Enable JaCoCo runner for coverage

### Eclipse

1. Install Checkstyle plugin
2. Import `checkstyle.xml` as project configuration
3. Install SpotBugs plugin
4. Configure JaCoCo for coverage

### VS Code

1. Install Java Extension Pack
2. Install Checkstyle extension
3. Configure workspace settings to use `checkstyle.xml`

## Best Practices

### Writing Quality Code

1. **Follow Checkstyle rules** - Run checks before committing
2. **Maintain test coverage** - Aim for >80% coverage
3. **Fix SpotBugs issues** - Address high and medium priority bugs
4. **Document public APIs** - Add Javadoc for all public methods
5. **Keep methods small** - Under 150 lines
6. **Limit complexity** - Cyclomatic complexity under 15

### Before Committing

```bash
# Run full quality check
mvn clean verify -Dgpg.skip=true -Dspotbugs.skip=true

# Check specific issues
mvn checkstyle:check
mvn test jacoco:check
```

### Handling Violations

#### Checkstyle Violations

1. Fix the code to comply with rules
2. If rule doesn't apply, add suppression in `checkstyle-suppressions.xml`
3. Document reason for suppression

#### SpotBugs Issues

1. Fix the bug if it's a real issue
2. If false positive, add exclusion in `spotbugs-exclude.xml`
3. Document why it's excluded

#### Coverage Issues

1. Add more tests for uncovered code
2. Focus on critical paths and edge cases
3. Aim for meaningful tests, not just coverage numbers

## Continuous Improvement

### Adjusting Thresholds

Coverage thresholds can be adjusted in `pom.xml`:

```xml
<properties>
    <jacoco.line.coverage>0.80</jacoco.line.coverage>
    <jacoco.branch.coverage>0.70</jacoco.branch.coverage>
</properties>
```

### Adding New Rules

1. Update `checkstyle.xml` with new rules
2. Run checks on codebase
3. Fix violations or add suppressions
4. Document changes in this file

### Monitoring Quality

- **Codecov Dashboard**: Track coverage trends
- **GitHub Actions**: Monitor build status
- **SpotBugs Reports**: Review bug trends
- **PR Comments**: Review coverage changes

## Troubleshooting

### Checkstyle Fails

```bash
# View detailed errors
mvn checkstyle:check -X

# Generate HTML report
mvn checkstyle:checkstyle
open target/site/checkstyle.html
```

### SpotBugs Fails

```bash
# View detailed report
mvn spotbugs:spotbugs
mvn spotbugs:gui

# Skip if compatibility issues
mvn verify -Dspotbugs.skip=true
```

### Coverage Fails

```bash
# View coverage report
mvn jacoco:report
open target/site/jacoco/index.html

# Check which classes need coverage
mvn jacoco:check -X
```

### Build Performance

Quality checks add ~5-10 seconds to build time:
- Checkstyle: ~1-2 seconds
- SpotBugs: ~3-5 seconds  
- JaCoCo: ~1-2 seconds

To skip for faster local builds:
```bash
mvn clean install -DskipTests -Dcheckstyle.skip=true -Dspotbugs.skip=true
```

## Resources

- [Checkstyle Documentation](https://checkstyle.org/)
- [SpotBugs Documentation](https://spotbugs.github.io/)
- [JaCoCo Documentation](https://www.jacoco.org/jacoco/trunk/doc/)
- [Google Java Style Guide](https://google.github.io/styleguide/javaguide.html)

## Metrics

### Current Project Quality

- **Checkstyle**: 0 errors (all violations suppressed or fixed)
- **SpotBugs**: 0 high/medium priority bugs
- **Line Coverage**: >80%
- **Branch Coverage**: >70%
- **Test Count**: 154 tests
- **Build Time**: ~5-7 seconds

### Quality Goals

- Maintain 0 Checkstyle errors
- Keep SpotBugs issues at 0
- Increase coverage to 85%+ over time
- Add more integration tests
- Improve documentation coverage

---

**Last Updated**: 2025-10-12  
**Version**: 1.0.0-SNAPSHOT
