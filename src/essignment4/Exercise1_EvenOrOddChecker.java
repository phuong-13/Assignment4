package essignment4;

import java.util.Scanner;

public class Exercise1_EvenOrOddChecker {
    public static void main(String arg[]){
    Scanner scanner = new Scanner(System.in);
    
    System.out.print("Enter Int:");
    int number = scanner.nextInt();
    
    if(number % 2 == 0){
        System.out.println(+ number + " is an even number");
    }
    else{
        System.out.println(+ number + " is an odd number");
    }
}
}