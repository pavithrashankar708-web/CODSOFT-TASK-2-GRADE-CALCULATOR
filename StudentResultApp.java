import java.util.Scanner;

public class StudentResultApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] subjects = {"Tamil", "English", "Maths", "Science", "Social"};
        int totalMarks = 0;

        for (int i = 0; i < subjects.length; i++) {
            System.out.print("Enter marks for " + subjects[i] + " (out of 100): ");
            int marks = sc.nextInt();

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks! Enter between 0 and 100.");
                i--; // repeat same subject
                continue;
            }

            totalMarks += marks;
        }

        double average = (double) totalMarks / subjects.length;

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

        System.out.println("\n----- RESULT -----");
        System.out.println("Total Marks     : " + totalMarks + " / 500");
        System.out.printf("Average Percent  : %.2f%%\n", average);
        System.out.println("Grade            : " + grade);

        sc.close();
    }
}