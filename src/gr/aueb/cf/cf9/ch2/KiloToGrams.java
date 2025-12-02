package gr.aueb.cf.cf9.ch2;

import java.util.Scanner;

public class KiloToGrams {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int DAYS_IN_YEAR = 365;
        int kilos = 0;
        int grams = 0;
        final int KILOS_TO_GRAMS = 1000;

        System.out.println("Please tell your kilos");

        kilos = scanner.nextInt();
        grams = kilos * KILOS_TO_GRAMS;

        System.out.printf("Kilos: %d, kilos in grams: %,d\n" , kilos, grams);

    }
}
