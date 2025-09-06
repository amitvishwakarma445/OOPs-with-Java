package Inheritance_Abstraction;

/*

1-->  a single class can extends a class as well as can implement an interface.

Note:
    rule is::
        1. first extends (inheritance) then
        2. implements (implementation)

*/


interface ISumAndSub{
    // public and abstract
    void add(int a, int b);
    void sub(int a, int b);
}

class MulAndDiv{
    public void mul(int a, int b) {
        System.out.println("mul of num :: "+(a*b));
    }
    public void div(int a, int b) {
        System.out.println("div of num :: "+(a/b));
    }
}

class Arithmetic extends MulAndDiv implements ISumAndSub{
    // method must be public
    public void add(int a, int b) {
        System.out.println("sum of num :: "+(a+b));
    }
    public void sub(int a, int b) {
        System.out.println("sub of num :: "+(a-b));
    }
}


public class AbstractionUsingInterfaceExample3 {
    public static void main(String[] args) {
        Arithmetic ari = new Arithmetic();
        ari.add(10,20);
        ari.sub(100,20);

        ari.mul(10,20);
        ari.div(100,20);
    }
}
