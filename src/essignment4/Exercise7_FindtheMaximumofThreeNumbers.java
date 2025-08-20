package essignment4;

import java.util.Scanner;

public class Exercise7_FindtheMaximumofThreeNumbers {

    public static void main(String arg[]) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a:");
        int a = scanner.nextInt();

        System.out.print("Enter b:");
        int b = scanner.nextInt();

        System.out.print("Enter c:");
        int c = scanner.nextInt();
        int max;
        if (a >= b && a >= c) {
            max = a;
        } else if (b >= a && b >= c) {
            max = b;
        } else {
            max = c;
        }
        System.out.println("The largest number is " + max);
    }
}
