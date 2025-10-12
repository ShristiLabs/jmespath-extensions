package com.shristilabs.jmespath.function.regex;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.shristilabs.jmespath.function.regex.RegexUtil.getOrCompilePattern;
import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that extracts all matches of a regex pattern.
 * Usage: regex_extract(string, pattern)
 * Returns an array of all matches found in the string.
 * 
 * This function caches compiled patterns for improved performance.
 * Throws IllegalArgumentException for invalid regex patterns.
 */
public class RegexExtractFunction extends JmesPathFunction {
    
    // Cache for compiled patterns to avoid recompilation overhead
    private static final ConcurrentHashMap<String, Pattern> PATTERN_CACHE = new ConcurrentHashMap<>();
    private static final int MAX_CACHE_SIZE = 100;
    
    public RegexExtractFunction() {
        super("regex_extract", 
              typeOf(JmesPathType.STRING),
              typeOf(JmesPathType.STRING));
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        checkType(runtime, JmesPathType.STRING, arguments.get(0), 0);
        checkType(runtime, JmesPathType.STRING, arguments.get(1), 1);
        
        String input = runtime.toString(arguments.get(0).value());
        String patternStr = runtime.toString(arguments.get(1).value());
        
        List<T> matches = new ArrayList<>();
        
        Pattern pattern = getOrCompilePattern(patternStr, MAX_CACHE_SIZE, PATTERN_CACHE);
        Matcher matcher = pattern.matcher(input);
        
        while (matcher.find()) {
            matches.add(runtime.createString(matcher.group()));
        }
        
        return runtime.createArray(matches);
    }
    

}
