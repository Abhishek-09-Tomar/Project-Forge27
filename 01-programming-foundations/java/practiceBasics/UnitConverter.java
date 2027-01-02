/*
===== UNIT CONVERTER =====

1. Celsius to Fahrenheit
2. Kilometres to Miles
3. Kilograms to Pounds
4. Rupees to Paise
5. Exit

Enter your choice: 1

Enter temperature in Celsius: 25

Converted Temperature: 77.00 Fahrenheit

==========================

===== UNIT CONVERTER =====

1. Celsius to Fahrenheit
2. Kilometres to Miles
3. Kilograms to Pounds
4. Rupees to Paise
5. Exit

Enter your choice: 2

Enter distance in kilometres: 10

Converted Distance: 6.21 Miles

==========================

Enter your choice: 3

Enter weight in kilograms: 60

Converted Weight: 132.28 Pounds

==========================

Enter your choice: 5

Thank you for using Unit Converter!
Program terminated.
*/

package practiceBasics;

import java.util.Scanner;

public class UnitConverter {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Main menu loop
        while (true) {

            System.out.println("\n===== UNIT CONVERTER =====");
            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. Kilometres to Miles");
            System.out.println("3. Kilograms to Pounds");
            System.out.println("4. Rupees to Paise");
            System.out.println("5. Exit");

            System.out.print("\nEnter your choice: ");
            int choice = input.nextInt();

            // Exit the application
            if (choice == 5) {
                System.out.println("\nThank you for using Unit Converter!");
                System.out.println("Program terminated.");
                break;
            }

            // Validate menu choice
            if (choice < 1 || choice > 5) {
                System.out.println("Invalid choice! Please select between 1 and 5.");
                continue;
            }

            double value;
            double result;

            // Select conversion operation
            switch (choice) {

                case 1:
                    System.out.print("Enter temperature in Celsius: ");
                    value = input.nextDouble();

                    // Negative Celsius temperatures are valid.
                    result = (value * 9.0 / 5.0) + 32;

                    System.out.printf(
                            "Converted Temperature: %.2f Fahrenheit%n", result
                    );
                    break;

                case 2:
                    // Validate distance
                    while (true) {

                        System.out.print("Enter distance in kilometres: ");
                        value = input.nextDouble();

                        if (value >= 0) {
                            break;
                        } else {
                            System.out.println(
                                    "Invalid input! Distance cannot be negative."
                            );
                        }
                    }

                    result = value * 0.621371;

                    System.out.printf(
                            "Converted Distance: %.2f Miles%n", result
                    );
                    break;

                case 3:
                    // Validate weight
                    while (true) {

                        System.out.print("Enter weight in kilograms: ");
                        value = input.nextDouble();

                        if (value >= 0) {
                            break;
                        } else {
                            System.out.println(
                                    "Invalid input! Weight cannot be negative."
                            );
                        }
                    }

                    result = value * 2.20462;

                    System.out.printf(
                            "Converted Weight: %.2f Pounds%n", result
                    );
                    break;

                case 4:
                    // Validate rupees
                    while (true) {

                        System.out.print("Enter amount in rupees: ");
                        value = input.nextDouble();

                        if (value >= 0) {
                            break;
                        } else {
                            System.out.println(
                                    "Invalid input! Amount cannot be negative."
                            );
                        }
                    }

                    result = value * 100;

                    System.out.printf(
                            "Converted Amount: %.2f Paise%n", result
                    );
                    break;

                default:
                    System.out.println("Invalid conversion operation!");
            }

            System.out.println("==========================");
        }

        input.close();
    }
}
