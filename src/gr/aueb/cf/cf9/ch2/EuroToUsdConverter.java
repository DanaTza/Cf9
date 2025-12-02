package gr.aueb.cf.cf9.ch2;

import java.util.Scanner;

/**
 * lamvani apo ton xristi ena poso (akereos) se euro k to metatrepi
 * se dolaria hpa me basi mia isotimia. PX an o xristis dosei 100 euro k h isotimia einai 1 euro = 99 usa cents,
 * tote ta sinolika usa cents einai 9900 k auto antistixi se 99 usa dollars kai 0 usa cents.
 */
public class EuroToUsdConverter {
    //dilosi k arxikipiisi
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int EUR_TO_USD_CONVERSION_RATE = 99;
        int inputEur = 0;
        int totalUsaCents = 0;
        int usaDollars= 0;
        int usaCents= 0;

        //data input
        System.out.println("Please insert USA dollars: ");
        inputEur = scanner.nextInt();

        //data processing - expresssions
        totalUsaCents = inputEur * EUR_TO_USD_CONVERSION_RATE;
        usaDollars = totalUsaCents / 100;
        usaCents = totalUsaCents % 100;

        //data output
        System.out.printf("%d Euros = %d USD dollars and %d USD Cents\n", inputEur, usaDollars, usaCents);
    }
}
