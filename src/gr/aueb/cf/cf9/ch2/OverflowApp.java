package gr.aueb.cf.cf9.ch2;

/**
 * Prostheti dio akeraious kai to apotelesma
 * dimiourgi overflow
 */

public class OverflowApp {
    public static void main(String[] args) {

        // dilosi k arxikopoiisi metavliton
        int num1 = Integer.MAX_VALUE;
        int num2 = 1;
        int result = 0;

        // entoles
        result = num1 + num2;

        // ektiposi apotelesmatos
        System.out.println("To apotelesma einai:" + result); // tha kani overflow

    }
}
