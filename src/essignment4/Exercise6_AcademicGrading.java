package essignment4;

import java.util.Scanner;

public class Exercise6_AcademicGrading {

    public static void main(String arg[]) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an average score:");
        float number = scanner.nextFloat();

        if (9.0 <= number && number <= 10) {
            System.out.println("Excellent");
        } else if (8.0 <= number && number <= 8.9) {
            System.out.println("Good");
        } else if (6.5 <= number && number <= 7.9) {
            System.out.println("Fair");
        } else if (5.0 <= number && number <= 6.4) {
            System.out.println("Average");
        } else if (number < 5.0) {
            System.out.println("Fail");
        }
    }
}
