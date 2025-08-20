package essignment4;

import java.util.Scanner;

public class Exercise8_QuadrantDetermination {

    public static void main(String arg[]) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter x:");
        double x = scanner.nextDouble();

        System.out.print("Enter y:");
        Double y = scanner.nextDouble();

        if (x > 0 && y > 0) {
            System.out.println("The point is in the 1st quadrant");
        } else if (x < 0 && y > 0) {
            System.out.println("The point is in the 2nd quadrant");
        } else if (x < 0 && y < 0) {
            System.out.println("The point is in the 3rd quadrant");
        } else if (x > 0 && y < 0) {
            System.out.println("The point is in the 4th quadrant");
        }else{
            System.out.println("The point is on an axis");
        }
    }
}
