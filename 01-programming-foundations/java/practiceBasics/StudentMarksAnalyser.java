package practiceBasics;

import java.util.Scanner;

public class StudentMarksAnalyser {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = input.nextLine();

        int totalMarks = 0;

        // Input marks of 5 subjects
        for (int i = 1; i <= 5; i++) {

            int marks;

            // Validate marks
            while (true) {

                System.out.print("Enter marks of subject " + i + ": ");
                marks = input.nextInt();

                if (marks >= 0 && marks <= 100) {
                    totalMarks += marks;
                    break;
                } else {
                    System.out.println(
                            "Invalid marks! Please enter marks between 0 and 100."
                    );
                }
            }
        }

        // Calculate percentage
        double percentageMarks = (totalMarks / 500.0) * 100;

        // Display student details
        System.out.println("\n========== RESULT ==========");
        System.out.println("Student Name: " + name);
        System.out.println("Total Marks: " + totalMarks + " / 500");
        System.out.printf("Percentage: %.2f%%\n", percentageMarks);

        // Grading system
        if (percentageMarks >= 90) {
            System.out.println("Grade: O");
        }
        else if (percentageMarks >= 80) {
            System.out.println("Grade: A+");
        }
        else if (percentageMarks >= 70) {
            System.out.println("Grade: A");
        }
        else if (percentageMarks >= 60) {
            System.out.println("Grade: B+");
        }
        else if (percentageMarks >= 50) {
            System.out.println("Grade: B");
        }
        else if (percentageMarks >= 40) {
            System.out.println("Grade: C+");
        }
        else if (percentageMarks >= 33) {
            System.out.println("Grade: C");
        }
        else {
            System.out.println("Grade: F");
        }

        // Pass or Fail
        if (percentageMarks >= 33) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }

        System.out.print("============================");

        input.close();
    }
}
