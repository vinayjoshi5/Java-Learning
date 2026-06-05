// in this cide we learn about some concept of byte, short, double
public class ShrtLngByt {
    public static void main(String[] gg){
        byte b = 127;
        //byte b = 128; not allowed because of 8-bit signed integer
        short s =12345;
        // short s =123456;  not allowed because of 16-bit signed integer
        long l = 1234567890;
        // long l = 1234567890; not allowed because of 64-bit signed integer

        System.out.println(b+" "+s+" "+l);
    }
}
