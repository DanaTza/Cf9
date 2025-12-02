package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * emfanizi ena menu mexri o xristis na epileksi exit
 */
public class MenuApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("Please choose one of the following");
            System.out.println("1. Input application");
            System.out.println("2. Delete application");
            System.out.println("3. Exit");
            choice = scanner.nextInt();
        } while (choice != 3);

        System.out.println("Thanks for using the program");
    }
}
