package com.shristilabs.jmespath.function.filter;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.util.*;

import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that filters out empty values from an array.
 * Usage: filter_empty(array)
 * Removes null, empty strings, empty arrays, and empty objects.
 */
public class FilterEmptyFunction extends JmesPathFunction {
    
    public FilterEmptyFunction() {
        super("filter_empty", typeOf(JmesPathType.ARRAY));
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        checkType(runtime, JmesPathType.ARRAY, arguments.get(0), 0);
        
        T array = arguments.get(0).value();
        List<T> result = new ArrayList<>();
        
        for (T item : runtime.toList(array)) {
            JmesPathType type = runtime.typeOf(item);
            
            boolean isEmpty = false;
            if (type == JmesPathType.NULL) {
                isEmpty = true;
            } else if (type == JmesPathType.STRING) {
                isEmpty = runtime.toString(item).isEmpty();
            } else if (type == JmesPathType.ARRAY) {
                isEmpty = runtime.toList(item).isEmpty();
            } else if (type == JmesPathType.OBJECT) {
                isEmpty = runtime.getPropertyNames(item).isEmpty();
            }
            
            if (!isEmpty) {
                result.add(item);
            }
        }
        
        return runtime.createArray(result);
    }
}
