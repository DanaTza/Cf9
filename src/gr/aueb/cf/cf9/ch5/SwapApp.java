package gr.aueb.cf.cf9.ch5;

/**
 * orizoume mia methodo swap (int a , int b) i opia tha antqalasi amivea tis times a , b
 */
public class SwapApp {
    public static void main(String[] args) {
       int a =10;
       int b = 20;

        System.out.printf(" a = %d, b = %d\n",a,b);
        swap(a,b);
        System.out.printf(" a = %d, b = %d\n",a,b);
    }
    // swap two numbers
    public static void swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
    }
}
