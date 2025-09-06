package Unit_3;
class B{
    void run(){
        System.out.println("hello");
    }
}
public class Ananymous_Class {
    public static void main(String[] args) {
        new B(){
            void run(){
                System.out.println("hello bhai");
            }
        }.run();
    }
}
