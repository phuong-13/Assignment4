package essignment4;

import java.util.Scanner;

public class Exercise2_AgeGroupCategorization {

    public static void main(String arg[]) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Int:");
        int number = scanner.nextInt();

        if (0 < number && number <= 12) {
            System.out.println("Child");
        } else if(13 <= number && number <= 19){
            System.out.println("Teenager");
            }else if(20 <= number && number <= 59){
                System.out.println("Adult");
                }else if(number>=60){
                    System.out.println("Senior");
                }
    }
}
