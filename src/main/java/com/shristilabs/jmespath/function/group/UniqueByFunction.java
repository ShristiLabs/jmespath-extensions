package com.shristilabs.jmespath.function.group;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.util.*;

import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that returns unique array elements based on a key.
 * Usage: unique_by(array, key)
 * Returns an array with only the first occurrence of each unique key value.
 */
public class UniqueByFunction extends JmesPathFunction {
    
    public UniqueByFunction() {
        super("unique_by", 
              typeOf(JmesPathType.ARRAY),
              typeOf(JmesPathType.STRING));
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        checkType(runtime, JmesPathType.ARRAY, arguments.get(0), 0);
        checkType(runtime, JmesPathType.STRING, arguments.get(1), 1);
        
        T array = arguments.get(0).value();
        String key = runtime.toString(arguments.get(1).value());
        
        Set<String> seen = new LinkedHashSet<>();
        List<T> result = new ArrayList<>();
        
        for (T item : runtime.toList(array)) {
            if (runtime.typeOf(item) == JmesPathType.OBJECT) {
                T keyValue = runtime.getProperty(item, key);
                if (keyValue != null) {
                    String keyStr = runtime.toString(keyValue);
                    if (seen.add(keyStr)) {
                        result.add(item);
                    }
                }
            }
        }
        
        return runtime.createArray(result);
    }
}
