package com.jeisonjossa;

import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.Map;

public final class OperationFactory {

    private static final OperationFactory INSTANCE = new OperationFactory();

    private final Map<OpType, Operation> registry = new EnumMap<>(OpType.class);

    private OperationFactory() {
        registry.put(OpType.SUMA,       new AddOperation());
        registry.put(OpType.RESTA,      new SubtractOperation());
        registry.put(OpType.MULTIPLICA, new MultiplyOperation());
        registry.put(OpType.DIVIDE,     new DivideOperation(10, RoundingMode.HALF_UP));
    }

    public static OperationFactory getInstance() {
        return INSTANCE;
    }

    public Operation byType(OpType type) {
        return registry.get(type);
    }

    public Operation bySymbol(String symbol) {
        return byType(OpType.fromSymbol(symbol));
    }

    public void configureDivision(int scale, RoundingMode mode) {
        registry.put(OpType.DIVIDE, new DivideOperation(scale, mode));
    }
}
