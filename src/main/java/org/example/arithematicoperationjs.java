package org.example;
import java.util.Scanner;
public class arithematicoperationjs {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("--- Java Arithmetic Calculator ---");


        System.out.print("Enter the first number: ");
        double num1 = input.nextDouble();

        System.out.print("Enter the second number: ");
        double num2 = input.nextDouble();


        double sum = num1 + num2;
        double difference = num1 - num2;
        double product = num1 * num2;

        if (num2 != 0) {
            double quotient = num1 / num2;
            double remainder = num1 % num2;

            // Display results
            System.out.println("\n--- Results ---");
            System.out.println("Addition (Sum):        " + sum);
            System.out.println("Subtraction (Diff):   " + difference);
            System.out.println("Multiplication (Prod): " + product);
            System.out.println("Division (Quotient):  " + quotient);
            System.out.println("Modulo (Remainder):    " + remainder);
        } else {
            System.out.println("\n--- Results ---");
            System.out.println("Addition: " + sum);
            System.out.println("Subtraction: " + difference);
            System.out.println("Multiplication: " + product);
            System.out.println("Error: Cannot divide by zero for Quotient or Modulo.");
        }

        input.close();
    }
}
