// in this file we are learning the boolean datatype
// most of the time we include where we have to use check the condition is true or false
// so most of the time we use it with the condition statment and loops

public class Bool {
    public static void main(String[] args){
    // normal use of boolean  by default boolean value is fixed  as false
    boolean isjava = true;
    boolean notjava= false;
    System.out.println("java is platfrom independent language : "+isjava);
    System.out.println("java is fully object oriented language : "+notjava);
    // now use it with condition
    if(isjava){
        System.out.println("java is platfrom independent language");
    }else {
        System.out.println("java is not  platfrom independent language");
    }
    }
}
