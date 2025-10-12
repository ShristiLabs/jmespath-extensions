# Security Policy

## Supported Versions

We release patches for security vulnerabilities in the following versions:

| Version | Supported          |
| ------- | ------------------ |
| 1.x.x   | :white_check_mark: |
| < 1.0   | :x:                |

## Reporting a Vulnerability

We take the security of JMESPath Extensions seriously. If you believe you have found a security vulnerability, please report it to us as described below.

### Please Do Not

- **Do not** open a public GitHub issue for security vulnerabilities
- **Do not** disclose the vulnerability publicly until it has been addressed

### Please Do

**Report security vulnerabilities via GitHub Security Advisories:**

1. Go to the [Security Advisories](../../security/advisories) page
2. Click "Report a vulnerability"
3. Fill out the form with details about the vulnerability

**Or report via email:**

If you prefer, you can email security reports to: **[contact@shristilabs.com]**

Please replace with your actual security contact email.

### What to Include

When reporting a vulnerability, please include:

1. **Description**: A clear description of the vulnerability
2. **Impact**: What kind of vulnerability is it? Who is impacted?
3. **Reproduction**: Step-by-step instructions to reproduce the issue
4. **Affected Versions**: Which versions of the library are affected?
5. **Patches**: If you have a suggested fix, please include it
6. **Additional Context**: Any additional information that might be helpful

### Example Report

```
**Description**: 
Regex pattern injection vulnerability in regex_match() function

**Impact**: 
An attacker could potentially cause ReDoS (Regular Expression Denial of Service) 
by providing malicious regex patterns.

**Reproduction**:
1. Call regex_match() with pattern: "(a+)+"
2. Provide input with many 'a' characters
3. Observe exponential time complexity

**Affected Versions**: 
All versions prior to 1.0.0

**Suggested Fix**:
Implement pattern complexity validation and timeout mechanism
```

## Security Update Process

1. **Acknowledgment**: We will acknowledge receipt of your vulnerability report within 48 hours
2. **Investigation**: We will investigate and validate the vulnerability
3. **Fix Development**: We will develop a fix and create a security advisory
4. **Disclosure**: We will coordinate disclosure with you
5. **Release**: We will release a patched version
6. **Credit**: We will credit you in the security advisory (unless you prefer to remain anonymous)

## Security Best Practices

When using JMESPath Extensions in your application:

### 1. Input Validation

Always validate user input before passing it to JMESPath expressions:

```java
// Bad - Direct user input
String userExpression = request.getParameter("expression");
jmespath.search(userExpression, data);

// Good - Validate and sanitize
String userExpression = request.getParameter("expression");
if (isValidExpression(userExpression)) {
    jmespath.search(userExpression, data);
}
```

### 2. Regex Pattern Safety

Be cautious with user-provided regex patterns to avoid ReDoS attacks:

```java
// Implement timeout for regex operations
// Use simple patterns when possible
// Validate pattern complexity before execution
```

### 3. Resource Limits

Set appropriate limits for:
- Expression complexity
- Array sizes in operations
- Recursion depth
- Memory usage

### 4. Dependency Management

- Keep the library updated to the latest version
- Monitor security advisories
- Use Dependabot for automated dependency updates
- Regularly run `mvn dependency:tree` to check for vulnerable dependencies

### 5. Secure Configuration

```java
// Use pre-compiled expressions for better performance and security
Expression<JsonNode> compiled = jmespath.compile("safe.expression");

// Avoid dynamic expression building from user input
// Use parameterized queries when possible
```

## Known Security Considerations

### Regex Pattern Caching

The library caches up to 100 regex patterns. While this improves performance:
- Patterns are cached in memory
- Cache size is limited to prevent memory exhaustion
- No sensitive data should be included in regex patterns

### Thread Safety

All functions are thread-safe, but:
- Shared state should be properly synchronized
- Expression compilation is thread-safe
- Pattern cache is thread-safe (uses ConcurrentHashMap)

### Date Parsing

Date functions use ISO-8601 format:
- Invalid date strings throw exceptions
- No arbitrary code execution risk
- Timezone handling is explicit

## Security Scanning

This project uses:

- **Dependabot**: Automated dependency vulnerability scanning
- **GitHub Security Advisories**: Vulnerability tracking
- **Maven Dependency Check**: OWASP dependency vulnerability scanning (in CI)
- **CodeQL**: Static code analysis (planned)

## Vulnerability Disclosure Timeline

- **Day 0**: Vulnerability reported
- **Day 1-2**: Acknowledgment sent
- **Day 3-7**: Investigation and validation
- **Day 8-14**: Fix development and testing
- **Day 15-21**: Security advisory created
- **Day 22-30**: Coordinated disclosure and release

We aim to address critical vulnerabilities within 30 days of responsible disclosure.

## Security Hall of Fame

We appreciate security researchers who responsibly disclose vulnerabilities:

<!-- 
Contributors who have reported security issues will be listed here
(with their permission)
-->

*No security issues have been reported yet.*

## Contact

For security-related questions or concerns:

- **Security Issues**: Use GitHub Security Advisories or email [contact@shristilabs.com]
- **General Questions**: Open a regular GitHub issue
- **Private Inquiries**: Email [contact@shristilabs.com]

## Additional Resources

- [OWASP Top 10](https://owasp.org/www-project-top-ten/)
- [CWE - Common Weakness Enumeration](https://cwe.mitre.org/)
- [CVE - Common Vulnerabilities and Exposures](https://cve.mitre.org/)
- [GitHub Security Best Practices](https://docs.github.com/en/code-security)

## Updates to This Policy

This security policy may be updated from time to time. Please check back regularly for updates.

**Last Updated**: 2025-10-12  
**Version**: 1.0.0
