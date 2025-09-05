package com.jeisonjossa;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("5 + 7 = " + calc.sumar(5, 7));
        System.out.println("9 - 2 = " + calc.restar(9, 2));
        System.out.println("3 * 4 = " + calc.multiplicar(3, 4));
        System.out.println("8 / 3 = " + calc.dividir(8, 3));

        System.out.println("2.5 + 0.1 = " + calc.sumar(2.5, 0.1));
        System.out.println("10.0 / 3 = " + calc.dividir(10.0, 3));

    }
}