package gr.aueb.cf.cf9.ch7;

/**
 * dilosi k arxikopiisi (update)
 * enos {@link String}
 */
public class StrInit {
    public static void main(String[] args) {
        String s = "Athens";  // popular
        String s2= new String("Athens"); // not popular
        String s3 = "";
        String s4 = null;


        System.out.print(s);
        System.out.println("Lenght: " + s.length());
        System.out.printf("City: %s\n", s);
    }
}
