package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * triadikos tetelesths demo. ypologizi ton mikrotero metaksi dio akereon pou dini o xristis.
 */
public class TernaryApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int min = 0;


        System.out.println("Please enter two numbers: ");
        num1 = scanner.nextInt();
        num2 = scanner.nextInt();

//        if (num1 < num2) {
//            min = num1;
//        } else {
//            min = num2;
//        }

        // conditional Assignment
        min = num1 < num2 ? num1 : num2;

        System.out.println("The smallest is : " + min);

    }
}
