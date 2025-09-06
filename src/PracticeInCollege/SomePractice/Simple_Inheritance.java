package basics.java;

class A1{
    void show(){
        System.out.println("show called");
    }
}
class B1 extends A1{
    void display(){
        System.out.println("display called");
    }
}
public class Simple_Inheritance {
    public static void main(String[] args) {
        B1 b1 = new B1();
        b1.show();
        b1.display();

        A1 b2 = new B1();
        b2.show();
//        b2.display();

    }
}
