package com.shristilabs.jmespath.function.math;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that formats a number to a fixed number of decimal places.
 * Usage: to_fixed(number, decimals)
 */
public class ToFixedFunction extends JmesPathFunction {
    
    public ToFixedFunction() {
        super("to_fixed", 
              typeOf(JmesPathType.NUMBER),
              typeOf(JmesPathType.NUMBER));
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        checkType(runtime, JmesPathType.NUMBER, arguments.get(0), 0);
        checkType(runtime, JmesPathType.NUMBER, arguments.get(1), 1);
        
        Number value = runtime.toNumber(arguments.get(0).value());
        int decimals = runtime.toNumber(arguments.get(1).value()).intValue();
        
        BigDecimal bd = BigDecimal.valueOf(value.doubleValue());
        bd = bd.setScale(decimals, RoundingMode.HALF_UP);
        
        return runtime.createNumber(bd.doubleValue());
    }
}
