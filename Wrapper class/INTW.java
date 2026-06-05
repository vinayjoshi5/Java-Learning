import java.util.ArrayList;
import java.util.List;

public class INTW {
    public static void main(String[] args) {
       // Integer i = new Integer(12345);  is allowed till java 8 but after java 9 not allowed
        Integer i1= 12345;
        Integer i2= Integer.valueOf(12345); // ubnboxing method
        // also we can use it with the collection
        List<Integer> l1 = new ArrayList<>();  // autoboxing method


    }
}
