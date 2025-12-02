package gr.aueb.cf.cf9.ch5;

import java.util.Scanner;
// mia methodo pou na ipologizi to power stin n .
public class PowerApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int base = 0;
        int power = 0;
        int result = 0;
        System.out.println("Please give the base of the number : ");
        base = scanner.nextInt();
        System.out.println("Please give the power of the number : ");
        power = scanner.nextInt();

        result = powerMethod(base, power);

        System.out.printf("The result of the number with base : %d and power : %d is %d", base, power, result);
    }
        public static int powerMethod(int base, int power) {
            int result = 0;

            for (int i = 1; i <= power; i++) {
                result = base * i;
            }
            return result;
        }
    }

