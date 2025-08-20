package essignment4;

import java.util.Scanner;

public class Exercise5_DayOfTheWeek {
     public static void main(String []args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = scanner.nextInt();
        switch(n){
            case 1: System.out.print("Sunday"); break;
            case 2: System.out.print("Monday"); break;
            case 3: System.out.print("Tuesday"); break;
            case 4: System.out.print("Wednesday"); break;
            case 5: System.out.print("Thursday"); break;
            case 6: System.out.print("Friday"); break;
            case 7: System.out.print("Saturday"); break;
            default: System.out.println("invalid values");
        }
}
}