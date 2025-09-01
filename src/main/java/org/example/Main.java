package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Calculator calc = new Calculator(); // создаём объект калькулятора

        System.out.println("=== Калькулятор (int) ===");
        System.out.println("Операции: +, -, *, /, %, ^, sqrt");


        while (true) {
            System.out.println("\nВведите первое число:");
            String input = scanner.next();
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Программа завершена.");
                break;
            }
            int num1;
            try {

                num1 = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число.");
                continue;
            }

            System.out.println("Введите операцию (+, -, *, /, %, ^, sqrt: ");
            String operator = scanner.next();

            try {
                int result;

                if (operator.equals("sqrt")) {
                    result = calc.sqrt(num1);

                } else {
                    System.out.println("Введите второе число: ");
                    int num2 = scanner.nextInt();

                    switch (operator) {
                        case "+":
                            result = calc.add(num1, num2);
                            break;
                        case "-":
                            result = calc.subtract(num1, num2);
                            break;
                        case "*":
                            result = calc.multiply(num1, num2);
                            break;
                        case "/":
                            result = calc.divide(num1, num2);
                            break;
                        case "%":
                            result = calc.mod(num1, num2);
                            break;
                        case "^":
                            result = calc.power(num1, num2);
                            break;

                        default:

                            System.out.println("Ошибка: неизвестная операция.");
                            System.out.println("Доступные операции: +, -, *, /, %, ^, sqrt");
                            continue;
                    }
                }

                System.out.println("Результат: " + result);


            } catch (ArithmeticException e) {
                System.out.println(e.getMessage());
            }
        }

        scanner.close();
    }
}



