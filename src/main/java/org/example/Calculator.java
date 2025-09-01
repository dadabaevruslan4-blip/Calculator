package org.example;

public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b)  {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) throw new ArithmeticException("Ошибка: деление на ноль!");
        return a / b;
    }

    public int mod(int a, int b) {
        return (int) Math.pow(a, b);
    }

    public int sqrt(int a) {
        if (a < 0) throw new ArithmeticException("Ошибка: отрицательное число!");
        return (int) Math.sqrt(a);
    }

    public int power(int a, int b) {
        return (int) Math.pow(a,b);
    }
}




