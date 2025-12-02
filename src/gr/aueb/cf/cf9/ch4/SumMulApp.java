package gr.aueb.cf.cf9.ch4;

/**
 * ipologizi k ektiponi to athrisma k to ginomeno ton 10 proton akeraion.
 */
public class SumMulApp {
    public static void main(String[] args) {

        int sum = 0;
        int mul = 1;

        for (int i = 1; i <= 10; i++) {
            sum = sum + i;
            mul = mul * i;
        }

        System.out.println("Sum: " + sum );
        System.out.println("Mul: " + mul );

    }
}
