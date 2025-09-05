package com.jeisonjossa;

import java.math.BigDecimal;

public final class NumberAdapter {

    private NumberAdapter() {}

    public static BigDecimal toBigDecimal(int n)      { return BigDecimal.valueOf(n); }
    public static BigDecimal toBigDecimal(long n)     { return BigDecimal.valueOf(n); }
    public static BigDecimal toBigDecimal(double n)   { return BigDecimal.valueOf(n); }
    public static BigDecimal toBigDecimal(String s)   { return new BigDecimal(s.trim()); }
    public static BigDecimal toBigDecimal(BigDecimal b){ return b; }

    public static BigDecimal toBigDecimal(Number n) {
        if (n == null) throw new IllegalArgumentException("Número nulo");
        if (n instanceof BigDecimal bd) return bd;
        if (n instanceof Integer i)     return BigDecimal.valueOf(i.longValue());
        if (n instanceof Long l)        return BigDecimal.valueOf(l.longValue());
        if (n instanceof Double d)      return BigDecimal.valueOf(d.doubleValue());
        if (n instanceof Float f)       return BigDecimal.valueOf(f.doubleValue());
        if (n instanceof Short s)       return BigDecimal.valueOf(s.longValue());
        if (n instanceof Byte b)        return BigDecimal.valueOf(b.longValue());
        return new BigDecimal(n.toString());
    }
}
