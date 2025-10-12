package com.shristilabs.jmespath.function.filter;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.util.*;

import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that takes the first N elements from an array.
 * Usage: take(array, count)
 * Returns an array with at most count elements.
 */
public class TakeFunction extends JmesPathFunction {
    
    public TakeFunction() {
        super("take", 
              typeOf(JmesPathType.ARRAY),
              typeOf(JmesPathType.NUMBER));
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        checkType(runtime, JmesPathType.ARRAY, arguments.get(0), 0);
        checkType(runtime, JmesPathType.NUMBER, arguments.get(1), 1);
        
        T array = arguments.get(0).value();
        int count = runtime.toNumber(arguments.get(1).value()).intValue();
        
        List<T> items = runtime.toList(array);
        int takeCount = Math.max(0, Math.min(count, items.size()));
        
        List<T> result = new ArrayList<>(items.subList(0, takeCount));
        
        return runtime.createArray(result);
    }
}
