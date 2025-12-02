package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * Count the number of positive numbers.
 * how many loops will be needed is a case that
 * happens @ruuntime.
 */
public class PositivesCountApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = 0;
        int positive = 0;

        System.out.println("Please pick a number: ");
        num = scanner.nextInt();

         while (num >= 0) {
             positive++;
             System.out.println("Please enter a number; ");
             num = scanner.nextInt();
         }
        System.out.println("The count of positive numbers is: " + positive);
    }
}
