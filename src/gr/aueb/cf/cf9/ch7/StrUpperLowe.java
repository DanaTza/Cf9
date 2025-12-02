package gr.aueb.cf.cf9.ch7;

/**
 * metatrepi se lowercase/ uppercase
 */
public class StrUpperLowe {
    public static void main(String[] args) {
        String s1 = "Athens";
        String s2 = "athens";

        // equalsIgnoreCase() me nomalizasion se uppercase
        boolean isEqual = s1.toUpperCase().equals(s2.toUpperCase());
        boolean isEqual2 = s1.toLowerCase().equals(s2.toUpperCase());

    }
}
