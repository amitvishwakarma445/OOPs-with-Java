package Inheritance_Abstraction;
/*

1--> a class can extends only one class or one abstract class at a time.

2--> a class can implements any no. of interfaces at a time.

*/

interface ICalculator1{
    // public and abstract
    void add(int a, int b);
    void sub(int a, int b);
}

interface ICalculator2{
    // public and abstract
    void mul(int a, int b);
    void div(int a, int b);
}

class CalculatorImp2 implements ICalculator1, ICalculator2{
    // method must be public
    public void add(int a, int b) {
        System.out.println("sum of num :: "+(a+b));
    }
    public void sub(int a, int b) {
        System.out.println("sub of num :: "+(a-b));
    }
    public void mul(int a, int b) {
        System.out.println("mul of num :: "+(a*b));
    }
    public void div(int a, int b) {
        System.out.println("div of num :: "+(a/b));
    }
}


public class AbstractionUsingInterfaceExample2 {
    public static void main(String[] args) {

        ICalculator1 cal1 = new CalculatorImp2();
        cal1.add(10, 20);
        cal1.sub(100, 20);

        ICalculator2 cal2 = new CalculatorImp2();
        cal2.mul(10, 20);
        cal2.div(100, 20);
    }
}
