package com.shristilabs.jmespath.function.string;

import com.shristilabs.jmespath.function.JmesPathFunction;
import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.FunctionArgument;

import java.util.List;

import static io.burt.jmespath.function.ArgumentConstraints.*;

/**
 * JMESPath function that pads a string on the left to a specified length.
 * Usage: pad_left(string, length, padChar)
 * Returns the padded string.
 */
public class PadLeftFunction extends JmesPathFunction {
    
    public PadLeftFunction() {
        super("pad_left", 
              typeOf(JmesPathType.STRING),
              typeOf(JmesPathType.NUMBER),
              typeOf(JmesPathType.STRING));
    }
    
    @Override
    protected <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        checkType(runtime, JmesPathType.STRING, arguments.get(0), 0);
        checkType(runtime, JmesPathType.NUMBER, arguments.get(1), 1);
        checkType(runtime, JmesPathType.STRING, arguments.get(2), 2);
        
        String input = runtime.toString(arguments.get(0).value());
        int length = runtime.toNumber(arguments.get(1).value()).intValue();
        String padChar = runtime.toString(arguments.get(2).value());
        
        if (padChar.isEmpty()) {
            padChar = " ";
        }
        
        if (input.length() >= length) {
            return runtime.createString(input);
        }
        
        int padLength = length - input.length();
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < padLength; i++) {
            result.append(padChar.charAt(i % padChar.length()));
        }
        result.append(input);
        
        return runtime.createString(result.toString());
    }
}
