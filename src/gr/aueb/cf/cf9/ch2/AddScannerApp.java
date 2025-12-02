package gr.aueb.cf.cf9.ch2;

import java.util.Scanner;
/**
 * diavazi dio akereous apo to stdin (keyboard)
 * k ipologizi to apotelesma.
 */
public class AddScannerApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int sum = 0;

        System.out.println("Please add two intigers ");
        num1 = scanner.nextInt();
        num2 = scanner.nextInt();
        sum = num1 + num2;

        System.out.printf("The total of %d and %d is equal to %d\n", num1,num2, sum);
    }
}
