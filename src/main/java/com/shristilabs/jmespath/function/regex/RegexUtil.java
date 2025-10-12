package com.shristilabs.jmespath.function.regex;

import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public class RegexUtil {
    
    public static Pattern getOrCompilePattern(String patternStr, int maxCacheSize, ConcurrentHashMap<String, Pattern> patternCache) {
        Pattern pattern = patternCache.get(patternStr);
        if (pattern == null) {
            try {
                pattern = Pattern.compile(patternStr);

                // Simple cache size management
                if (patternCache.size() >= maxCacheSize) {
                    patternCache.clear();
                }

                patternCache.put(patternStr, pattern);
            } catch (PatternSyntaxException e) {
                throw new IllegalArgumentException(
                        "Invalid regex pattern: '" + patternStr + "'. " + e.getDescription(), e);
            }
        }
        return pattern;
    }
    
}
