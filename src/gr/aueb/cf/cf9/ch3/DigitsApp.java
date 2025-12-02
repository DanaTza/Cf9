package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * ipologizi to plithos ton psifion enos akereou. px an o akereos einai 178 to plithos ton psifion einai 3.
 */
public class DigitsApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = 0;
        int digits = 0;
        int inputNum = 0;

        System.out.println("Please enter  number: ");
        num = scanner.nextInt();

        inputNum = num; // save the input number for later use.
        do {
            digits++;
            num /= 10; //num = num / 10;
        } while (num > 0) ;

        System.out.println("The number of digits of " + inputNum + " is: " + digits);
    }
}
