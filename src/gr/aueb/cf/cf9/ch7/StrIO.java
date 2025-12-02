package gr.aueb.cf.cf9.ch7;

import java.util.Scanner;

/**
 * string unput output
 */
public class StrIO {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String str = "";
        String str2 = "";

        System.out.println("Please enter two strings: ");
        str = scanner.next();  // diavazi mexri nas bri whitespace (space , tab , new line )
        str2 = scanner.nextLine();   // diavazi mexri na vvri new line
    }
}
