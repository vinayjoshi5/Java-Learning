import java.util.Scanner;
public class input4 {
    public static void main(String[] args) {
        // by default boolean value is false so its ouput will give false but we are writing it to just understand how we can use boolean scanner class
        Scanner sc = new Scanner(System.in);
        System.out.println(" write something ");
        boolean b = sc.nextBoolean();
        System.out.println(b);
        sc.close();
    }
}
// if you write other than true or false it will give
//Exception in thread "main" java.util.InputMismatchException
//at java.base/java.util.Scanner.throwFor(Scanner.java:964)
//at java.base/java.util.Scanner.next(Scanner.java:1619)
//at java.base/java.util.Scanner.nextBoolean(Scanner.java:1919)
//at input4.main(input4.java:7)
