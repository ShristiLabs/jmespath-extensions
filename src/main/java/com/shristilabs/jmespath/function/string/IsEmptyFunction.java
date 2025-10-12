package com.shristilabs.jmespath.function.string;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.util.List;

import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that checks if a string is empty (length is 0).
 * Usage: is_empty(string)
 * Returns true if the string has zero length, false otherwise.
 */
public class IsEmptyFunction extends JmesPathFunction {
    
    public IsEmptyFunction() {
        super("is_empty", typeOf(JmesPathType.STRING));
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        checkType(runtime, JmesPathType.STRING, arguments.get(0), 0);
        
        String input = runtime.toString(arguments.get(0).value());
        boolean result = input.isEmpty();
        
        return runtime.createBoolean(result);
    }
}
