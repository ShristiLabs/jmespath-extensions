package com.shristilabs.jmespath.function;

import io.burt.jmespath.JmesPathType;

/**
 * Exception thrown when a function argument has an unexpected type.
 */
public class ArgumentTypeException extends RuntimeException {
    
    public ArgumentTypeException(String functionName, JmesPathType expected, JmesPathType actual, int position) {
        super(String.format(
            "%s: expected argument %d to be %s, but was %s",
            functionName,
            position + 1,
            expected.toString().toLowerCase(),
            actual.toString().toLowerCase()
        ));
    }
}
