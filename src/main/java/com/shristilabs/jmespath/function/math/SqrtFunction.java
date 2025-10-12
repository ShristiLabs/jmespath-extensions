package com.shristilabs.jmespath.function.math;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.util.List;

import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that returns the square root of a number.
 * Usage: sqrt(number)
 */
public class SqrtFunction extends JmesPathFunction {
    
    public SqrtFunction() {
        super("sqrt", typeOf(JmesPathType.NUMBER));
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        checkType(runtime, JmesPathType.NUMBER, arguments.get(0), 0);
        
        Number input = runtime.toNumber(arguments.get(0).value());
        
        if (input.doubleValue() < 0) {
            throw new ArithmeticException("Cannot calculate square root of negative number");
        }
        
        double result = Math.sqrt(input.doubleValue());
        
        return runtime.createNumber(result);
    }
}
