package gr.aueb.cf.cf9.ch2;

import java.util.Scanner;

/**
 * o xristis eisagi enan akaireo pou simvolizei mia thermokrasia k to proggrama upologizei an i thermokrasia ine < 0
 * tote mia metavliti ginetai true,
 * allios ginete false.
 */
public class TemperatureApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int temperature = 0;
        boolean isTempBelowZero = false;

        System.out.println("Please select a temperature");
        temperature = scanner.nextInt();

        isTempBelowZero = temperature < 0;

        System.out.println("The temperature is less than 0: " + isTempBelowZero);
    }
}
