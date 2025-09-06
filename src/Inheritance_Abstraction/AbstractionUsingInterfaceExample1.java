package Inheritance_Abstraction;

/*
1--> In java, interfaces has been introduced to provide "SRS"
        SRS :: Software Requirement Specification

2--> In java, interfaces would act like a contract between the client and the server.

3--> In java interfaces always represents 100% abstraction(only abstract class), while abstract class not provides
        100% abstraction, because it provides both concrete methods(method with body) and abstract methods.

4--> In java, methods inside an interface are by default "public and abstract"

5--> Interfaces should be implemented by a class. The class which is implementing an interface should compulsorily
        give the body for all the abstract methods present in the interface.

        Note:: if the class fails to give the body for at least one abstract method,
                then the class would become abstract.

6--> we can't create object of interfaces

7--> but we can create reference of the interface

*/

interface ICalculator{
    // public and abstract
    void add(int a, int b);
    void sub(int a, int b);
    void mul(int a, int b);
    void div(int a, int b);
}

class CalculatorImp1 implements ICalculator{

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

public class AbstractionUsingInterfaceExample1 {
    public static void main(String[] args) {

        // loose coupling : polymorphism
        ICalculator calculator = new CalculatorImp1();
        calculator.add(10,20);
        calculator.sub(100,20);
        calculator.mul(10,20);
        calculator.div(100,20);
    }
}
