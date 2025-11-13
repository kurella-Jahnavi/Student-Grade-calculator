import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            // Step 1: Input marks for each subject
            System.out.print("Enter the number of subjects: ");
            int numSubjects = sc.nextInt();

            double[] marks = new double[numSubjects];
            double totalMarks = 0;

            for (int i = 0; i < numSubjects; i++) {
                System.out.print("Enter marks obtained in subject " + (i + 1) + " (out of 100): ");
                marks[i] = sc.nextDouble();
                totalMarks += marks[i];
            }

            // Step 2: Calculate total marks
            System.out.println("\n----- Student Grade Report -----");
            System.out.println("Total Marks: " + totalMarks);

            // Step 3: Calculate average percentage
            double average = totalMarks / numSubjects;
            System.out.printf("Average Percentage: %.2f%%\n", average);

            // Step 4: Grade calculation based on average percentage
            String grade;
            if (average >= 90) {
                grade = "A+";
            } else if (average >= 80) {
                grade = "A";
            } else if (average >= 70) {
                grade = "B";
            } else if (average >= 60) {
                grade = "C";
            } else if (average >= 50) {
                grade = "D";
            } else {
                grade = "F (Fail)";
            }
            System.out.println("Grade: " + grade);

        }
    }
}
