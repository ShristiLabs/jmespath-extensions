package com.shristilabs.jmespath.function.filter;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.util.*;

import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that filters out null values from an array.
 * Usage: filter_not_null(array)
 * Returns an array with all null values removed.
 */
public class FilterNotNullFunction extends JmesPathFunction {
    
    public FilterNotNullFunction() {
        super("filter_not_null", typeOf(JmesPathType.ARRAY));
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        checkType(runtime, JmesPathType.ARRAY, arguments.get(0), 0);
        
        T array = arguments.get(0).value();
        List<T> result = new ArrayList<>();
        
        for (T item : runtime.toList(array)) {
            if (runtime.typeOf(item) != JmesPathType.NULL) {
                result.add(item);
            }
        }
        
        return runtime.createArray(result);
    }
}
