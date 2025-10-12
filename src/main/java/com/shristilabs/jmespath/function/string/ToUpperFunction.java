package com.shristilabs.jmespath.function.string;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.util.List;

import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that converts a string to uppercase.
 * Usage: to_upper(string)
 */
public class ToUpperFunction extends JmesPathFunction {
    
    public ToUpperFunction() {
        super("to_upper", typeOf(JmesPathType.STRING));
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        checkType(runtime, JmesPathType.STRING, arguments.get(0), 0);
        
        String input = runtime.toString(arguments.get(0).value());
        String result = input.toUpperCase();
        
        return runtime.createString(result);
    }
}
