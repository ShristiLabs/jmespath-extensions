package com.shristilabs.jmespath.function.regex;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

import static com.shristilabs.jmespath.function.regex.RegexUtil.getOrCompilePattern;
import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that tests if a string matches a regex pattern.
 * Usage: regex_match(string, pattern)
 * Returns true if the string matches the pattern, false otherwise.
 * 
 * This function caches compiled patterns for improved performance.
 * Throws IllegalArgumentException for invalid regex patterns.
 */
public class RegexMatchFunction extends JmesPathFunction {
    
    // Cache for compiled patterns to avoid recompilation overhead
    private static final ConcurrentHashMap<String, Pattern> PATTERN_CACHE = new ConcurrentHashMap<>();
    private static final int MAX_CACHE_SIZE = 100;
    
    public RegexMatchFunction() {
        super("regex_match", 
              typeOf(JmesPathType.STRING),
              typeOf(JmesPathType.STRING));
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        checkType(runtime, JmesPathType.STRING, arguments.get(0), 0);
        checkType(runtime, JmesPathType.STRING, arguments.get(1), 1);
        
        String input = runtime.toString(arguments.get(0).value());
        String patternStr = runtime.toString(arguments.get(1).value());
        
        Pattern pattern = getOrCompilePattern(patternStr, MAX_CACHE_SIZE, PATTERN_CACHE);
        boolean matches = pattern.matcher(input).find();
        return runtime.createBoolean(matches);
    }

}
