package Unit_4;
import java.util.*;

public class StackExample {
    public static void main(String[] args) {
        Stack s = new Stack();
        System.out.println(s);  //[]
        System.out.println(s.isEmpty()); // true
        s.push(10);  // [10]
        s.push(10.5); // [10, 10.5]
        s.push("hello");  // [10, 10.5, "hello"]
        s.push(true);  //   [10, 10.5, "hello", true]
        s.push(false);   // [10, 10.5, "hello", true, false]
        s.push("deepu");   // [10, 10.5, "hello", true, false, "deepu"]
        System.out.println(s);   // output: [10, 10.5, "hello", true, false, "deepu"]
        System.out.println(s.peek());
        s.pop();
        System.out.println(s.search(true));
    }
}
