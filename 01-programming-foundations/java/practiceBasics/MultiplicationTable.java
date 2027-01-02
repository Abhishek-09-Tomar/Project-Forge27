/*
===== MULTIPLICATION TABLE GENERATOR =====

Enter a number: 7

===== TABLE OF 7 =====

7 x 1  = 7
7 x 2  = 14
7 x 3  = 21
7 x 4  = 28
7 x 5  = 35
7 x 6  = 42
7 x 7  = 49
7 x 8  = 56
7 x 9  = 63
7 x 10 = 70

=========================================

Generate another table? (Y/N): Y

Enter a number: 12

===== TABLE OF 12 =====

12 x 1  = 12
12 x 2  = 24
12 x 3  = 36
12 x 4  = 48
12 x 5  = 60
12 x 6  = 72
12 x 7  = 84
12 x 8  = 96
12 x 9  = 108
12 x 10 = 120

=========================================

Generate another table? (Y/N): N

Thank you for using Multiplication Table Generator!
Program terminated.
*/

package practiceBasics;

import java.util.Scanner;

public class MultiplicationTable {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        while (true) {

            // Take number from user
            System.out.print("\nEnter a number: ");
            int num = input.nextInt();

            // Generate multiplication table
            System.out.println("\n===== TABLE OF " + num + " =====");

            for (int i = 1; i <= 10; i++) {
                System.out.println(num + " x " + i + " = " + (num * i));
            }

            System.out.println("============================");

            // Ask whether to continue
            String choice;

            do {
                System.out.print("Generate another table? (Y/N): ");
                choice = input.next();

                if (!choice.equalsIgnoreCase("Y") &&
                        !choice.equalsIgnoreCase("N")) {

                    System.out.println("Invalid choice! Please enter Y or N.");
                }

            } while (!choice.equalsIgnoreCase("Y") &&
                    !choice.equalsIgnoreCase("N"));

            // Exit application
            if (choice.equalsIgnoreCase("N")) {
                System.out.println("\nThank you for using Multiplication Table Generator!");
                System.out.println("Program terminated.");
                break;
            }
        }
        input.close();
    }
}
