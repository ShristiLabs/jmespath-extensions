package com.shristilabs.jmespath.function.string;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.util.List;

import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that replaces all occurrences of a substring.
 * Usage: replace(string, search, replacement)
 */
public class ReplaceFunction extends JmesPathFunction {
    
    public ReplaceFunction() {
        super("replace", 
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
        String search = runtime.toString(arguments.get(1).value());
        String replacement = runtime.toString(arguments.get(2).value());
        
        String result = input.replace(search, replacement);
        
        return runtime.createString(result);
    }
}
