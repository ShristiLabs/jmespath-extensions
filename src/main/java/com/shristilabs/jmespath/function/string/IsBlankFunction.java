package com.shristilabs.jmespath.function.string;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.util.List;

import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that checks if a string is blank (empty or contains only whitespace).
 * Usage: is_blank(string)
 * Returns true if the string is empty or contains only whitespace characters, false otherwise.
 */
public class IsBlankFunction extends JmesPathFunction {
    
    public IsBlankFunction() {
        super("is_blank", typeOf(JmesPathType.STRING));
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        checkType(runtime, JmesPathType.STRING, arguments.get(0), 0);
        
        String input = runtime.toString(arguments.get(0).value());
        boolean result = input.trim().isEmpty();
        
        return runtime.createBoolean(result);
    }
}
