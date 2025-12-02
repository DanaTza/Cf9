package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * Calculate factorial of a number.
 * n! = 1 * 2 * 3 *...* n
 * For instance, 5! = 1 * 2 * 3 * 4 * 5 = 120
 */
public class FactorialApp {
    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      int n = 0;
      int factorial = 1;
      int i = 1;

      System.out.println("Please pick a number : ");
      n = scanner.nextInt();

      while (i <= n) {
          factorial *= i;
          i++;
      }

      System.out.printf("%d! = %d\n", n, factorial);

    }
}
