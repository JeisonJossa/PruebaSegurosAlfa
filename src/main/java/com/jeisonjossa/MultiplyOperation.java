package com.jeisonjossa;

import java.math.BigDecimal;

final class MultiplyOperation implements Operation {
    @Override
    public BigDecimal apply(BigDecimal a, BigDecimal b) {
        return a.multiply(b);
    }
}
