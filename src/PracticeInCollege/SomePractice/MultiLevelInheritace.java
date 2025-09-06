package basics.java;

class A2{
    void show(){
        System.out.println("show called");
    }
}
class B2 extends A2{
    void display(){
        System.out.println("display called");
    }
}
class C2 extends B2{
    void seen(){
        System.out.println("seen called");
    }
}
class Ab{
    void school(){
        System.out.println("i am in the school");
    }
    void college(){
        System.out.println("i am in the college");
    }
}
public class MultiLevelInheritace {
    public static void main(String[] args) {
        C2 c2 = new C2();
        c2.show();
        c2.display();
        c2.seen();

        Ab ob1 = new Ab();
        ob1.college();
        ob1.school();
    }
}
