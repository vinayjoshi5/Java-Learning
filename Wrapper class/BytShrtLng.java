import java.util.HashSet;
import java.util.Set;

public class BytShrtLng {
    public static void main(String[] ag){
        Short s1 = 12345;
        Short s2 = Short.valueOf((short) 12345); // unboxing

        Set<Short> s3 = new HashSet<>(); // autoboxing
       /////////////////////////////////////////////////////////////////////////////
        Byte b1 = 127;
        Byte b2 = Byte.valueOf((byte)127);
        Set<Byte> b3 = new HashSet<>();
        /// //////////////////////////////////////////////////////////////////////////////
        Long l1 = 1234512L;
        Long l2 = Long.valueOf(1234590000l);
        Set<Long> l3 = new HashSet<>();

    }
}
