package gr.aueb.cf.cf9.ch7;

public class StrEtc {
    public static void main(String[] args) {
        // traverse as array
        String s = "Codding Factory";

        for (char ch: s.toCharArray()) {
            System.out.println(ch + " ");

        }
        System.out.println("\u2764");
    }

    // replace
    String firstname = "Maria-Helen";
    String simpleName = firstname.replace("-", " ");

    // concat
    String lastname = "Smith";
    String fullName1 = firstname + " " + lastname;
    String fullName2 = firstname.concat(" ").concat(lastname);


}
