package Unit_4;
import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;
public class StringAPI_2 {
    public static void main(String[] args) {
        List<String> str = Arrays.asList("amit ","suman ","ashitosh ","sheetal ");
        List<String> result = str.stream().filter(e->e.startsWith("a")).map(String::toUpperCase).collect(Collectors.toList());
        System.out.println(result);
    }


}


