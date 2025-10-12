package com.shristilabs.jmespath;

import com.shristilabs.jmespath.function.JmesPathFunctionRegistry;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.burt.jmespath.JmesPath;
import io.burt.jmespath.JmesPathException;
import io.burt.jmespath.Expression;
import io.burt.jmespath.RuntimeConfiguration;
import io.burt.jmespath.jackson.JacksonRuntime;

/**
 * Utility class for working with JMESPath and custom functions.
 */
public class JmesPathExtensions {
    
    private final JmesPath<JsonNode> jmespath;
    private final ObjectMapper objectMapper;
    
    /**
     * Creates a new instance with default configuration.
     */
    public JmesPathExtensions() {
        this.objectMapper = new ObjectMapper();
        RuntimeConfiguration configuration = RuntimeConfiguration.builder()
            .withFunctionRegistry(new JmesPathFunctionRegistry())
            .build();
        this.jmespath = new JacksonRuntime(configuration);
    }
    
    /**
     * Compiles a JMESPath expression with custom functions.
     *
     * @param expression JMESPath expression string
     * @return compiled expression
     * @throws JmesPathException if the expression is invalid
     */
    public Expression<JsonNode> compile(String expression) {
        return jmespath.compile(expression);
    }
    
    /**
     * Evaluates a JMESPath expression against a JSON string.
     *
     * @param expression JMESPath expression
     * @param json JSON string to evaluate against
     * @return result as JSON string
     * @throws Exception if there's an error parsing JSON or evaluating the expression
     */
    public String search(String expression, String json) throws Exception {
        JsonNode input = objectMapper.readTree(json);
        JsonNode result = compile(expression).search(input);
        return objectMapper.writeValueAsString(result);
    }
    
    /**
     * Evaluates a JMESPath expression against a JSON node.
     *
     * @param expression JMESPath expression
     * @param input JSON node to evaluate against
     * @return result as JSON node
     */
    public JsonNode search(String expression, JsonNode input) {
        return compile(expression).search(input);
    }
}
