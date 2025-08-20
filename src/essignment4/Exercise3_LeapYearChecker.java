package essignment4;

import java.util.Scanner;

public class Exercise3_LeapYearChecker {

    public static void main(String arg[]) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Int:");
        int number = scanner.nextInt();
        
        if((number % 4 == 0 && number % 100 != 0) || (number % 400 ==0)){
                System.out.print(+ number + " is a leap year");
        }else{
              System.out.print(+ number + " is not a leap year");
        }
    }
}
