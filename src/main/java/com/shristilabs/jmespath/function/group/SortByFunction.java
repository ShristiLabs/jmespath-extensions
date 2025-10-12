package com.shristilabs.jmespath.function.group;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.util.*;

import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that sorts array elements by a key.
 * Usage: sort_by(array, key)
 * Returns a new array sorted by the specified key property.
 */
public class SortByFunction extends JmesPathFunction {
    
    public SortByFunction() {
        super("sort_by", 
              typeOf(JmesPathType.ARRAY),
              typeOf(JmesPathType.STRING));
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        checkType(runtime, JmesPathType.ARRAY, arguments.get(0), 0);
        checkType(runtime, JmesPathType.STRING, arguments.get(1), 1);
        
        T array = arguments.get(0).value();
        String key = runtime.toString(arguments.get(1).value());
        
        List<T> items = new ArrayList<>(runtime.toList(array));
        
        // Sort items by the key property
        items.sort((a, b) -> {
            if (runtime.typeOf(a) != JmesPathType.OBJECT || runtime.typeOf(b) != JmesPathType.OBJECT) {
                return 0;
            }
            
            T aValue = runtime.getProperty(a, key);
            T bValue = runtime.getProperty(b, key);
            
            if (aValue == null && bValue == null) return 0;
            if (aValue == null) return 1;
            if (bValue == null) return -1;
            
            JmesPathType aType = runtime.typeOf(aValue);
            JmesPathType bType = runtime.typeOf(bValue);
            
            if (aType != bType) return 0;
            
            if (aType == JmesPathType.NUMBER) {
                Number aNum = runtime.toNumber(aValue);
                Number bNum = runtime.toNumber(bValue);
                return Double.compare(aNum.doubleValue(), bNum.doubleValue());
            } else if (aType == JmesPathType.STRING) {
                String aStr = runtime.toString(aValue);
                String bStr = runtime.toString(bValue);
                return aStr.compareTo(bStr);
            }
            
            return 0;
        });
        
        return runtime.createArray(items);
    }
}
