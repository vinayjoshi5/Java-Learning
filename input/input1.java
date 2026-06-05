// so this is how you can import the scanner class
import java.util.Scanner;

public class input1 {
    public static void main(String[] gg){
        System.out.println("enter the number you want ");
        // to take input you have to first create the object of scanner class
        Scanner sc = new Scanner(System.in);
        // this is the way of method calling of System.in
        int i =sc.nextInt();
        // this is how to print the input which is taken
        System.out.println(i);
        // remember the thing that always we have to close the open System.in
        sc.close();
    }
}
