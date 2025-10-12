package com.shristilabs.jmespath.function.filter;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.util.*;

import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that skips the first N elements from an array.
 * Usage: skip(array, count)
 * Returns an array with the first count elements removed.
 */
public class SkipFunction extends JmesPathFunction {
    
    public SkipFunction() {
        super("skip", 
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
        int skipCount = Math.max(0, Math.min(count, items.size()));
        
        List<T> result = new ArrayList<>(items.subList(skipCount, items.size()));
        
        return runtime.createArray(result);
    }
}
