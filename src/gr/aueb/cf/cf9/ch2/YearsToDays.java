package gr.aueb.cf.cf9.ch2;
import java.util.Scanner;
/**
 * o xristis dini tin ilikia tou se etos esto akeraios kai to programa
 * epistrefi tin ilikia toy s meres, opou
 * theoroume oti ena etos ine 365 meres. px an dothi ilikia 28 eton, to
 * apotelesma einai 7210 meres.
 */
public class YearsToDays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int DAYS_IN_YEAR = 365;
        int ageInDays = 0;
        int inputAgeInYears = 0;

        System.out.println("Please tell me your age");
        inputAgeInYears = scanner.nextInt();
        ageInDays = inputAgeInYears * DAYS_IN_YEAR;

        System.out.printf("Age in years: %d, age in days: %d\n" , inputAgeInYears,ageInDays);


    }

}
