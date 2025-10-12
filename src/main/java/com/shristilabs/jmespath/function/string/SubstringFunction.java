package com.shristilabs.jmespath.function.string;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.util.List;

import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that extracts a substring.
 * Usage: substring(string, start, length)
 */
public class SubstringFunction extends JmesPathFunction {
    
    public SubstringFunction() {
        super("substring", 
              typeOf(JmesPathType.STRING),
              typeOf(JmesPathType.NUMBER),
              typeOf(JmesPathType.NUMBER));
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        checkType(runtime, JmesPathType.STRING, arguments.get(0), 0);
        checkType(runtime, JmesPathType.NUMBER, arguments.get(1), 1);
        checkType(runtime, JmesPathType.NUMBER, arguments.get(2), 2);
        
        String input = runtime.toString(arguments.get(0).value());
        int start = runtime.toNumber(arguments.get(1).value()).intValue();
        int length = runtime.toNumber(arguments.get(2).value()).intValue();
        
        // Handle negative start (from end)
        if (start < 0) {
            start = input.length() + start;
        }
        
        // Bounds checking
        start = Math.max(0, Math.min(start, input.length()));
        int end = Math.min(start + length, input.length());
        
        String result = input.substring(start, end);
        
        return runtime.createString(result);
    }
}
