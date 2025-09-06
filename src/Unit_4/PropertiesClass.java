package Unit_4;

import java.io.FileReader;
import java.util.Map;
import java.util.Properties;

public class PropertiesClass {
    public static void main(String[] args) throws Exception{
        FileReader fr = new FileReader("d:/java Programming/test.properties");
        Properties p = new Properties();
        p.load(fr);
        System.out.println(p);
        for (var x : p.entrySet()){
            System.out.println(x.getKey()+" "+x.getValue());
        }
    }
}
