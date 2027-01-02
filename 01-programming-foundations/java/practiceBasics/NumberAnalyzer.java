/*
===== NUMBER ANALYZER =====

Enter an integer: 120

===== ANALYSIS RESULT =====

Number: 120
Nature: Positive
Type: Even
Divisible by 5: Yes
Divisible by 10: Yes
Number of digits: Three-digit
Prime Status: Not a Prime Number

===========================
*/

package practiceBasics;

import java.util.Scanner;

public class NumberAnalyzer {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===== NUMBER ANALYZER =====");
        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        System.out.println("\n===== ANALYSIS RESULT =====");
        System.out.println("Number: " + number);

        // 1. Positive, Negative or Zero
        if (number > 0) {
            System.out.println("Nature: Positive");
        } else if (number < 0) {
            System.out.println("Nature: Negative");
        } else {
            System.out.println("Nature: Zero");
        }

        // 2. Even or Odd
        if (number % 2 == 0) {
            System.out.println("Type: Even");
        } else {
            System.out.println("Type: Odd");
        }

        // 3. Divisibility checks
        System.out.println("Divisible by 5: " +
                (number % 5 == 0 ? "Yes" : "No"));

        System.out.println("Divisible by 10: " +
                (number % 10 == 0 ? "Yes" : "No"));

        // 4. Count digits
        long temp = Math.abs((long) number);
        int digitCount = 1;

        while (temp >= 10) {
            temp /= 10;
            digitCount++;
        }

        System.out.println("Number of digits: " + digitCount);

        // 5. Prime number check
        boolean isPrime = true;

        if (number <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i <= number / i; i++) {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        System.out.println("Prime Status: " +
                (isPrime ? "Prime Number" : "Not a Prime Number"));

        System.out.println("===========================");

        input.close();
    }
}
