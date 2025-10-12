package com.shristilabs.jmespath.function.math;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.util.List;

import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that multiplies two numbers.
 * Usage: multiply(a, b)
 */
public class MultiplyFunction extends JmesPathFunction {
    
    public MultiplyFunction() {
        super("multiply", 
              typeOf(JmesPathType.NUMBER),
              typeOf(JmesPathType.NUMBER));
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        checkType(runtime, JmesPathType.NUMBER, arguments.get(0), 0);
        checkType(runtime, JmesPathType.NUMBER, arguments.get(1), 1);
        
        Number a = runtime.toNumber(arguments.get(0).value());
        Number b = runtime.toNumber(arguments.get(1).value());
        double result = a.doubleValue() * b.doubleValue();
        
        return runtime.createNumber(result);
    }
}
