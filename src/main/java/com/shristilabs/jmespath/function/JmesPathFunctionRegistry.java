package com.shristilabs.jmespath.function;

import com.shristilabs.jmespath.function.string.*;
import com.shristilabs.jmespath.function.math.*;
import com.shristilabs.jmespath.function.group.*;
import com.shristilabs.jmespath.function.filter.*;
import com.shristilabs.jmespath.function.regex.*;
import com.shristilabs.jmespath.function.date.*;
import io.burt.jmespath.function.FunctionRegistry;

/**
 * Registry for custom JMESPath functions.
 */
public class JmesPathFunctionRegistry extends FunctionRegistry {
    
    public JmesPathFunctionRegistry() {
        super(
            // String functions
            new ToUpperFunction(),
            new ToLowerFunction(),
            new TrimFunction(),
            new TrimLeftFunction(),
            new TrimRightFunction(),
            new ReplaceFunction(),
            new SubstringFunction(),
            new IsEmptyFunction(),
            new IsBlankFunction(),
            new SplitFunction(),
            new PadLeftFunction(),
            new PadRightFunction(),
            
            // Math functions
            new PowFunction(),
            new ToFixedFunction(),
            new MultiplyFunction(),
            new DivideFunction(),
            new ModuloFunction(),
            new SqrtFunction(),
            
            // Group functions
            new GroupByFunction(),
            new CountByFunction(),
            new UniqueByFunction(),
            new SortByFunction(),
            
            // Filter functions
            new FilterNotNullFunction(),
            new FilterEmptyFunction(),
            new TakeFunction(),
            new SkipFunction(),
            
            // Regex functions
            new RegexMatchFunction(),
            new RegexReplaceFunction(),
            new RegexExtractFunction(),
            
            // Date functions
            new DateFormatFunction(),
            new IsAfterFunction(),
            new IsBeforeFunction(),
            new IsBetweenFunction(),
            new AddFunction(),
            new SubtractFunction()
        );
    }
}
