package gr.aueb.cf.cf9.ch2;

/**
 * paragi enan dekadiko thetiko arthmo metaksi 0 k 1 diladi 0.1 - 0.99
 */

public class RandomApp {
    public static void main(String[] args) {
        int die = 0 ;

        die = (int) (Math.random() * 6) + 1;

        System.out.println(die);
    }
}
