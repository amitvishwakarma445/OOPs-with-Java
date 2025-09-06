package Inheritance_Abstraction;
/*

1==> Yes, we can write variable inside an interface
     Imp Note::
          by default variable is: "public static final"

2--> No, we can not write a constructor inside interface

3--> No, we can not write static block in interface.

4-->no, we can not write instance block in interface

Imp.Note---> Since we can't write either static block in interface but another option
             is to feel like static block first write static method inside interface and then
             instance block inside the static method

*/

interface Test {
    int x = 10; // interpreted as public static final int x = 10;
}

interface Demo1 {
    static void display() {
        System.out.println("Static method");
        // Static block-like behavior
        {
            System.out.println("This is like a static block inside static method");
        }
    }
}


public class AbstractionUsingInterfaceExample5 {
    public static void main(String[] args) {

        System.out.println(Test.x);  // x--> public static final
        Demo1.display();             // display() --> static method inside interface Demo1
    }
}
