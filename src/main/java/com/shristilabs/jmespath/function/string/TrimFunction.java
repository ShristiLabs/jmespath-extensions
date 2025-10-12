package com.shristilabs.jmespath.function.string;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.util.List;

import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that trims whitespace from both ends of a string.
 * Usage: trim(string)
 */
public class TrimFunction extends JmesPathFunction {
    
    public TrimFunction() {
        super("trim", typeOf(JmesPathType.STRING));
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        checkType(runtime, JmesPathType.STRING, arguments.get(0), 0);
        
        String input = runtime.toString(arguments.get(0).value());
        String result = input.trim();
        
        return runtime.createString(result);
    }
}
