package basics.java;

class Cat{
    private String name ;
    private int age;
    Cat(){
        this.name = "unknown";
        this.age = 0;
    }
    void display(){
        System.out.println("age of cat : "+name);
        System.out.println("name of cat : "+age);
    }
}
public class p1 {
    public static void main(String[] args) {
        Cat cat = new Cat();

        cat.display();
//        System.out.println("age of cat : "+cat.name);
//        System.out.println("name of cat : "+cat.age);

    }
}
