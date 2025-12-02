package gr.aueb.cf.cf9.ch7;

/**
 *
 * palindromiki einai mia protasi string pou disvazete to idio sp tin arxi k to telos
 */
public class Palindrome {
    public static boolean isPalindrome(String str) {
        for (int i=0, j = str.length() - 1; i < j; i++, j--) {
            if (str.charAt(i) != str.charAt(j)) {
                return false;
            }
        }
        return true;
    }

    public static boolean isPalindrome2(String str) {
        return new StringBuilder(str).reverse().toString().equalsIgnoreCase(str);
    }

}
