package gr.aueb.cf.cf9.ch2;

import java.util.Locale;
import java.util.Scanner;

public class HoursToMinSec {

    // dhlosi kai arxikopiisi metavliton
   public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       final int HOURS_TO_MINUTES = 60;
       final int HOURS_TO_SECONDS = 3600;
       int hours = 0;
       int minutes = 0;
       int seconds = 0;

       //entoles
       //pare input apo ton xristi -- data binding

       System.out.println("Please insert the number of hours:");
       hours = scanner.nextInt();

       //epeksergasou to input -- expressions
       minutes = hours * HOURS_TO_MINUTES;
       seconds = hours * HOURS_TO_SECONDS;

       // dose ston xristi to apotelesma
       System.out.printf(Locale.US,"The number of minutes is: %,d\n ", minutes);
       System.out.printf(Locale.forLanguageTag("el"), "The number of seconds is: %,d\n", seconds);


   }
}
