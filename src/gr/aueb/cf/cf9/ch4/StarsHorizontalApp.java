package gr.aueb.cf.cf9.ch4;

/**
 * ektiponi 10 orizontia asterakia me for.
 */
public class StarsHorizontalApp {
    public static void main(String[] args) {
//vertical
        for (int i = 0; i <= 10; i++) {
            System.out.println("*");
        }
//grid 10x10 nested for loops
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.println("*");
            }
            System.out.println("");
        }
    }
}
