package Inheritance_Abstraction;

class Demo{
    public void add(int a){
        System.out.println("One Argument");
    }

    public void add(int... a){
        System.out.println("var args");
    }
}


public class MethodOverloadingExample5 {
    public static void main(String[] args) {
        Demo d = new Demo();

        d.add();   // var args
        d.add(4);  // Exact Match----> one Argument
        d.add(2,4);// var args
    }
}
