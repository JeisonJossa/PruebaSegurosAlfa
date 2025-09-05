package com.jeisonjossa;

import java.math.BigDecimal;

final class SubtractOperation implements Operation {
    @Override
    public BigDecimal apply(BigDecimal a, BigDecimal b) {
        return a.subtract(b);
    }
}
