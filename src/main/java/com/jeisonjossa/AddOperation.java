package com.jeisonjossa;

import java.math.BigDecimal;

final class AddOperation implements Operation {
    @Override
    public BigDecimal apply(BigDecimal a, BigDecimal b) {
        return a.add(b);
    }
}
