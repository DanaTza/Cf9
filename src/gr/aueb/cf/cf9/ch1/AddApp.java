package gr.aueb.cf.cf9.ch1;

/**
 * prosthetei dio akereous k emfanizi to apotelesma stin konsola
 */
public class AddApp {
    public static void main(String[] args) {

       // dilosi kai arxikopiisi metavliton
            int num1 = 5;
            int num2 = 10;
            int result = 0;

        // endoles
            result = num1 + num2;

        // ektiposi apotelesmatos
           System.out.println("The result is: " + result);
           System.out.println("The result of " + num1 + ", " + num2 + " is: " + result );
           System.out.printf("The result of %d, %d is: %d\n" , num1,num2, result);
    }
}
