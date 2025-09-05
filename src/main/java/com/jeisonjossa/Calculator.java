package com.jeisonjossa;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Calculator {

    private final OperationFactory factory = OperationFactory.getInstance();

    public BigDecimal compute(String symbol, Number a, Number b) {
        Operation op = factory.bySymbol(symbol);
        return op.apply(NumberAdapter.toBigDecimal(a), NumberAdapter.toBigDecimal(b));
    }

    public BigDecimal sumar(Number a, Number b)        { return compute("+", a, b); }
    public BigDecimal restar(Number a, Number b)       { return compute("-", a, b); }
    public BigDecimal multiplicar(Number a, Number b)  { return compute("*", a, b); }
    public BigDecimal dividir(Number a, Number b)      { return compute("/", a, b); }

    public void configurarDivision(int escala, RoundingMode modo) {
        factory.configureDivision(escala, modo);
    }
}
