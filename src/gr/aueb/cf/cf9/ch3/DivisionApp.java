package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * o xristis isagi dio times arithmiti k
 * paranomasti k to programa upologizi to piliko, epanaliptika
 *
 * an o arithmitis ine 0 tote to programa diakoptete.
 * an o paranomastis einai 0 tote h diadikasia epanalamvanete
 */
public class DivisionApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numerator = 0;
        int denominator = 0;
        int result = 0;

        while (true) {
            System.out.println("Please enter a numerator:  ");
            numerator = scanner.nextInt();

            if (numerator == 0) {
                System.out.println("Numerator is 0. Quitting....");
                break;
            }

            System.out.println("Please enter a denominator: ");
            denominator = scanner.nextInt();

            System.out.println("Please enter a numerator:  ");
            denominator = scanner.nextInt();
            if (denominator == 0) {
                System.out.println("Can not dived by zero.");
                continue;
            }

            result = numerator / denominator;
            System.out.println("Result: " + result);
        }
    }
}
