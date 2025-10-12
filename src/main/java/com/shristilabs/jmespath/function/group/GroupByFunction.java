package com.shristilabs.jmespath.function.group;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.util.*;

import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that groups array elements by a key.
 * Usage: group_by(array, key)
 * Returns an object where keys are the grouped values and values are arrays of matching items.
 */
public class GroupByFunction extends JmesPathFunction {
    
    public GroupByFunction() {
        super("group_by", 
              typeOf(JmesPathType.ARRAY),
              typeOf(JmesPathType.STRING));
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        checkType(runtime, JmesPathType.ARRAY, arguments.get(0), 0);
        checkType(runtime, JmesPathType.STRING, arguments.get(1), 1);
        
        T array = arguments.get(0).value();
        String key = runtime.toString(arguments.get(1).value());
        
        Map<String, List<T>> groups = new LinkedHashMap<>();
        
        for (T item : runtime.toList(array)) {
            if (runtime.typeOf(item) == JmesPathType.OBJECT) {
                T keyValue = runtime.getProperty(item, key);
                if (keyValue != null) {
                    String groupKey = runtime.toString(keyValue);
                    groups.computeIfAbsent(groupKey, k -> new ArrayList<>()).add(item);
                }
            }
        }
        
        // Convert to object
        Map<T, T> result = new LinkedHashMap<>();
        for (Map.Entry<String, List<T>> entry : groups.entrySet()) {
            result.put(runtime.createString(entry.getKey()), runtime.createArray(entry.getValue()));
        }
        
        return runtime.createObject(result);
    }
}
