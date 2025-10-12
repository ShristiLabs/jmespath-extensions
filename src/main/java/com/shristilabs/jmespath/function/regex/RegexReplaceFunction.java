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
 * JMESPath function that replaces text matching a regex pattern.
 * Usage: regex_replace(string, pattern, replacement)
 * Returns the string with all matches replaced.
 * 
 * This function caches compiled patterns for improved performance.
 * Throws IllegalArgumentException for invalid regex patterns.
 */
public class RegexReplaceFunction extends JmesPathFunction {
    
    // Cache for compiled patterns to avoid recompilation overhead
    private static final ConcurrentHashMap<String, Pattern> PATTERN_CACHE = new ConcurrentHashMap<>();
    private static final int MAX_CACHE_SIZE = 100;
    
    public RegexReplaceFunction() {
        super("regex_replace", 
              typeOf(JmesPathType.STRING),
              typeOf(JmesPathType.STRING),
              typeOf(JmesPathType.STRING));
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        checkType(runtime, JmesPathType.STRING, arguments.get(0), 0);
        checkType(runtime, JmesPathType.STRING, arguments.get(1), 1);
        checkType(runtime, JmesPathType.STRING, arguments.get(2), 2);
        
        String input = runtime.toString(arguments.get(0).value());
        String patternStr = runtime.toString(arguments.get(1).value());
        String replacement = runtime.toString(arguments.get(2).value());
        
        Pattern pattern = getOrCompilePattern(patternStr, MAX_CACHE_SIZE, PATTERN_CACHE);
        String result = pattern.matcher(input).replaceAll(replacement);
        return runtime.createString(result);
    }

}
