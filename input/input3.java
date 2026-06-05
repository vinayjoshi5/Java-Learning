import java.util.Scanner;
public class input3 {
    public static void main(String[] gg){
        Scanner sc = new Scanner(System.in);
       //float
        System.out.println(" enter the decimal number of 1 digit ");
        float f1 = sc.nextFloat();
        System.out.println();


       // double
        System.out.println(" enter the decimal number of 2 or more digit ");
        double d1 = sc.nextDouble();
        System.out.println(d1+" "+f1);

        sc.close();
    }
}
