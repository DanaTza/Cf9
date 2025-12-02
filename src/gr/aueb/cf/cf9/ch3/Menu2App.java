package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * emfanizi ena menu epilogon mexri o xristis na epileksi exit .
 */
public class Menu2App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        while (true) {
            System.out.println("Please select one of the following");
            System.out.println("1. Input application");
            System.out.println("2. Delete application");
            System.out.println("3. Exit");
            choice =scanner.nextInt();
            if (choice == 3) {
                break;
            }
        }
        System.out.println("Thanks for using the program");
    }
}
