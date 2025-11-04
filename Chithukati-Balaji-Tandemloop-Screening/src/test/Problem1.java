package test;


import java.util.Scanner;

class Calculator {
    private double a;
    private double b;

    Calculator(double a, double b) { this.a = a; this.b = b; }

    double add() { return a + b; }
    double subtract() { return a - b; }
    double multiply() { return a * b; }
    Double divide() { 
        if (b == 0.0) return null;
        return a / b;
    }
}

public class Problem1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter a (double): ");
            double a = sc.nextDouble();
            System.out.print("Enter b (double): ");
            double b = sc.nextDouble();
            sc.nextLine(); // consume newline
            System.out.print("Enter operation (add, +, subtract, -, multiply, *, divide, /): ");
            String op = sc.nextLine().trim().toLowerCase();

            Calculator calc = new Calculator(a, b);
            switch (op) {
                case "add":
                case "+":
                    System.out.println(calc.add());
                    break;
                case "subtract":
                case "-":
                  System.out.println(calc.subtract());
                    break;
                case "multiply":
                case "*":
                    System.out.println(calc.multiply());
                    break;
                case "divide":
                case "/":
                    Double res = calc.divide();
                    if (res == null) System.out.println("Error: Division by zero");
                    else System.out.println(res);
                    break;
                default:
                    System.out.println("Unknown operation: " + op);
            }
        } finally {
            sc.close();
        }
    }
}
