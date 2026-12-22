import java.util.Scanner;

public class StudentResult {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks for Subject 1: ");
        int s1 = sc.nextInt();

        System.out.print("Enter marks for Subject 2: ");
        int s2 = sc.nextInt();

        System.out.print("Enter marks for Subject 3: ");
        int s3 = sc.nextInt();

        int total = s1 + s2 + s3;
        double average = total / 3.0;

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
            grade = "Fail";
        }

        System.out.println("\n--- Result ---");
        System.out.println("Total Marks: " + total + "/300");
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Grade: " + grade);

        sc.close();
    }
}