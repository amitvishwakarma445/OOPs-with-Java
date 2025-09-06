package PracticeInCollege.Static;


class OrderExample {
    // Instance block
    {
        System.out.println("2. Instance Block Executed");
    }

    // Static block
    static {
        System.out.println("1. Static Block Executed");
    }

    // Constructor
    OrderExample() {
        System.out.println("3. Constructor Executed");
    }
}

public class OrderOfStaticBlockAndInstanceBlock {
    public static void main(String[] args) {
        new OrderExample();
        new OrderExample();

    }
}
