package gr.aueb.cf.cf9.ch7;

/**
 * strings are cached saves in SCP string constant pool or intern area for efficiency. strings are immutable,
 * in order to be secure.
 */
public class StrImmutable {
    public static void main(String[] args) {
        String str1 = "Coding";
        String str2 = "Coding";

        str2 = "Factory";

        System.out.println(str1);
        System.out.println(str2);
    }
}
