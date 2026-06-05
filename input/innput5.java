import java.util.Scanner;
public class innput5 {
    public static void main(String[] args) {
    // this is for the short
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        byte b = sc.nextByte();
        System.out.println(b);
   // this is for short

        System.out.println("enter the number");
        short s = sc.nextShort();
        System.out.println(s);
    // this is for the long

        System.out.println("enter the number");
        long l = sc.nextLong();
        System.out.println(l);

        sc.close();
    }
}
