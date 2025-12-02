package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * count the number of iterations.
 * when the user inserts -1
 * the while-do loop will stop;
 */
public class IterationsCountApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = 0;
        int interations = 0;

        System.out.println("Please enter a number: ");
        num = scanner.nextInt();

        //epeksergasia
        while (num != -1) {
            interations++;
            System.out.println("Please enter a number:");
            num = scanner.nextInt();
        }

        System.out.println("The count of iterations is:" + interations);
    }
}
