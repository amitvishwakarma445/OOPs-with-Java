package Unit_3;

class A1{
    int x = 40;
    void f(){
        System.out.println(x);
    }
}
public class Ananymou_Ob {
    public static void main(String[] args) {
        //   A().x = 40;
        new A1().f();
        System.out.println();
    }
}
