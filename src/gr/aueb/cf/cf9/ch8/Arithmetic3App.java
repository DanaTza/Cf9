package gr.aueb.cf.cf9.ch8;

import java.util.Scanner;

public class Arithmetic3App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int result = 0;

        System.out.println("Please give two numbers: ");
        num1 = scanner.nextInt();


      while (true) {
          System.out.println("parakalo eisagete dio akereous. gia eksodo 0");
          num1 = scanner.nextInt();
          if (num1 == 0) break;

          num2 = scanner.nextInt();

          // validation anti gia catch, state - test
          if (num2 == 0) {
              System.out.println(" o paranomastis den mpori na ine miden.");
              continue;
          }

          result = num1 / num2;
          System.out.println("Result:" + result);
      }
    }
}
