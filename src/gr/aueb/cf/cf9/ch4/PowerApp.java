package gr.aueb.cf.cf9.ch4;

import java.util.Scanner;

/**
 * o xristis isagi ta base k power k t programa upologizi sto base ^ power , px 2^ 10 = 1024.
 */
public class PowerApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int base = 0;
        int power = 0;
        int result = 1;

        System.out.println("Please select a base ans a power");
        base = scanner.nextInt();
        power = scanner.nextInt();

        for ( int i = 1; i<= power; i++) {

            result *= base;
        }

        System.out.printf("The base is %d , and the power is %d, and the result is %d", base,power,result);


    }
}
