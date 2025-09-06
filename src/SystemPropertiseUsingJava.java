import java.util.*;

public class SystemPropertiseUsingJava {
    public static void main(String[] args) {
        Properties p = System.getProperties();
        for(Map.Entry m : p.entrySet()){
            System.out.println("["+m.getKey()+"]"+" "+m.getValue());
        }


    }
}
