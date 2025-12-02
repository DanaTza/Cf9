package gr.aueb.cf.cf9.ch8;

import java.util.Scanner;

/**
 * dimiourgite ena @link arithmeticexeption xoris na to xiristoume.
 */
public class Arithmetic1App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int result = 0;

        System.out.println("Please give two numbers: ");
        num1 = scanner.nextInt();
        num2 = scanner.nextInt();

        result = num1/ num2;  // an to num2 = = 0 tha dosi arithmeticExeption

        System.out.println("Result:" + result);   // den ektelit eauti i grami
    }
    public static int div(int num1, int num2) {
        return num1 / num2;
    }

}
