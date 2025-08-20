package essignment4;

import java.util.Scanner;

public class Exercise4_SimpleCalculator {

    public static void main(String arg[]) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number:");
        int a = scanner.nextInt();

        System.out.print("Enter second number:");
        int b = scanner.nextInt();

        System.out.print("Enter (+,-,*,/):");
        char operator = scanner.next().charAt(0);
        switch (operator){
            case '+' : System.out.println(+ a + "+" + b + "=" + (a+b)); break;
            case '-' : System.out.println(+ a + "+" + b + "=" + (a-b)); break;
            case '*' : System.out.println(+ a + "+" + b + "=" + (a*b)); break;
            case '/' : 
                if(b!=0){
                System.out.println(+ a + "+" + b + "=" + (a/b)); break;
                }else{
                    System.out.println("Error!"); break;
                }
            default : System.out.println("Error!");
        }
    }
}
