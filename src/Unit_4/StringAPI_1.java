package Unit_4;
import java.util.List;
import java.util.Arrays;
import java.util.OptionalDouble;
import java.util.stream.Collector;

public class StringAPI_1 {
    public static void main(String[] args) {
//        List<Integer> integer = List.of(2, 4, 6, 3, 7, 9, 8);
        List<Integer> integer = Arrays.asList(2, 4, 6, 3, 7, 9, 8);
       Double d =  integer.stream().filter(n->n%2 == 0).mapToInt(Integer::intValue).average().orElse(0);
        System.out.println("average = :"+d);
    }
}
