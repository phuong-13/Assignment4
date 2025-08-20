package essignment4;

import java.util.Scanner;

public class Exercise9_AbsoluteValueWithTernaryOperator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        int absolute = (number >= 0) ? number : -number;

        System.out.println("The absolute value is " + absolute);
    }
}
