package org.example;
import java.util.Scanner;
public class basicoperation {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Input numbers
            System.out.print("Enter first number: ");
            double a = sc.nextDouble();

            System.out.print("Enter second number: ");
            double b = sc.nextDouble();

            // Operations
            double addition = a + b;
            double subtraction = a - b;
            double multiplication = a * b;

            // Handle division safely
            String division;
            if (b != 0) {
                division = String.valueOf(a / b);
            } else {
                division = "Undefined (division by zero)";
            }

            // Output results
            System.out.println("Addition: " + addition);
            System.out.println("Subtraction: " + subtraction);
            System.out.println("Multiplication: " + multiplication);
            System.out.println("Division: " + division);

            sc.close();
        }
    }
