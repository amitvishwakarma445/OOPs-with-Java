package PracticeInCollege.OOPs_pillar;

interface Animal{
    void eat();
}
interface Bird{
    void sleep();
}

class Dog implements Animal,Bird{
    public void eat() {
        System.out.println("Dog is eating");
    }
    public void sleep() {
        System.out.println("dog is sleeping");
    }
}

public class MultipleInheritance {
    public static void main(String[] args) {
        Dog hira = new Dog();
        hira.eat();
        hira.sleep();
    }
}
