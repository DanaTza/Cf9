package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/** calculates the power of a number , a^n.
 * base^power = base * base * base*..* base
 * a^n = a * a * a *..*a, (n times)
  */

public class PowerApp  {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int base = 0;
        int power = 0;
        int result = 1;
        int i = 1;

         System.out.println("Please enter the base and the power");
         base = scanner.nextInt();
         power = scanner.nextInt();

         while (i <= power) {
             result *= base;
             i++;
         }

         System.out.printf("%d ^ %d = %d\n", base, power, result);
    }
}
