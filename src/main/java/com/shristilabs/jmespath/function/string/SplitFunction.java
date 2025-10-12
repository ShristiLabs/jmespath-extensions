package com.shristilabs.jmespath.function.string;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.util.ArrayList;
import java.util.List;

import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that splits a string by a delimiter.
 * Usage: split(string, delimiter)
 * Returns an array of substrings.
 */
public class SplitFunction extends JmesPathFunction {
    
    public SplitFunction() {
        super("split", 
              typeOf(JmesPathType.STRING),
              typeOf(JmesPathType.STRING));
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        checkType(runtime, JmesPathType.STRING, arguments.get(0), 0);
        checkType(runtime, JmesPathType.STRING, arguments.get(1), 1);
        
        String input = runtime.toString(arguments.get(0).value());
        String delimiter = runtime.toString(arguments.get(1).value());
        
        String[] parts = input.split(java.util.regex.Pattern.quote(delimiter), -1);
        
        List<T> result = new ArrayList<>();
        for (String part : parts) {
            result.add(runtime.createString(part));
        }
        
        return runtime.createArray(result);
    }
}
