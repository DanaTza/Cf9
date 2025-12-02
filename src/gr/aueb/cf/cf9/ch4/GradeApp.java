package gr.aueb.cf.cf9.ch4;

import java.util.Scanner;

/**
 * dini o xristis enan vathmo .k tou leme pos ta pige.
 */
public class GradeApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int grade = 0;

        System.out.println("Please select a grade");
        grade = scanner.nextInt();

        switch (grade) {
            case 1:
            case 2:
            case 3:
            case 4:
                System.out.println("You have failed the exam");  // fall throu xoris break
                break;
            case 5:
            case 6:
                System.out.println("Good");  // fall throu xoris break
                break;
            case 7:
            case 8:
                System.out.println("Vary Good");  // fall throu xoris break
                break;
            case 9:
            case 10:
                System.out.println("Excelent");  // fall throu xoris break
                break;
            default:
                System.out.println("Grade must be between 1-10");  // fall throu xoris break
                break;








        }
    }
}
