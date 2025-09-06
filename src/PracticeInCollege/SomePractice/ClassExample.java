package basics.java;

class A{
     public void show(){
        System.out.println("show method called");
     }
}

public class ClassExample {
    public void seen(){
        System.out.println("seen method called");
    }
    public static void main(String[] args) {
        A a = new A();
        a.show();
        ClassExample cx = new ClassExample();
        cx.seen();
    }
}