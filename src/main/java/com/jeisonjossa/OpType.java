package com.jeisonjossa;

public enum OpType {
    SUMA("+"),
    RESTA("-"),
    MULTIPLICA("*"),
    DIVIDE("/");

    private final String symbol;

    OpType(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }

    public static OpType fromSymbol(String s) {
        return switch (s) {
            case "+" -> SUMA;
            case "-" -> RESTA;
            case "*" -> MULTIPLICA;
            case "/" -> DIVIDE;
            default -> throw new IllegalArgumentException("Operación no soportada: " + s);
        };
    }
}
