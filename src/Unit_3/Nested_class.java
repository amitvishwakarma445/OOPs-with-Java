package Unit_3;

class A{

    //B b = new B();
    void run(){
        class B{
            int x = 6;
        }
        B l = new B();
        System.out.print(l.x);
    }


}
public class Nested_class {
    public static void main(String[] args) {
        A a = new A();
        a.run();

    }
}
