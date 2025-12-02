package gr.aueb.cf.cf9.ch6;

/**
 * traverses a string one by one character by character.
 * oxi me enhanced for loop alla me tin klasiki for.
 */
public class StingTraverse {
    public static void main(String[] args) {
        String str = "Coding Factory";

        for (int i = 0; i <str.length(); i++) {
            System.out.print(str.charAt(i) + " ");
        }

        //prints the reversed string
        for(int i = str.length() -1; i >= 0; i--) {
            System.out.print(str.charAt(i) + " " );
        }
    }
}
