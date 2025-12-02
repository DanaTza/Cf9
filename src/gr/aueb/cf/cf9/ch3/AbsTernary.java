package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * ipologisizi to apolito enos akereou kai tin xrisi tou triadikou telesti.
 * to apolito enos akereou ine panta thetikos arithos. px
 * to apolito tou -5 einai 5 k to apolito tou 5 ine 5.
 */
public class AbsTernary {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = 5;
        int abs = 0;

        // Input - isodos dedomenon
        System.out.println("Please enter a number: ");
        num = scanner.nextInt(); // data binding

        // epeksergasia dedomenon
        if (num >= 0) {
            abs = num;
        } else {
            abs = -num;
        }

        abs = (num >= 0 ) ? num : -num; // expression - syntactic sugar


    }
}
