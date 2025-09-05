package com.jeisonjossa;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

final class DivideOperation implements Operation {
    private final int scale;
    private final RoundingMode mode;

    DivideOperation(int scale, RoundingMode mode) {
        this.scale = scale;
        this.mode = Objects.requireNonNull(mode);
    }

    @Override
    public BigDecimal apply(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new ArithmeticException("División por cero");
        }
        return a.divide(b, scale, mode);
    }
}
