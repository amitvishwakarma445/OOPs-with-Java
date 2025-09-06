package PracticeInCollege.Static;

class Counter{
    static int count = 0;
    Counter(){
        count++;
        System.out.println("Count is :"+count);
    }
}
public class StaticExample1 {
    static {
        System.out.println("Static Blocks runs once when the class is loaded");
    }
    public static void main(String[] args) {
        System.out.println(Counter.count);

        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();

        System.out.println(Counter.count);
    }
}
