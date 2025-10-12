package com.shristilabs.jmespath.function;

import io.burt.jmespath.Adapter;
import io.burt.jmespath.JmesPathType;
import io.burt.jmespath.function.ArgumentConstraint;
import io.burt.jmespath.function.BaseFunction;
import io.burt.jmespath.function.FunctionArgument;

import java.util.List;

/**
 * Base class for custom JMESPath functions.
 */
public abstract class JmesPathFunction extends BaseFunction {
    
    protected JmesPathFunction(String name, ArgumentConstraint... constraints) {
        super(name, constraints);
    }
    
    @Override
    protected <T> T callFunction(Adapter<T> runtime, List<FunctionArgument<T>> arguments) {
        return functionCall(runtime, arguments);
    }
    
    protected abstract <T> T functionCall(Adapter<T> runtime, List<FunctionArgument<T>> arguments);
    
    protected <T> void checkType(Adapter<T> runtime, JmesPathType expected, FunctionArgument<T> argument, int position) {
        T value = argument.value();
        if (runtime.typeOf(value) != expected) {
            throw new ArgumentTypeException(name(), expected, runtime.typeOf(value), position);
        }
    }
    
    protected <T> void checkTypes(Adapter<T> runtime, JmesPathType expected, List<FunctionArgument<T>> arguments, int start) {
        for (int i = start; i < arguments.size(); i++) {
            checkType(runtime, expected, arguments.get(i), i);
        }
    }
}
