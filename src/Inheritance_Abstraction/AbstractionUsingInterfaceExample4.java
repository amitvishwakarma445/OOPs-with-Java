package Inheritance_Abstraction;

interface One {
    void methodOne();
}

interface Two {
    void methodTwo();
}

interface Three extends One, Two {
    void methodThree();
}

class Combine implements Three{
    public void methodOne() {
        System.out.println("Interface One");
    }
    public void methodTwo(){
        System.out.println("Interface One");
    }
    public void methodThree(){
        System.out.println("Interface One");
    }
}

public class AbstractionUsingInterfaceExample4 {
    public static void main(String[] args) {
        Combine com = new Combine();
        com.methodOne();
        com.methodTwo();
        com.methodThree();
    }
}
