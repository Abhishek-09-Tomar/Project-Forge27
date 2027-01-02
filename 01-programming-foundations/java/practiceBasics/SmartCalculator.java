
package practiceBasics;

import java.util.Scanner;

public class SmartCalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Calculator menu loop
        while (true) {

            System.out.println("\n===== SMART CALCULATOR =====");
            System.out.println("1. Addition (+)");
            System.out.println("2. Subtraction (-)");
            System.out.println("3. Multiplication (*)");
            System.out.println("4. Division (/)");
            System.out.println("5. Modulus (%)");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice: ");
            int choice = input.nextInt();

            // Exit the calculator
            if (choice == 6) {
                System.out.println("\nThank you for using Smart Calculator!");
                System.out.println("Program terminated.");
                break;
            }

            // Validate menu choice
            if (choice < 1 || choice > 6) {
                System.out.println("Invalid choice! Please select between 1 and 6.");
                continue;
            }

            // Take two numbers from the user
            System.out.print("Enter first number: ");
            double num1 = input.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = input.nextDouble();

            double result;

            // Perform mathematical operations
            switch (choice) {

                case 1:
                    result = num1 + num2;
                    System.out.println("Addition Result: " + result);
                    break;

                case 2:
                    result = num1 - num2;
                    System.out.println("Subtraction Result: " + result);
                    break;

                case 3:
                    result = num1 * num2;
                    System.out.println("Multiplication Result: " + result);
                    break;

                case 4:
                    if (num2 == 0) {
                        System.out.println("Error: Division by zero is not allowed!");
                    } else {
                        result = num1 / num2;
                        System.out.println("Division Result: " + result);
                    }
                    break;

                case 5:
                    if (num2 == 0) {
                        System.out.println("Error: Modulus by zero is not allowed!");
                    } else {
                        result = num1 % num2;
                        System.out.println("Modulus Result: " + result);
                    }
                    break;

                default:
                    System.out.println("Invalid operation!");
            }

            System.out.println("============================");
        }
        input.close();
    }
}
